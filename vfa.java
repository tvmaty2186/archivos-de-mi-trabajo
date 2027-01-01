package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.measurement.internal.b;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vfa implements Runnable {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Boolean f4383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Boolean f4384i;
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public vfa(tfa tfaVar, Context context, vj6 vj6Var, long j) {
        this.a = 0;
        this.f = tfaVar;
        this.c = context;
        this.b = j;
        this.d = vj6Var;
        this.e = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean zBooleanValue;
        synchronized (g) {
            try {
                Boolean bool = f4384i;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f4384i = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean c(Context context) {
        boolean zBooleanValue;
        synchronized (g) {
            try {
                Boolean bool = f4383h;
                if (bool == null && bool == null) {
                    zBooleanValue = context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                f4383h = Boolean.valueOf(zBooleanValue);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public synchronized boolean d() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.c).getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        int i2 = this.a;
        long j = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.f;
        switch (i2) {
            case 0:
                tfa tfaVar = (tfa) obj4;
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) obj;
                Context context = (Context) obj3;
                if (c(context)) {
                    wakeLock.acquire(180000L);
                }
                try {
                    tfaVar.d(true);
                    if (!((vj6) obj2).c()) {
                        tfaVar.d(false);
                        if (!zC) {
                            return;
                        }
                    } else if (!a(context) || d()) {
                        if (tfaVar.e()) {
                            tfaVar.d(false);
                        } else {
                            tfaVar.f(j);
                        }
                        if (!zC) {
                            return;
                        }
                    } else {
                        ufa ufaVar = new ufa();
                        ufaVar.a = this;
                        context.registerReceiver(ufaVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        if (!zC) {
                            return;
                        }
                    }
                } catch (IOException e) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                    tfaVar.d(false);
                    if (!zC) {
                        return;
                    }
                } finally {
                    if (c(context)) {
                        try {
                            wakeLock.release();
                        } catch (RuntimeException unused) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                        break;
                    }
                }
                try {
                    return;
                } catch (RuntimeException unused2) {
                    return;
                }
            case 1:
                String str = (String) obj2;
                b bVar = ((pec) obj4).a;
                String str2 = (String) obj3;
                if (str2 == null) {
                    bVar.zzl().I();
                    String str3 = bVar.G;
                    if (str3 == null || str3.equals(str)) {
                        bVar.G = str;
                        bVar.F = null;
                        return;
                    }
                    return;
                }
                sfc sfcVar = new sfc((String) obj, str2, j);
                bVar.zzl().I();
                String str4 = bVar.G;
                if (str4 != null) {
                    str4.equals(str);
                }
                bVar.G = str;
                bVar.F = sfcVar;
                return;
            case 2:
                ((bfc) obj4).P(this.b, this.e, (String) obj3, (String) obj2);
                return;
            default:
                tfc tfcVar = (tfc) obj4;
                Bundle bundle = (Bundle) obj3;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                tfcVar.S((sfc) obj2, (sfc) obj, this.b, true, tfcVar.H().T("screen_view", bundle, null, false));
                return;
        }
    }

    public /* synthetic */ vfa(int i2, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.a = i2;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.b = j;
        this.f = obj;
    }
}
