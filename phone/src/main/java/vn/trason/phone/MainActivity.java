package vn.trason.phone;
import android.app.Activity;
import androidx.work.*;
import java.util.concurrent.TimeUnit;
import android.os.Bundle;
import android.os.BatteryManager;
import android.widget.TextView;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.gms.wearable.*;
public class MainActivity extends Activity {
 private TextView status;
 @Override public void onCreate(Bundle b){super.onCreate(b);LinearLayout l=new LinearLayout(this);l.setOrientation(1);status=new TextView(this);Button send=new Button(this);send.setText("Đồng bộ pin");send.setOnClickListener(v->publish());l.addView(status);l.addView(send);setContentView(l);WorkManager.getInstance(this).enqueueUniquePeriodicWork("trason-battery",ExistingPeriodicWorkPolicy.KEEP,new PeriodicWorkRequest.Builder(BatteryWorker.class,15,TimeUnit.MINUTES).build());publish();}
 private void publish(){
 int level=getSystemService(BatteryManager.class).getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
 if(level<0||level>100){status.setText("Không đọc được pin");return;}
 PutDataMapRequest req=PutDataMapRequest.create("/trason/battery");
 req.getDataMap().putInt("level",level);req.getDataMap().putLong("timestamp",System.currentTimeMillis());
 Wearable.getDataClient(this).putDataItem(req.asPutDataRequest().setUrgent()).addOnSuccessListener(x->status.setText("Đã lưu dữ liệu pin "+level+"% để đồng bộ")).addOnFailureListener(e->status.setText("Lỗi đồng bộ: "+e.getMessage()));
 }
}
