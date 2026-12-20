package vn.trason.lunar;
import java.time.*;
public class LunarTest {
 static void check(String s,int d,int m,int y,boolean leap){
  var actual=VietnameseLunar.fromSolar(LocalDate.parse(s));
  var expected=new VietnameseLunar.Date(d,m,y,leap);
  if(!actual.equals(expected))throw new AssertionError(s+" expected "+expected+" got "+actual);
 }
 public static void main(String[] args){
  check("2023-01-22",1,1,2023,false);
  check("2023-03-22",1,2,2023,true);
  check("2024-02-10",1,1,2024,false);
  check("2025-01-29",1,1,2025,false);
  check("2025-07-25",1,6,2025,true);
  check("2026-02-17",1,1,2026,false);
  if(!VietnameseLunar.fromInstant(Instant.parse("2026-02-16T17:00:00Z")).equals(new VietnameseLunar.Date(1,1,2026,false)))throw new AssertionError("UTC+7 boundary");
  for(LocalDate d=LocalDate.of(1900,1,1);d.isBefore(LocalDate.of(2100,1,1));d=d.plusDays(1)){
   var a=VietnameseLunar.fromSolar(d);
   if(a.day()<1||a.day()>30||a.month()<1||a.month()>12)throw new AssertionError(d+" "+a);
  }
  System.out.println("Lunar reference dates, leap months, UTC+7 and range PASS");
 }
}
