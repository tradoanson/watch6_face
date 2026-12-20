package vn.trason.lunar;
import java.time.LocalDate;
import java.time.Instant;
import java.time.ZoneOffset;
/** Astronomical Vietnamese lunar calendar, fixed UTC+7. Supported solar years 1900–2099. */
public final class VietnameseLunar {
  private static final double PI=Math.PI, TZ=7.0, SYN=29.530588853;
  private static int floor(double x){return (int)Math.floor(x);}
  private static double rad(double x){return x*PI/180;}
  private static int moon(int k){
    double t=k/1236.85,t2=t*t,t3=t2*t;
    double j=2415020.75933+29.53058868*k+0.0001178*t2-0.000000155*t3;
    j+=0.00033*Math.sin(rad(166.56+132.87*t-0.009173*t2));
    double m=rad(359.2242+29.10535608*k-0.0000333*t2-0.00000347*t3);
    double p=rad(306.0253+385.81691806*k+0.0107306*t2+0.00001236*t3);
    double f=rad(21.2964+390.67050646*k-0.0016528*t2-0.00000239*t3);
    double c=(0.1734-0.000393*t)*Math.sin(m)+0.0021*Math.sin(2*m)-0.4068*Math.sin(p)+0.0161*Math.sin(2*p)-0.0004*Math.sin(3*p)+0.0104*Math.sin(2*f)-0.0051*Math.sin(m+p)-0.0074*Math.sin(m-p)+0.0004*Math.sin(2*f+m)-0.0004*Math.sin(2*f-m)-0.0006*Math.sin(2*f+p)+0.0010*Math.sin(2*f-p)+0.0005*Math.sin(2*p+m);
    double dt=t< -11?0.001+0.000839*t+0.0002261*t2-0.00000845*t3-0.000000081*t*t3:-0.000278+0.000265*t+0.000262*t2;
    return floor(j+c-dt+0.5+TZ/24);
  }
  private static int sector(int jd){
    double t=(jd-0.5-TZ/24-2451545)/36525,t2=t*t;
    double m=rad(357.52910+35999.05030*t-0.0001559*t2-0.00000048*t*t2);
    double l=280.46645+36000.76983*t+0.0003032*t2+(1.914600-0.004817*t-0.000014*t2)*Math.sin(m)+(0.019993-0.000101*t)*Math.sin(2*m)+0.000290*Math.sin(3*m);
    return floor((l-360*Math.floor(l/360))/30);
  }
  private static int jd(LocalDate d){return Math.toIntExact(d.toEpochDay()+2440588);}
  private static int month11(int y){
    int k=floor((jd(LocalDate.of(y,12,31))-2415021)/SYN);
    int a=moon(k);return sector(a)>=9?moon(k-1):a;
  }
  private static int leapOffset(int a){
    int k=floor(0.5+(a-2415021.076998695)/SYN),i=1,last=sector(moon(k+i));
    do {i++;int next=sector(moon(k+i));if(next==last)return i-1;last=next;}while(i<14);
    throw new IllegalStateException("No leap month found");
  }
  public record Date(int day,int month,int year,boolean leap){}
  public static Date fromInstant(Instant instant){return fromSolar(instant.atOffset(ZoneOffset.ofHours(7)).toLocalDate());}
  public static Date fromSolar(LocalDate date){
    int y=date.getYear();if(y<1900||y>2099)throw new IllegalArgumentException("Supported years 1900–2099");
    int day=jd(date),k=floor((day-2415021.076998695)/SYN),start=moon(k+1);
    while(start>day){k--;start=moon(k+1);}
    while(moon(k+2)<=day){k++;start=moon(k+1);}
    if(start>day||moon(k+2)<=day)throw new IllegalStateException("Invalid lunar month boundary");
    int a=month11(y),b=a,ly;
    if(a>=start){ly=y;a=month11(y-1);}else{ly=y+1;b=month11(y+1);}
    int diff=floor((start-a)/29.0),m=diff+11;boolean leap=false;
    if(b-a>365){int off=leapOffset(a);if(diff>=off){m=diff+10;leap=diff==off;}}
    if(m>12)m-=12;if(m>=11&&diff<4)ly--;
    return new Date(day-start+1,m,ly,leap);
  }
}
