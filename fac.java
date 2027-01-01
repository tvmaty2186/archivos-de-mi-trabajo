package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.measurement.internal.zzjm;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fac extends ve {
    public Boolean c;
    public String d;
    public gac e;
    public Boolean f;

    public final double J(String str, zcc zccVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) zccVar.a(null)).doubleValue();
        }
        String strF = this.e.f(str, zccVar.a);
        if (TextUtils.isEmpty(strF)) {
            return ((Double) zccVar.a(null)).doubleValue();
        }
        try {
            return ((Double) zccVar.a(Double.valueOf(Double.parseDouble(strF)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) zccVar.a(null)).doubleValue();
        }
    }

    public final String K(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.checkNotNull(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            zzj().g.b("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            zzj().g.b("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            zzj().g.b("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            zzj().g.b("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public final Bundle L() {
        oec oecVar = (oec) this.b;
        try {
            if (oecVar.a.getPackageManager() == null) {
                zzj().g.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(oecVar.a).getApplicationInfo(oecVar.a.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            zzj().g.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            zzj().g.b("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public final int M(String str, zcc zccVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) zccVar.a(null)).intValue();
        }
        String strF = this.e.f(str, zccVar.a);
        if (TextUtils.isEmpty(strF)) {
            return ((Integer) zccVar.a(null)).intValue();
        }
        try {
            return ((Integer) zccVar.a(Integer.valueOf(Integer.parseInt(strF)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) zccVar.a(null)).intValue();
        }
    }

    public final long N(String str, zcc zccVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) zccVar.a(null)).longValue();
        }
        String strF = this.e.f(str, zccVar.a);
        if (TextUtils.isEmpty(strF)) {
            return ((Long) zccVar.a(null)).longValue();
        }
        try {
            return ((Long) zccVar.a(Long.valueOf(Long.parseLong(strF)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) zccVar.a(null)).longValue();
        }
    }

    public final zzjm O(String str, boolean z) {
        Object obj;
        Preconditions.checkNotEmpty(str);
        Bundle bundleL = L();
        if (bundleL == null) {
            zzj().g.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleL.get(str);
        }
        if (obj == null) {
            return zzjm.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzjm.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzjm.DENIED;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return zzjm.POLICY;
        }
        zzj().j.b("Invalid manifest metadata for", str);
        return zzjm.UNINITIALIZED;
    }

    public final String P(String str, zcc zccVar) {
        return TextUtils.isEmpty(str) ? (String) zccVar.a(null) : (String) zccVar.a(this.e.f(str, zccVar.a));
    }

    public final Boolean Q(String str) {
        Preconditions.checkNotEmpty(str);
        Bundle bundleL = L();
        if (bundleL == null) {
            zzj().g.a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleL.containsKey(str)) {
            return Boolean.valueOf(bundleL.getBoolean(str));
        }
        return null;
    }

    public final boolean R(String str, zcc zccVar) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) zccVar.a(null)).booleanValue();
        }
        String strF = this.e.f(str, zccVar.a);
        return TextUtils.isEmpty(strF) ? ((Boolean) zccVar.a(null)).booleanValue() : ((Boolean) zccVar.a(Boolean.valueOf("1".equals(strF)))).booleanValue();
    }

    public final boolean S(String str) {
        return "1".equals(this.e.f(str, "measurement.event_sampling_enabled"));
    }

    public final boolean T() {
        Boolean boolQ = Q("google_analytics_automatic_screen_reporting_enabled");
        return boolQ == null || boolQ.booleanValue();
    }

    public final boolean U() {
        if (this.c == null) {
            Boolean boolQ = Q("app_measurement_lite");
            this.c = boolQ;
            if (boolQ == null) {
                this.c = Boolean.FALSE;
            }
        }
        return this.c.booleanValue() || !((oec) this.b).e;
    }
}
