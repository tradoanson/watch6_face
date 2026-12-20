package vn.trason.phone;
import android.app.Notification;
import android.content.Context;
import android.service.notification.*;
import com.google.android.gms.wearable.*;
public class NotificationRelay extends NotificationListenerService {
 private String lastKey;
 static void publish(Context c,String app,String title,String body){
 PutDataMapRequest r=PutDataMapRequest.create("/trason/notification");
 r.getDataMap().putString("app",app);r.getDataMap().putString("title",title);r.getDataMap().putString("body",body);r.getDataMap().putLong("timestamp",System.currentTimeMillis());
 Wearable.getDataClient(c).putDataItem(r.asPutDataRequest().setUrgent());
 }
 static void clear(Context c){publish(c,"","","");}
 private static String text(CharSequence s,int max){if(s==null)return "";String v=s.toString().replaceAll("[\\r\\n]+"," ").trim();return v.substring(0,Math.min(v.length(),max));}
 @Override public void onNotificationPosted(StatusBarNotification s){
 String pkg=s.getPackageName();if(!getSharedPreferences("notifications",MODE_PRIVATE).getBoolean(pkg,false))return;
 Notification n=s.getNotification();if((n.flags & Notification.FLAG_GROUP_SUMMARY)!=0||n.visibility==Notification.VISIBILITY_SECRET||n.extras==null)return;
 String title=text(n.extras.getCharSequence(Notification.EXTRA_TITLE),80),body=text(n.extras.getCharSequence(Notification.EXTRA_TEXT),240);
 if(body.isEmpty())return;
 String app=pkg.equals("com.zing.zalo")?"Zalo":pkg.equals("com.facebook.orca")?"Messenger":"SMS";
 lastKey=s.getKey();publish(this,app,title,body);
 }
 @Override public void onNotificationRemoved(StatusBarNotification s){if(s.getKey().equals(lastKey)){lastKey=null;clear(this);}}
 @Override public void onListenerDisconnected(){lastKey=null;clear(this);}
}
