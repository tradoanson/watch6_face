import java.time.LocalDate;
import vn.trason.lunar.VietnameseLunar;
public class GenerateLunarTable {
 public static void main(String[] args) {
  for (LocalDate d=LocalDate.of(2026,1,1); d.isBefore(LocalDate.of(2031,1,1)); d=d.plusDays(1)) {
   var l=VietnameseLunar.fromSolar(d);
   System.out.printf("%s\t%d\t%d\t%b%n",d,l.day(),l.month(),l.leap());
  }
 }
}
