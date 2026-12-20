package vn.trason.phone;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.widget.*;
import androidx.work.WorkManager;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);
 WorkManager.getInstance(this).cancelUniqueWork("trason-battery");
 LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,24,24,24);
 TextView t=new TextView(this);t.setText("Thông báo TRA SON — chỉ đồng bộ ứng dụng được chọn. Nội dung có thể xuất hiện trên đồng hồ.");
 l.addView(t);
 String[] names={"Zalo","Messenger","Google Messages","Samsung Messages"};
 String[] packages={"com.zing.zalo","com.facebook.orca","com.google.android.apps.messaging","com.samsung.android.messaging"};
 android.content.SharedPreferences prefs=getSharedPreferences("notifications",MODE_PRIVATE);
 for(int i=0;i<names.length;i++){String pkg=packages[i];CheckBox c=new CheckBox(this);c.setText(names[i]);c.setChecked(prefs.getBoolean(pkg,false));c.setOnCheckedChangeListener((v,on)->{prefs.edit().putBoolean(pkg,on).apply();NotificationRelay.clear(this);});l.addView(c);}
 Button grant=new Button(this);grant.setText("Cấp quyền truy cập thông báo");grant.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));l.addView(grant);
 Button clear=new Button(this);clear.setText("Xóa nội dung trên đồng hồ");clear.setOnClickListener(v->NotificationRelay.clear(this));l.addView(clear);setContentView(l);
 }
}
