package vn.trason.provider;
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceService;
import androidx.wear.watchface.complications.datasource.ComplicationRequest;
import androidx.wear.watchface.complications.data.*;
import java.time.Instant;
import vn.trason.lunar.VietnameseLunar;
public class LunarService extends ComplicationDataSourceService {
 private ShortTextComplicationData data(String value,String description){
  return new ShortTextComplicationData.Builder(new PlainComplicationText.Builder(value).build(),new PlainComplicationText.Builder(description).build()).build();
 }
 @Override public ComplicationData getPreviewData(ComplicationType type){
  return type==ComplicationType.SHORT_TEXT?data("1/1","Âm lịch mẫu"):null;
 }
 @Override public void onComplicationRequest(ComplicationRequest request,ComplicationRequestListener listener){
  if(request.getComplicationType()!=ComplicationType.SHORT_TEXT){listener.onComplicationData(null);return;}
  try{
   var d=VietnameseLunar.fromInstant(Instant.now());
   String value=d.day()+"/"+d.month()+(d.leap()?"N":"");
   listener.onComplicationData(data(value,"Âm lịch ngày "+d.day()+" tháng "+d.month()+(d.leap()?" nhuận":"")));
  }catch(IllegalArgumentException e){listener.onComplicationData(data("—","Ngoài phạm vi lịch"));}
 }
}
