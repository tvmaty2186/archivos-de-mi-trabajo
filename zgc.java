package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.cloudmessaging.zzf;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zgc implements ServiceConnection {
    public py5 c;
    public final /* synthetic */ vhc f;
    public int a = 0;
    public final Messenger b = new Messenger(new zzf(Looper.getMainLooper(), new Handler.Callback() { // from class: ufc
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i2 = message.arg1;
            zgc zgcVar = this.a;
            synchronized (zgcVar) {
                try {
                    rhc rhcVar = (rhc) zgcVar.e.get(i2);
                    if (rhcVar == null) {
                        return true;
                    }
                    zgcVar.e.remove(i2);
                    zgcVar.c();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        rhcVar.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    rhcVar.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));
    public final ArrayDeque d = new ArrayDeque();
    public final SparseArray e = new SparseArray();

    public /* synthetic */ zgc(vhc vhcVar) {
        this.f = vhcVar;
    }

    public final synchronized void a(int i2, String str) {
        b(i2, str, null);
    }

    public final synchronized void b(int i2, String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i3 = this.a;
            if (i3 == 0) {
                throw new IllegalStateException();
            }
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            this.a = 4;
            ConnectionTracker.getInstance().unbindService(this.f.a, this);
            zzt zztVar = new zzt(i2, str, securityException);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((rhc) it.next()).c(zztVar);
            }
            this.d.clear();
            int i4 = 0;
            while (true) {
                int size = this.e.size();
                SparseArray sparseArray = this.e;
                if (i4 >= size) {
                    sparseArray.clear();
                    return;
                } else {
                    ((rhc) sparseArray.valueAt(i4)).c(zztVar);
                    i4++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
            this.a = 3;
            ConnectionTracker.getInstance().unbindService(this.f.a, this);
        }
    }

    public final synchronized boolean d(rhc rhcVar) {
        int i2 = this.a;
        int i3 = 0;
        int i4 = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                this.d.add(rhcVar);
                return true;
            }
            if (i2 != 2) {
                return false;
            }
            this.d.add(rhcVar);
            this.f.b.execute(new tec(this, i3));
            return true;
        }
        this.d.add(rhcVar);
        Preconditions.checkState(this.a == 0);
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (ConnectionTracker.getInstance().bindService(this.f.a, intent, this, 1)) {
                this.f.b.schedule(new tec(this, i4), 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f.b.execute(new ms5(this, iBinder, 2));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f.b.execute(new cfa(this, 16));
    }
}
