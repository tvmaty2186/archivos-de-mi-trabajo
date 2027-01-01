package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.newleaf.app.android.victor.VictorApplication;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vp {
    public static final fi4 g = new fi4(10);
    public final we a;
    public final Context b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public vp(VictorApplication victorApplication, String str, we weVar) {
        str.getClass();
        this.a = weVar;
        this.b = victorApplication.getApplicationContext();
        final int i2 = 0;
        this.c = a.b(new Function0(this) { // from class: up
            public final /* synthetic */ vp b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                vp vpVar = this.b;
                switch (i3) {
                    case 0:
                        Context context = vpVar.b;
                        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    case 1:
                        String str2 = ((PackageInfo) vpVar.c.getValue()).versionName;
                        return str2 == null ? "" : str2;
                    default:
                        return Long.valueOf(vp.a(vpVar));
                }
            }
        });
        final int i3 = 1;
        this.d = a.b(new Function0(this) { // from class: up
            public final /* synthetic */ vp b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                vp vpVar = this.b;
                switch (i4) {
                    case 0:
                        Context context = vpVar.b;
                        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    case 1:
                        String str2 = ((PackageInfo) vpVar.c.getValue()).versionName;
                        return str2 == null ? "" : str2;
                    default:
                        return Long.valueOf(vp.a(vpVar));
                }
            }
        });
        final int i4 = 2;
        this.e = a.b(new Function0(this) { // from class: up
            public final /* synthetic */ vp b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                vp vpVar = this.b;
                switch (i5) {
                    case 0:
                        Context context = vpVar.b;
                        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    case 1:
                        String str2 = ((PackageInfo) vpVar.c.getValue()).versionName;
                        return str2 == null ? "" : str2;
                    default:
                        return Long.valueOf(vp.a(vpVar));
                }
            }
        });
        this.f = a.b(new c0(8, this, str));
    }

    public static long a(vp vpVar) {
        int i2 = Build.VERSION.SDK_INT;
        Lazy lazy = vpVar.c;
        return i2 >= 28 ? ((PackageInfo) lazy.getValue()).getLongVersionCode() : ((PackageInfo) lazy.getValue()).versionCode;
    }

    public final int b(ConnectivityManager connectivityManager, Network network) {
        Object objH;
        Object objH2;
        try {
            px8 px8Var = Result.Companion;
            Object systemService = this.b.getSystemService("phone");
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            objH = Result.m806constructorimpl(telephonyManager != null ? Integer.valueOf(telephonyManager.getDataNetworkType()) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Integer num = (Integer) objH;
        int i2 = f94.i(num != null ? num.intValue() : 0);
        if (i2 != 0) {
            return i2;
        }
        try {
            objH2 = Result.m806constructorimpl(connectivityManager.getNetworkInfo(network));
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
        NetworkInfo networkInfo = (NetworkInfo) (Result.m812isFailureimpl(objH2) ? null : objH2);
        if (networkInfo == null || networkInfo.getType() != 0) {
            return 0;
        }
        return f94.i(networkInfo.getSubtype());
    }

    public final fr c(pr prVar, int i2) {
        String str = (String) this.f.getValue();
        String str2 = prVar.f;
        if (str2 == null) {
            str2 = (String) this.d.getValue();
        }
        String str3 = prVar.a;
        String str4 = str2;
        String str5 = prVar.c;
        String str6 = prVar.b;
        String str7 = Build.BRAND;
        str7.getClass();
        String str8 = Build.MODEL;
        str8.getClass();
        String str9 = Build.VERSION.RELEASE;
        str9.getClass();
        String packageName = this.b.getPackageName();
        packageName.getClass();
        String language = prVar.l;
        if (language == null) {
            language = Locale.getDefault().getLanguage();
        }
        language.getClass();
        TimeZone timeZone = TimeZone.getDefault();
        int offset = timeZone.getOffset(System.currentTimeMillis()) / 60000;
        int iAbs = Math.abs(offset);
        Locale locale = Locale.ROOT;
        String strConcat = String.format(locale, "%s,utc_offset%s%02d", Arrays.copyOf(new Object[]{timeZone.getID(), offset >= 0 ? Marker.ANY_NON_NULL_MARKER : "-", Integer.valueOf(iAbs / 60)}, 3));
        int i3 = iAbs % 60;
        if (i3 != 0) {
            strConcat = strConcat.concat(String.format(locale, ":%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1)));
        }
        String str10 = prVar.d;
        Long l = prVar.g;
        Long lValueOf = Long.valueOf(l != null ? l.longValue() : ((Number) this.e.getValue()).longValue());
        String str11 = prVar.f3905i;
        String str12 = prVar.j;
        String str13 = strConcat;
        long j = prVar.k;
        String str14 = prVar.e;
        if (str14 == null) {
            str14 = "";
        }
        return new fr(str, str4, str3, str5, str6, str7, str8, i2, str9, packageName, language, str13, str10, lValueOf, str11, str12, j, str14);
    }
}
