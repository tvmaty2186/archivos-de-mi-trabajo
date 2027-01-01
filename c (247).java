package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.Task;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.model.j0;
import com.vungle.ads.internal.network.w;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.ap1;
import defpackage.eya;
import defpackage.px8;
import defpackage.y02;
import defpackage.yrb;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {
    public final Context a;
    public final j b;
    public final PowerManager c;
    public final AudioManager d;
    public Long e;
    public String f;
    public Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j0 f2536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2537i;

    public c(Context context, j jVar, PowerManager powerManager, AudioManager audioManager) {
        context.getClass();
        jVar.getClass();
        powerManager.getClass();
        audioManager.getClass();
        this.a = context;
        this.b = jVar;
        this.c = powerManager;
        this.d = audioManager;
        p();
    }

    public final j0 a() {
        j0 j0Var;
        String strA;
        j0 j0Var2 = this.f2536h;
        if (j0Var2 != null && (strA = j0Var2.a()) != null && strA.length() != 0) {
            return j0Var2;
        }
        boolean z = true;
        if (kotlin.text.d.q(Build.MANUFACTURER, "Amazon", true)) {
            j0Var = new j0();
            try {
                ContentResolver contentResolver = this.a.getContentResolver();
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                    z = false;
                }
                j0Var.b = z;
                j0Var.a = Settings.Secure.getString(contentResolver, "advertising_id");
            } catch (Settings.SettingNotFoundException e) {
                boolean z2 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info: Setting not found.", e);
            } catch (Exception e2) {
                boolean z3 = u.a;
                t.a("AndroidPlatform", "Error getting Amazon advertising info", e2);
            }
        } else {
            j0 j0Var3 = new j0();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a);
                advertisingIdInfo.getClass();
                j0Var3.a(advertisingIdInfo.getId());
                j0Var3.a(advertisingIdInfo.isLimitAdTrackingEnabled());
            } catch (GooglePlayServicesNotAvailableException e3) {
                boolean z4 = u.a;
                StringBuilder sbA = l.a("Play services Not available: ");
                sbA.append(e3.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            } catch (Exception e4) {
                boolean z5 = u.a;
                StringBuilder sbA2 = l.a("Error getting Google advertising info: ");
                sbA2.append(e4.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            } catch (NoClassDefFoundError e5) {
                boolean z6 = u.a;
                StringBuilder sbA3 = l.a("Play services Not available: ");
                sbA3.append(e5.getLocalizedMessage());
                t.b("AndroidPlatform", sbA3.toString());
                j0Var3.a(Settings.Secure.getString(this.a.getContentResolver(), "advertising_id"));
            }
            j0Var = j0Var3;
        }
        this.f2536h = j0Var;
        return j0Var;
    }

    public final String b() {
        return this.f;
    }

    public final Integer c() {
        return this.g;
    }

    public final long d() {
        return Build.TIME;
    }

    public final String e() {
        return a.a(this.a);
    }

    public final String f() {
        String str = this.f2537i;
        if (str != null) {
            return str;
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.a;
            String str2 = (i2 >= 33 ? context.getPackageManager().getPackageInfo("com.android.vending", PackageManager.PackageInfoFlags.of(0L)) : context.getPackageManager().getPackageInfo("com.android.vending", 0)).versionName;
            this.f2537i = str2;
            return str2;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final long g() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    public final long h() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.a;
            objH = Result.m806constructorimpl(Long.valueOf((i2 >= 33 ? context.getPackageManager().getPackageInfo("android", PackageManager.PackageInfoFlags.of(0L)) : context.getPackageManager().getPackageInfo("android", 0)).firstInstallTime));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            if (thM809exceptionOrNullimpl instanceof PackageManager.NameNotFoundException) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting OS installation time: ");
                sbA.append(((PackageManager.NameNotFoundException) thM809exceptionOrNullimpl).getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            }
            objH = -1L;
        }
        return ((Number) objH).longValue();
    }

    public final long i() {
        Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new b(this.a));
        Long l = this.e;
        if (l != null) {
            return l.longValue();
        }
        long jA = ((FilePreferences) lazyA.getValue()).a("sit", 0L);
        if (jA == 0) {
            jA = System.currentTimeMillis();
            ((FilePreferences) lazyA.getValue()).b("sit", jA).b();
        }
        this.e = Long.valueOf(jA);
        return jA;
    }

    public final String j() {
        return System.getProperty("http.agent");
    }

    public final float k() {
        try {
            float streamVolume = this.d.getStreamVolume(3) / this.d.getStreamMaxVolume(3);
            if (!Float.isNaN(streamVolume) && !Float.isInfinite(streamVolume) && streamVolume >= 0.0f) {
                if (streamVolume > 1.0f) {
                    return 1.0f;
                }
                return streamVolume;
            }
        } catch (Exception unused) {
        }
        return 0.0f;
    }

    public final boolean l() {
        return this.c.isPowerSaveMode();
    }

    public final boolean m() {
        try {
            return Intrinsics.b(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e) {
            boolean z = u.a;
            t.a("AndroidPlatform", "Acquiring external storage state failed", e);
            return false;
        }
    }

    public final boolean n() {
        try {
            return this.d.getRingerMode() == 0 || this.d.getRingerMode() == 1;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean o() {
        try {
            return this.d.getStreamVolume(3) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public final void p() {
        String str = this.f;
        if (str == null || str.length() == 0) {
            try {
                AppSetIdClient client = AppSet.getClient(this.a);
                client.getClass();
                Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
                appSetIdInfo.getClass();
                appSetIdInfo.addOnSuccessListener(new eya(this, 13));
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Error getting AppSetID: ");
                sbA.append(e.getLocalizedMessage());
                t.b("AndroidPlatform", sbA.toString());
            } catch (NoClassDefFoundError e2) {
                boolean z2 = u.a;
                StringBuilder sbA2 = l.a("Required libs to get AppSetID Not available: ");
                sbA2.append(e2.getLocalizedMessage());
                t.b("AndroidPlatform", sbA2.toString());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(Context context, j jVar) {
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        Object systemService2 = context.getSystemService("audio");
        systemService2.getClass();
        this(context, jVar, (PowerManager) systemService, (AudioManager) systemService2);
    }

    public static final void a(c cVar, ap1 ap1Var) {
        cVar.getClass();
        ap1Var.getClass();
        g.a(cVar.a, ap1Var);
    }

    public final void a(w wVar) {
        wVar.getClass();
        this.b.execute(new yrb(20, this, wVar));
    }

    public static final void a(c cVar, AppSetIdInfo appSetIdInfo) {
        cVar.getClass();
        if (appSetIdInfo != null) {
            cVar.f = appSetIdInfo.getId();
            cVar.g = Integer.valueOf(appSetIdInfo.getScope());
        }
    }
}
