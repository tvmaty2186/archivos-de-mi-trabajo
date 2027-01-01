package androidx.core.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import defpackage.ai5;
import defpackage.bi5;
import defpackage.ei5;
import defpackage.zg0;
import defpackage.zh5;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    public static final HashMap f = new HashMap();
    public ei5 a;
    public ai5 b;
    public zh5 c;
    public boolean d = false;
    public final ArrayList e;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.e = null;
        } else {
            this.e = new ArrayList();
        }
    }

    public final void a(boolean z) {
        if (this.c == null) {
            this.c = new zh5(this);
            ai5 ai5Var = this.b;
            if (ai5Var != null && z) {
                synchronized (ai5Var) {
                    try {
                        if (!ai5Var.d) {
                            ai5Var.d = true;
                            ai5Var.c.acquire(600000L);
                            ai5Var.b.release();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void b();

    public final void c() {
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.c = null;
                    ArrayList arrayList2 = this.e;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.d) {
                        this.b.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ei5 ei5Var = this.a;
        if (ei5Var != null) {
            return ei5Var.a();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.a = new ei5(this);
            this.b = null;
            return;
        }
        this.a = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap map = f;
        ai5 ai5Var = (ai5) map.get(componentName);
        if (ai5Var == null) {
            if (i2 >= 26) {
                zg0.p("Can't be here without a job id");
                return;
            } else {
                ai5Var = new ai5(this, componentName);
                map.put(componentName, ai5Var);
            }
        }
        this.b = ai5Var;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.d = true;
                this.b.a();
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        if (this.e == null) {
            return 2;
        }
        synchronized (this.b) {
        }
        synchronized (this.e) {
            ArrayList arrayList = this.e;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new bi5(this, intent, i3));
            a(true);
        }
        return 3;
    }
}
