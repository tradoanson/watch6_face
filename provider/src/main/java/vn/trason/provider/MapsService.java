package vn.trason.provider;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import androidx.wear.watchface.complications.datasource.*;
import androidx.wear.watchface.complications.data.*;
public class MapsService extends ComplicationDataSourceService {
 private ShortTextComplicationData data(boolean live){
  ShortTextComplicationData.Builder b=new ShortTextComplicationData.Builder(new PlainComplicationText.Builder("Maps").build(),new PlainComplicationText.Builder("Mở Google Maps").build());
  if(live)b.setTapAction(PendingIntent.getActivity(this,8,new Intent(this,MapsActivity.class),PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT));
  return b.build();
 }
 @Override public ComplicationData getPreviewData(ComplicationType t){return t==ComplicationType.SHORT_TEXT?data(false):null;}
 @Override public void onComplicationRequest(ComplicationRequest r,ComplicationRequestListener l){try{l.onComplicationData(r.getComplicationType()==ComplicationType.SHORT_TEXT?data(true):null);}catch(RemoteException e){Log.w("TraSonMaps","Host disconnected",e);}}
}
