package vn.trason.provider;
import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.view.WindowManager;
public class NotificationDetail extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);ScrollView scroll=new ScrollView(this);TextView t=new TextView(this);t.setPadding(24,24,24,24);t.setText("Đang đọc…");scroll.addView(t);setContentView(scroll);NotificationData.read(this,e->t.setText(e==null?"Không có thông báo mới":e.app()+"\n"+e.title()+"\n"+e.body()));}
}
