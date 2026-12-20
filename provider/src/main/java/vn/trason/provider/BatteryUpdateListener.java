package vn.trason.provider;
import android.content.ComponentName;
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester;
import com.google.android.gms.wearable.*;
public class BatteryUpdateListener extends WearableListenerService {
 @Override public void onDataChanged(DataEventBuffer events){
  for(DataEvent event:events){
   if("/trason/battery".equals(event.getDataItem().getUri().getPath())){
    ComplicationDataSourceUpdateRequester.create(this,new ComponentName(this,BatteryService.class)).requestUpdateAll();
    break;
   }
  }
 }
}
