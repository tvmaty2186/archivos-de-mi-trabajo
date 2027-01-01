package defpackage;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t07 {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final q07 c = new q07();
    public static final py5 d = new py5(21);
    public static final mr6 e;
    public static final mr6 f;
    public static final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Handler f4160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile Context f4161i;
    public static final s j;
    public static volatile boolean k;
    public static volatile boolean l;
    public static volatile long m;
    public static volatile ConnectivityManager n;
    public static long o;
    public static boolean p;
    public static final r07 q;

    static {
        mr6 mr6Var = new mr6();
        e = mr6Var;
        f = mr6Var;
        g = a.b(new xt6(8));
        j = new s(25);
        o = -30000L;
        p = true;
        q = new r07();
    }

    public static Context a(Context context) {
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            return application;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        zg0.p("Application 尚未就绪");
        return null;
    }

    public static ConnectivityManager b(Context context) {
        ConnectivityManager connectivityManager = n;
        if (connectivityManager != null) {
            return connectivityManager;
        }
        Object systemService = a(context).getSystemService("connectivity");
        systemService.getClass();
        ConnectivityManager connectivityManager2 = (ConnectivityManager) systemService;
        n = connectivityManager2;
        return connectivityManager2;
    }

    public static final n07 c(Context context) {
        context.getClass();
        q07 q07Var = c;
        p07 p07Var = q07Var.a;
        n07 n07Var = p07Var != null ? p07Var.a : null;
        if (n07Var != null && a.get()) {
            if (k && !l) {
                return n07Var;
            }
            k();
            return n07Var;
        }
        boolean zB = Intrinsics.b(Looper.myLooper(), Looper.getMainLooper());
        try {
            n07 n07VarA = q07Var.a(zB, new ib(context, 8), new ib(context, 9));
            if (!k || l) {
                k();
            }
            return n07VarA;
        } finally {
            if (zB && !a.get()) {
                l(context);
            }
        }
    }

    public static void d(n07 n07Var) {
        q07 q07Var = c;
        q07Var.getClass();
        q07Var.a = new p07(n07Var, null);
        mr6 mr6Var = e;
        if (Intrinsics.b(mr6Var.getValue(), n07Var)) {
            return;
        }
        mr6Var.setValue(n07Var);
    }

    public static n07 e(ConnectivityManager connectivityManager, boolean z) {
        Network activeNetwork = connectivityManager.getActiveNetwork();
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean zB = Intrinsics.b(activeNetwork, connectivityManager.getActiveNetwork());
        Long lValueOf = null;
        if (!zB && z) {
            return null;
        }
        if (zB && activeNetwork != null) {
            lValueOf = Long.valueOf(activeNetwork.getNetworkHandle());
        }
        return new n07(lValueOf, activeNetworkInfo != null && activeNetworkInfo.isConnected(), activeNetworkInfo != null && activeNetworkInfo.isAvailable(), activeNetworkInfo != null ? activeNetworkInfo.getType() : -1, activeNetworkInfo != null ? activeNetworkInfo.getSubtype() : 0);
    }

    public static Boolean f(Context context, boolean z) {
        try {
            return Boolean.valueOf(d.F(z, new ib(context, 10)));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            Log.e("NetworkStateManager", "读取 VPN 状态失败: " + e3);
            return null;
        }
    }

    public static void g() {
        Context context;
        Long lValueOf = 30000L;
        Handler handler = f4160h;
        if (handler == null || (context = f4161i) == null) {
            return;
        }
        handler.removeCallbacks(j);
        m = SystemClock.elapsedRealtime();
        try {
            ConnectivityManager connectivityManagerB = b(context);
            i(connectivityManagerB);
            Long lValueOf2 = null;
            Long l2 = f(context, true) == null ? lValueOf : null;
            try {
                n07 n07VarE = e(connectivityManagerB, true);
                if (n07VarE != null) {
                    ((Handler) g.getValue()).post(new zo6(n07VarE, 10));
                    l = false;
                    lValueOf = l2;
                } else {
                    l = true;
                    lValueOf = 100L;
                }
            } catch (Exception e2) {
                l = true;
                Log.e("NetworkStateManager", "刷新网络状态失败: " + e2);
            }
            if (!k && p) {
                long jElapsedRealtime = 30000 - (SystemClock.elapsedRealtime() - o);
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
                lValueOf2 = Long.valueOf(jElapsedRealtime);
            }
            if (lValueOf2 != null) {
                lValueOf = lValueOf == null ? lValueOf2 : Long.valueOf(Math.min(lValueOf2.longValue(), lValueOf.longValue()));
            }
            if (lValueOf != null) {
                handler.postDelayed(j, lValueOf.longValue());
            }
        } catch (Exception e3) {
            l = true;
            Log.e("NetworkStateManager", "获取网络服务失败: " + e3);
            handler.postDelayed(j, 30000L);
        }
    }

    public static final boolean h(Context context) {
        context.getClass();
        Boolean boolF = f(context, true);
        if (boolF == null) {
            k();
        }
        if (boolF != null) {
            return boolF.booleanValue();
        }
        ikb ikbVar = (ikb) ((AtomicReference) d.c).get();
        return Intrinsics.b(ikbVar != null ? Boolean.valueOf(ikbVar.b) : null, Boolean.TRUE);
    }

    public static void i(ConnectivityManager connectivityManager) {
        if (k || !p || SystemClock.elapsedRealtime() - o < 30000) {
            return;
        }
        o = SystemClock.elapsedRealtime();
        try {
            connectivityManager.registerDefaultNetworkCallback(q);
            k = true;
        } catch (Exception e2) {
            Log.e("NetworkStateManager", "注册网络监听失败: " + e2);
        } catch (LinkageError e3) {
            p = false;
            Log.e("NetworkStateManager", "网络监听接口不可用: " + e3);
        }
    }

    public static void j() {
        Handler handler = f4160h;
        if (handler == null) {
            return;
        }
        AtomicBoolean atomicBoolean = b;
        if (atomicBoolean.compareAndSet(false, true) && !handler.post(new s(24))) {
            atomicBoolean.set(false);
        }
    }

    public static void k() {
        if (SystemClock.elapsedRealtime() - m >= 2000) {
            j();
        }
    }

    public static void l(Context context) {
        if (a.compareAndSet(false, true)) {
            try {
                f4161i = a(context);
                p07 p07Var = c.a;
                n07 n07Var = p07Var != null ? p07Var.a : null;
                if (n07Var != null) {
                    d(n07Var);
                }
                new s07("reelshort-network-state", 10).start();
            } catch (Exception e2) {
                a.set(false);
                Log.e("NetworkStateManager", "启动网络线程失败: " + e2);
            }
        }
    }
}
