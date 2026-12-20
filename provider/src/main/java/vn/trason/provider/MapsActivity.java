package vn.trason.provider;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.widget.Toast;
public class MapsActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);
  try{Intent i=getPackageManager().getLaunchIntentForPackage("com.google.android.apps.maps");if(i==null)throw new ActivityNotFoundException();startActivity(i);}
  catch(ActivityNotFoundException|SecurityException e){Toast.makeText(this,"Google Maps chưa khả dụng",Toast.LENGTH_SHORT).show();}
  finally{finish();}
 }
}
