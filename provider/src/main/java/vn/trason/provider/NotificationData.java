package vn.trason.provider;
import android.content.Context;
import com.google.android.gms.wearable.*;
import java.util.function.Consumer;
final class NotificationData {
 record Entry(String app,String title,String body){}
 static void read(Context c,Consumer<Entry> callback){
 Wearable.getDataClient(c).getDataItems().addOnSuccessListener(items->{
 Entry result=null;long latest=0;
 try{for(DataItem i:items){if(!"/trason/notification".equals(i.getUri().getPath()))continue;DataMap m=DataMapItem.fromDataItem(i).getDataMap();long t=m.getLong("timestamp",0);if(t<=latest)continue;latest=t;long age=System.currentTimeMillis()-t;String app=m.getString("app",""),body=m.getString("body","");result=age>=0&&age<=900000&&!app.isEmpty()&&!body.isEmpty()?new Entry(app,m.getString("title",""),body):null;}}catch(RuntimeException malformed){result=null;}finally{items.release();}
 callback.accept(result);
 }).addOnFailureListener(e->callback.accept(null));
 }
}
