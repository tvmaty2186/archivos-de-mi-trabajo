package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.applovin.sdk.AppLovinEventTypes;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o21 implements bka {
    public final aa4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final ra1 e;
    public final ra1 f;
    public final int g;

    public o21(Context context, ra1 ra1Var, ra1 ra1Var2) {
        oj5 oj5Var = new oj5();
        h40 h40Var = h40.a;
        oj5Var.a(mi0.class, h40Var);
        oj5Var.a(w60.class, h40Var);
        o40 o40Var = o40.a;
        oj5Var.a(qy5.class, o40Var);
        oj5Var.a(i90.class, o40Var);
        i40 i40Var = i40.a;
        oj5Var.a(w91.class, i40Var);
        oj5Var.a(x60.class, i40Var);
        g40 g40Var = g40.a;
        oj5Var.a(tk.class, g40Var);
        oj5Var.a(t60.class, g40Var);
        n40 n40Var = n40.a;
        oj5Var.a(ny5.class, n40Var);
        oj5Var.a(h90.class, n40Var);
        j40 j40Var = j40.a;
        oj5Var.a(yj1.class, j40Var);
        oj5Var.a(y60.class, j40Var);
        m40 m40Var = m40.a;
        oj5Var.a(zh3.class, m40Var);
        oj5Var.a(a90.class, m40Var);
        l40 l40Var = l40.a;
        oj5Var.a(yh3.class, l40Var);
        oj5Var.a(z80.class, l40Var);
        p40 p40Var = p40.a;
        oj5Var.a(iz6.class, p40Var);
        oj5Var.a(k90.class, p40Var);
        k40 k40Var = k40.a;
        oj5Var.a(sg3.class, k40Var);
        oj5Var.a(y80.class, k40Var);
        oj5Var.d = true;
        this.a = new aa4(oj5Var, 19);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(lw0.c);
        this.e = ra1Var2;
        this.f = ra1Var;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            l2c.l(jl5.h("Invalid url: ", str), e);
            return null;
        }
    }

    public final w80 a(w80 w80Var) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        v80 v80VarC = w80Var.c();
        int i2 = Build.VERSION.SDK_INT;
        HashMap map = v80VarC.f;
        if (map == null) {
            j2b.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("sdk-version", String.valueOf(i2));
        v80VarC.a("model", Build.MODEL);
        v80VarC.a("hardware", Build.HARDWARE);
        v80VarC.a("device", Build.DEVICE);
        v80VarC.a(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT);
        v80VarC.a("os-uild", Build.ID);
        v80VarC.a("manufacturer", Build.MANUFACTURER);
        v80VarC.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = v80VarC.f;
        if (map2 == null) {
            j2b.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? NetworkConnectionInfo$NetworkType.NONE.getValue() : activeNetworkInfo.getType();
        HashMap map3 = v80VarC.f;
        if (map3 == null) {
            j2b.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("net-type", String.valueOf(value));
        int i3 = -1;
        if (activeNetworkInfo == null) {
            subtype = NetworkConnectionInfo$MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = NetworkConnectionInfo$MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo$MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = v80VarC.f;
        if (map4 == null) {
            j2b.h("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        v80VarC.a(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
        v80VarC.a("locale", Locale.getDefault().getLanguage());
        Context context = this.c;
        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        v80VarC.a("mcc_mnc", simOperator);
        try {
            i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            r32.i(e, "CctTransportBackend", "Unable to find version code for package");
        }
        v80VarC.a("application_build", Integer.toString(i3));
        return v80VarC.b();
    }
}
