package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import coil.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f5a implements ComponentCallbacks2 {
    public final Context a;
    public final WeakReference b;
    public final tz6 c;
    public volatile boolean d;
    public final AtomicBoolean e;

    public f5a(b bVar, Context context, boolean z) {
        tz6 t57Var;
        ConnectivityManager connectivityManager;
        this.a = context;
        this.b = new WeakReference(bVar);
        if (z && (connectivityManager = (ConnectivityManager) pq1.getSystemService(context, ConnectivityManager.class)) != null && pq1.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                t57Var = new rl7(connectivityManager, this);
            } catch (Exception unused) {
                t57Var = new t57(9);
            }
        } else {
            t57Var = new t57(9);
        }
        this.c = t57Var;
        this.d = t57Var.v();
        this.e = new AtomicBoolean(false);
    }

    public final void a() {
        if (this.e.getAndSet(true)) {
            return;
        }
        this.a.unregisterComponentCallbacks(this);
        this.c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (((b) this.b.get()) == null) {
            a();
            Unit unit = Unit.a;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        Unit unit;
        b bVar = (b) this.b.get();
        if (bVar != null) {
            rg6 rg6Var = (rg6) bVar.c.getValue();
            if (rg6Var != null) {
                ln8 ln8Var = (ln8) rg6Var;
                ln8Var.a.b(i2);
                m10 m10Var = ln8Var.b;
                synchronized (m10Var) {
                    if (i2 >= 10 && i2 != 20) {
                        m10Var.k();
                    }
                }
            }
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            a();
        }
    }
}
