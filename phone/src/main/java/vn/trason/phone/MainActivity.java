package vn.trason.phone;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.widget.*;
import androidx.work.WorkManager;
public class MainActivity extends Activity {
 private TextView status;
 @Override protected void onResume(){super.onResume();if(status!=null)status.setText(getSharedPreferences("relay_status",MODE_PRIVATE).getString("state","Chưa nhận sự kiện từ dịch vụ"));}
 @Override public void onCreate(Bundle b){super.onCreate(b);if(android.os.Build.VERSION.SDK_INT>=30)getWindow().setDecorFitsSystemWindows(true);
 WorkManager.getInstance(this).cancelUniqueWork("trason-battery");
 LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(24,24,24,24);
 TextView t=new TextView(this);t.setText("Thông báo TRA SON — chỉ đồng bộ ứng dụng được chọn. Nội dung có thể xuất hiện trên đồng hồ.");
 l.addView(t);status=new TextView(this);l.addView(status);
 String[] names={"Zalo","Messenger","Google Messages","Samsung Messages"};
 String[] packages={"com.zing.zalo","com.facebook.orca","com.google.android.apps.messaging","com.samsung.android.messaging"};
 android.content.SharedPreferences prefs=getSharedPreferences("notifications",MODE_PRIVATE);
 for(int i=0;i<names.length;i++){String pkg=packages[i];CheckBox c=new CheckBox(this);c.setText(names[i]);c.setChecked(prefs.getBoolean(pkg,false));c.setOnCheckedChangeListener((v,on)->{prefs.edit().putBoolean(pkg,on).apply();NotificationRelay.clear(this);});l.addView(c);}
 java.util.HashSet<String> found=new java.util.HashSet<>();
 Intent launch=new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);
 for(android.content.pm.ResolveInfo info:getPackageManager().queryIntentActivities(launch,0)){
 String label=info.loadLabel(getPackageManager()).toString();String pkg=info.activityInfo.packageName;
 if(!label.toLowerCase(java.util.Locale.ROOT).contains("signet")||!found.add(pkg))continue;
 CheckBox c=new CheckBox(this);c.setText(label);c.setChecked(prefs.getBoolean(pkg,false));c.setOnCheckedChangeListener((v,on)->{prefs.edit().putBoolean(pkg,on).apply();NotificationRelay.clear(this);});l.addView(c);}
 if(found.isEmpty()){TextView missing=new TextView(this);missing.setText("Chưa tìm thấy Signet trong ứng dụng đã cài");l.addView(missing);}
 Button refresh=new Button(this);refresh.setText("Kiểm tra trạng thái");refresh.setOnClickListener(v->onResume());l.addView(refresh);
 Button grant=new Button(this);grant.setText("Cấp quyền truy cập thông báo");grant.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));l.addView(grant);
 Button clear=new Button(this);clear.setText("Xóa nội dung trên đồng hồ");clear.setOnClickListener(v->NotificationRelay.clear(this));l.addView(clear);ScrollView scroll=new ScrollView(this);scroll.setClipToPadding(false);scroll.addView(l);setContentView(scroll);scroll.setOnApplyWindowInsetsListener((v,insets)->{if(android.os.Build.VERSION.SDK_INT>=30){android.graphics.Insets i=insets.getInsets(android.view.WindowInsets.Type.systemBars());v.setPadding(i.left,i.top,i.right,i.bottom);}return insets;});
 }
}
