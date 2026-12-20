package vn.trason.provider;
import androidx.wear.watchface.complications.datasource.*;
import androidx.wear.watchface.complications.data.*;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.wearable.*;
public class BatteryService extends ComplicationDataSourceService {
 private ShortTextComplicationData data(String s){return new ShortTextComplicationData.Builder(new PlainComplicationText.Builder(s).build(),new PlainComplicationText.Builder("Pin điện thoại "+s).build()).build();}
 @Override public ComplicationData getPreviewData(ComplicationType t){return t==ComplicationType.SHORT_TEXT?data("75%"):null;}
 private void send(ComplicationRequestListener l,ComplicationData d){try{l.onComplicationData(d);}catch(RemoteException e){Log.w("TraSonBattery","Host disconnected",e);}}
 @Override public void onComplicationRequest(ComplicationRequest r,ComplicationRequestListener l){
 if(r.getComplicationType()!=ComplicationType.SHORT_TEXT){send(l,null);return;}
 Wearable.getDataClient(this).getDataItems().addOnSuccessListener(items->{
 int level=-1;long newest=0;
 try{for(DataItem item:items){if(!"/trason/battery".equals(item.getUri().getPath()))continue;DataMap map=DataMapItem.fromDataItem(item).getDataMap();long ts=map.getLong("timestamp",0);int n=map.getInt("level",-1);long age=System.currentTimeMillis()-ts;if(n>=0&&n<=100&&age>=0&&age<=1800000&&ts>newest){newest=ts;level=n;}}}finally{items.release();}
 send(l,data(level<0?"—":level+"%"));
 }).addOnFailureListener(e->send(l,data("—")));
 }
}
