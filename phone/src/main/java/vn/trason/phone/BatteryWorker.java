package vn.trason.phone;
import android.content.Context;
import android.os.BatteryManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.tasks.Tasks;
import com.google.android.gms.wearable.*;
import java.util.concurrent.TimeUnit;
public class BatteryWorker extends Worker {
 public BatteryWorker(Context c,WorkerParameters p){super(c,p);}
 @Override public Result doWork(){
  int level=getApplicationContext().getSystemService(BatteryManager.class).getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
  if(level<0||level>100)return Result.failure();
  PutDataMapRequest req=PutDataMapRequest.create("/trason/battery");
  req.getDataMap().putInt("level",level);
  req.getDataMap().putLong("timestamp",System.currentTimeMillis());
  try{Tasks.await(Wearable.getDataClient(getApplicationContext()).putDataItem(req.asPutDataRequest().setUrgent()),20,TimeUnit.SECONDS);return Result.success();}
  catch(InterruptedException e){Thread.currentThread().interrupt();return Result.retry();}
  catch(Exception e){return getRunAttemptCount()<3?Result.retry():Result.failure();}
 }
}
