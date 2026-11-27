package com.juniperhouse;
import org.springframework.stereotype.Service;import java.util.*;
@Service
public class RoomService {
 private final List<Room> rooms=List.of(
 new Room(0,"Garden Room",120,"Standard","Garden view",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(1,"City View",180,"Deluxe","City outlook",2,List.of("City view","Wi-Fi","Balcony")),
 new Room(2,"Family Suite",280,"Suite","Extra space for all",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(3,"Twin Room",140,"Standard","A cozy room to unwind",2,List.of("Twin beds","Wi-Fi","Work desk")),
 new Room(4,"Courtyard Room",125,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(5,"Cozy King",130,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(6,"Patio Room",135,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(7,"Sunroom Standard",140,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(8,"Skyline Deluxe",195,"Deluxe","A cozy room to unwind",2,List.of("City view","Wi-Fi","Balcony")),
 new Room(9,"Terrace Deluxe",200,"Deluxe","A cozy room to unwind",2,List.of("City view","Wi-Fi","Balcony")),
 new Room(10,"Harbor Deluxe",210,"Deluxe","A cozy room to unwind",2,List.of("City view","Wi-Fi","Balcony")),
 new Room(11,"Garden Suite",285,"Suite","A cozy room to unwind",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(12,"Penthouse Suite",300,"Suite","A cozy room to unwind",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(13,"Spa Suite",295,"Suite","A cozy room to unwind",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(14,"Sunset Suite",305,"Suite","A cozy room to unwind",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(15,"Grand Suite",310,"Suite","A cozy room to unwind",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(16,"Family Balcony Room",350,"Family","Room for the whole family",6,List.of("Family lounge","Wi-Fi","Bunk beds")),
 new Room(17,"Grand Family Room",360,"Family","Room for the whole family",6,List.of("Family lounge","Wi-Fi","Bunk beds")),
 new Room(18,"Classic Room",145,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(19,"Quiet Garden",155,"Standard","A cozy room to unwind",2,List.of("Garden view","Wi-Fi","King bed")),
 new Room(20,"Corner Deluxe",220,"Deluxe","Bright corner room",3,List.of("City view","Wi-Fi","Balcony")),
 new Room(21,"Executive Suite",265,"Suite","A refined stay",4,List.of("Family lounge","Wi-Fi","Extra bed")),
 new Room(22,"Family Comfort",325,"Family","Room for the whole family",5,List.of("Family lounge","Wi-Fi","Bunk beds")),
 new Room(23,"Lakeside Room",175,"Deluxe","Relaxing scenic outlook",2,List.of("City view","Wi-Fi","Balcony")));
 public List<Room> all(){return rooms;} public Room get(int i){return rooms.get(i);}
}