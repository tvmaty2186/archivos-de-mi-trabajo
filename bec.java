package defpackage;

import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bec {
    public final oec a;

    public bec(b bVar) {
        this.a = bVar.l;
    }

    public final boolean a() {
        oec oecVar = this.a;
        try {
            PackageManagerWrapper packageManagerWrapperPackageManager = Wrappers.packageManager(oecVar.a);
            if (packageManagerWrapperPackageManager != null) {
                return packageManagerWrapperPackageManager.getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
            }
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.o.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e) {
            odc odcVar2 = oecVar.f3800i;
            oec.e(odcVar2);
            odcVar2.o.b("Failed to retrieve Play Store version for Install Referrer", e);
            return false;
        }
    }
}
