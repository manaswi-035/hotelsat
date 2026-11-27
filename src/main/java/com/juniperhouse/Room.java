package com.juniperhouse;
import java.util.List;
public record Room(int index,String name,int price,String style,String description,int sleeps,List<String> amenities) {}