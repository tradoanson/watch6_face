package vn.trason.provider;
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceService;
import androidx.wear.watchface.complications.datasource.ComplicationRequest;
import androidx.wear.watchface.complications.data.*;
import java.time.Instant;
import android.os.RemoteException;
import android.util.Log;
import vn.trason.lunar.VietnameseLunar;
public class LunarService extends ComplicationDataSourceService {
 private ShortTextComplicationData data(String value,String description){
  return new ShortTextComplicationData.Builder(new PlainComplicationText.Builder(value).build(),new PlainComplicationText.Builder(description).build()).build();
 }
 @Override public ComplicationData getPreviewData(ComplicationType type){
  return type==ComplicationType.SHORT_TEXT?data("1/1","Âm lịch mẫu"):null;
 }
 private void deliver(ComplicationRequestListener listener, ComplicationData value){
  try { listener.onComplicationData(value); }
  catch(RemoteException e){ Log.w("TraSonLunar","Complication host disconnected",e); }
 }
 @Override public void onComplicationRequest(ComplicationRequest request,ComplicationRequestListener listener){
  if(request.getComplicationType()!=ComplicationType.SHORT_TEXT){deliver(listener,null);return;}
  try{
   var d=VietnameseLunar.fromInstant(Instant.now());
   String value=d.day()+"/"+d.month()+(d.leap()?"N":"");
   deliver(listener,data(value,"Âm lịch ngày "+d.day()+" tháng "+d.month()+(d.leap()?" nhuận":"")));
  }catch(IllegalArgumentException e){deliver(listener,data("—","Ngoài phạm vi lịch"));}
 }
}
