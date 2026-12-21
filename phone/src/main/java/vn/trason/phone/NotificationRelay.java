package vn.trason.phone;
import android.app.Notification;
import android.content.Context;
import android.service.notification.*;
import com.google.android.gms.wearable.*;
public class NotificationRelay extends NotificationListenerService {
 private String lastKey;
 static void status(Context c,String s){c.getSharedPreferences("relay_status",MODE_PRIVATE).edit().putString("state",s).apply();}
 @Override public void onListenerConnected(){status(this,"Dịch vụ đã kết nối — chờ thông báo mới");}
 static void publish(Context c,String app,String title,String body){
 PutDataMapRequest r=PutDataMapRequest.create("/trason/notification");
 r.getDataMap().putString("app",app);r.getDataMap().putString("title",title);r.getDataMap().putString("body",body);r.getDataMap().putLong("timestamp",System.currentTimeMillis());
 Wearable.getDataClient(c).putDataItem(r.asPutDataRequest().setUrgent()).addOnSuccessListener(v->status(c,app.isEmpty()?"Đã gửi yêu cầu xóa":"Đã lưu dữ liệu "+app+" vào Data Layer (chưa xác nhận Watch6 nhận)")).addOnFailureListener(e->status(c,"Lỗi gửi Data Layer"));
 }
 static void clear(Context c){publish(c,"","","");}
 private static String text(CharSequence s,int max){if(s==null)return "";String v=s.toString().replaceAll("[\\r\\n]+"," ").trim();return v.substring(0,Math.min(v.length(),max));}
 @Override public void onNotificationPosted(StatusBarNotification s){
 String pkg=s.getPackageName();if(!getSharedPreferences("notifications",MODE_PRIVATE).getBoolean(pkg,false))return;
 Notification n=s.getNotification();if((n.flags & Notification.FLAG_GROUP_SUMMARY)!=0||n.visibility==Notification.VISIBILITY_SECRET||n.extras==null)return;
 String title=text(n.extras.getCharSequence(Notification.EXTRA_TITLE),80),body=text(n.extras.getCharSequence(Notification.EXTRA_TEXT),240);
 if(body.isEmpty())body=text(n.extras.getCharSequence(Notification.EXTRA_BIG_TEXT),240);
 if(body.isEmpty()){CharSequence[] lines=n.extras.getCharSequenceArray(Notification.EXTRA_TEXT_LINES);if(lines!=null&&lines.length>0)body=text(lines[lines.length-1],240);}
 if(body.isEmpty()){status(this,"Đã nhận sự kiện nhưng không có nội dung");return;}
 String app=pkg;try{app=getPackageManager().getApplicationLabel(getPackageManager().getApplicationInfo(pkg,0)).toString();}catch(android.content.pm.PackageManager.NameNotFoundException ignored){}
 lastKey=s.getKey();publish(this,app,title,body);
 }
 @Override public void onNotificationRemoved(StatusBarNotification s){if(s.getKey().equals(lastKey)){lastKey=null;clear(this);}}
 @Override public void onListenerDisconnected(){lastKey=null;clear(this);status(this,"Dịch vụ mất kết nối");}
}
