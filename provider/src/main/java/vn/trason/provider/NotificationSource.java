package vn.trason.provider;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.RemoteException;
import androidx.wear.watchface.complications.datasource.*;
import androidx.wear.watchface.complications.data.*;
public class NotificationSource extends ComplicationDataSourceService {
 private ShortTextComplicationData data(String s,boolean live){
 var b=new ShortTextComplicationData.Builder(new PlainComplicationText.Builder(s).build(),new PlainComplicationText.Builder("Thông báo mới").build());
 if(live)b.setTapAction(PendingIntent.getActivity(this,42,new Intent(this,NotificationDetail.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT));
 return b.build();
 }
 @Override public ComplicationData getPreviewData(ComplicationType t){return t==ComplicationType.SHORT_TEXT?data("Zalo",false):null;}
 @Override public void onComplicationRequest(ComplicationRequest r,ComplicationRequestListener l){
 if(r.getComplicationType()!=ComplicationType.SHORT_TEXT){try{l.onComplicationData(null);}catch(RemoteException ignored){}return;}
 NotificationData.read(this,e->{String s=e==null?"—":e.body();if(s.length()>7)s=s.substring(0,6)+"…";try{l.onComplicationData(data(s,true));}catch(RemoteException ignored){}});
 }
}
