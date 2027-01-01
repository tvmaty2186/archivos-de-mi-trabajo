package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kub implements ServiceConnection {
    public final Context a;
    public final Intent b;
    public final ScheduledThreadPoolExecutor c;
    public final ArrayDeque d;
    public hub e;
    public boolean f;

    public kub(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.d = new ArrayDeque();
        this.f = false;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        while (true) {
            try {
                if (this.d.isEmpty()) {
                    return;
                }
                hub hubVar = this.e;
                if (hubVar == null || !hubVar.isBinderAlive()) {
                    if (!this.f) {
                        this.f = true;
                        try {
                            if (!ConnectionTracker.getInstance().bindService(this.a, this.b, this, 65)) {
                                Log.e("FirebaseMessaging", "binding to the service failed");
                                this.f = false;
                                ArrayDeque arrayDeque = this.d;
                                while (!arrayDeque.isEmpty()) {
                                    ((jub) arrayDeque.poll()).b.trySetResult(null);
                                }
                            }
                        } catch (SecurityException e) {
                            Log.e("FirebaseMessaging", "Exception while binding the service", e);
                        }
                    }
                    return;
                }
                this.e.a((jub) this.d.poll());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Task b(Intent intent) {
        jub jubVar;
        jubVar = new jub(intent);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.c;
        jubVar.b.getTask().addOnCompleteListener(scheduledThreadPoolExecutor, new eya(scheduledThreadPoolExecutor.schedule(new iub(jubVar, 0), 20L, TimeUnit.SECONDS), 9));
        this.d.add(jubVar);
        a();
        return jubVar.b.getTask();
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.f = false;
            if (iBinder instanceof hub) {
                this.e = (hub) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            ArrayDeque arrayDeque = this.d;
            while (!arrayDeque.isEmpty()) {
                ((jub) arrayDeque.poll()).b.trySetResult(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        a();
    }
}
