package com.juniperhouse;
import jakarta.persistence.*;
@Entity
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String reference, room, guest, email, checkin, checkout, status;
 private int price, guests, total, refund;
 public Booking(){}
 public Booking(String reference,String room,String guest,String email,String checkin,String checkout,int price,int guests,int total){
  this.reference=reference;this.room=room;this.guest=guest;this.email=email;this.checkin=checkin;this.checkout=checkout;this.price=price;this.guests=guests;this.total=total;this.status="confirmed";this.refund=0;
 }
 public Long getId(){return id;} public String getReference(){return reference;} public String getRoom(){return room;} public String getGuest(){return guest;} public String getEmail(){return email;} public String getCheckin(){return checkin;} public String getCheckout(){return checkout;} public String getStatus(){return status;} public int getPrice(){return price;} public int getGuests(){return guests;} public int getTotal(){return total;} public int getRefund(){return refund;}
 public void setCheckout(String v){checkout=v;} public void setTotal(int v){total=v;} public void setStatus(String v){status=v;} public void setRefund(int v){refund=v;}
}