package com.juniperhouse;
import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.time.*;import java.util.*;
@RestController @RequestMapping("/api")
public class BookingController {
 private final BookingRepository repo; private final RoomService roomService;
 public BookingController(BookingRepository repo,RoomService roomService){this.repo=repo;this.roomService=roomService;}
 @GetMapping("/rooms") public List<Room> rooms(){return roomService.all();}
 @GetMapping("/rooms/search") public Map<String,Object> searchRooms(
  @RequestParam LocalDate checkin,@RequestParam LocalDate checkout,@RequestParam int guests,
  @RequestParam(defaultValue="All room styles") String style,@RequestParam(defaultValue="9999") int maxPrice,
  @RequestParam(defaultValue="Any amenity") String amenity){
  if(!checkout.isAfter(checkin))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Check-out must be after check-in");
  if(guests<1||guests>6)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Guest count must be between 1 and 6");
  List<String> bookedRooms=repo.findByStatusAndCheckinLessThanAndCheckoutGreaterThan("confirmed",checkout.toString(),checkin.toString())
   .stream().map(Booking::getRoom).toList();
  List<Room> suitable=roomService.all().stream().filter(r->r.sleeps()>=guests&&!bookedRooms.contains(r.name())).toList();
  List<Room> matches=suitable.stream().filter(r->matchesFilters(r,style,maxPrice,amenity)).toList();
  List<Map<String,Object>> alternatives=suitable.stream().filter(r->!matchesFilters(r,style,maxPrice,amenity))
   .sorted(Comparator.comparingInt(r->filterMismatchCount(r,style,maxPrice,amenity)))
   .limit(Math.max(0,2-matches.size()))
   .map(r->Map.<String,Object>of("room",r,"reasons",filterMismatchReasons(r,style,maxPrice,amenity))).toList();
  return Map.of("matches",matches,"alternatives",alternatives,"availableForGuests",suitable.size());
 }
 @PostMapping("/book") public Map<String,Object> book(@RequestBody Map<String,String>d){
  int ix=Integer.parseInt(d.get("room_index"));Room r=roomService.get(ix);
  LocalDate ci=LocalDate.parse(d.get("checkin")),co=LocalDate.parse(d.get("checkout"));int guestCount=Integer.parseInt(d.get("guests"));
  if(!co.isAfter(ci))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Check-out must be after check-in");
  if(guestCount<1||guestCount>r.sleeps())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"This room cannot accommodate that number of guests");
  boolean alreadyBooked=repo.findByStatusAndCheckinLessThanAndCheckoutGreaterThan("confirmed",co.toString(),ci.toString())
   .stream().anyMatch(b->b.getRoom().equals(r.name()));
  if(alreadyBooked)throw new ResponseStatusException(HttpStatus.CONFLICT,"This room is no longer available for the selected dates. Please search again.");
  int nights=(int)Duration.between(ci.atStartOfDay(),co.atStartOfDay()).toDays();
  String ref=UUID.randomUUID().toString().replace("-","").substring(0,12).toUpperCase();
  Booking b=repo.save(new Booking(ref,r.name(),d.get("guest"),d.get("email"),d.get("checkin"),d.get("checkout"),r.price(),guestCount,r.price()*nights));
  return Map.of("ok",true,"ref",b.getReference(),"total",b.getTotal(),"nights",nights,"room",b.getRoom());
 }
 private boolean matchesFilters(Room room,String style,int maxPrice,String amenity){
  return ("All room styles".equals(style)||room.style().equals(style))&&room.price()<=maxPrice&&("Any amenity".equals(amenity)||room.amenities().contains(amenity));
 }
 private int filterMismatchCount(Room room,String style,int maxPrice,String amenity){
  return filterMismatchReasons(room,style,maxPrice,amenity).size();
 }
 private List<String> filterMismatchReasons(Room room,String style,int maxPrice,String amenity){
  List<String> reasons=new ArrayList<>();
  if(!"All room styles".equals(style)&&!room.style().equals(style))reasons.add("Different style: "+room.style());
  if(room.price()>maxPrice)reasons.add("$"+(room.price()-maxPrice)+" over your nightly limit");
  if(!"Any amenity".equals(amenity)&&!room.amenities().contains(amenity))reasons.add("Does not include "+amenity);
  return reasons;
 }
 @GetMapping("/find") public List<Booking> find(@RequestParam String email){return repo.findByEmailIgnoreCaseOrderByIdDesc(email);}
 @PostMapping("/cancel/{ref}") public Map<String,Object> cancel(@PathVariable String ref){
  Booking b=repo.findByReference(ref);if(b==null)return Map.of("ok",false,"msg","Booking not found");
  if(b.getStatus().equals("cancelled"))return Map.of("ok",false,"msg","Already cancelled");
  int refund=b.getTotal()/2;b.setRefund(refund);b.setStatus("cancelled");repo.save(b);return Map.of("ok",true,"refund",refund);
 }
 @PostMapping("/extend/{ref}") public Map<String,Object> extend(@PathVariable String ref,@RequestBody Map<String,String>d){
  Booking b=repo.findByReference(ref);if(b==null||!b.getStatus().equals("confirmed"))return Map.of("ok",false,"msg","Booking unavailable");
  LocalDate old=LocalDate.parse(b.getCheckout()),next=LocalDate.parse(d.get("checkout"));int nights=(int)Duration.between(old.atStartOfDay(),next.atStartOfDay()).toDays();
  if(nights<=0)return Map.of("ok",false,"msg","Choose a later checkout date");
  int add=nights*b.getPrice();b.setCheckout(d.get("checkout"));b.setTotal(b.getTotal()+add);repo.save(b);return Map.of("ok",true,"added",add,"total",b.getTotal(),"nights",nights);
 }
 @GetMapping("/receipt/{ref}") public String receipt(@PathVariable String ref){Booking b=repo.findByReference(ref);if(b==null)return "Booking not found";return "JUNIPER HOUSE — DEMO BOOKING RECEIPT\\nDEMO ONLY — no real payment was taken.\\n\\nReference: "+b.getReference()+"\\nGuest: "+b.getGuest()+"\\nRoom: "+b.getRoom()+"\\nGuests: "+b.getGuests()+"\\nStay: "+b.getCheckin()+" to "+b.getCheckout()+"\\nStatus: "+b.getStatus()+"\\nTotal: $"+b.getTotal()+"\\nRefund: $"+b.getRefund()+"\\n";}
}