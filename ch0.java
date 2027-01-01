package defpackage;

import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ch0 implements q31 {
    public final so7 a;
    public ch0 b;
    public final ug3 c;
    public final qx3 d;

    public ch0(so7 so7Var) {
        this.a = so7Var;
        this.c = new ug3(so7Var, this);
        this.d = new qx3(so7Var, this);
    }

    public final void b() {
        so7 so7Var = this.a;
        LinkedHashSet linkedHashSet = so7Var.e;
        LinkedHashSet linkedHashSet2 = so7Var.f4137h;
        ch0 ch0Var = this.b;
        if (ch0Var != null) {
            ch0Var.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(so7Var.f4138i);
        arrayList.addAll(so7Var.j);
        arrayList.addAll(so7Var.g);
        if (linkedHashSet.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (tv.J(so7Var.a(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                linkedHashSet2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        if (linkedHashSet.contains("android.permission.SYSTEM_ALERT_WINDOW") && so7Var.d() >= 23) {
            if (Settings.canDrawOverlays(so7Var.a())) {
                linkedHashSet2.add("android.permission.SYSTEM_ALERT_WINDOW");
            } else {
                arrayList.add("android.permission.SYSTEM_ALERT_WINDOW");
            }
        }
        if (linkedHashSet.contains("android.permission.WRITE_SETTINGS") && so7Var.d() >= 23) {
            if (Settings.System.canWrite(so7Var.a())) {
                linkedHashSet2.add("android.permission.WRITE_SETTINGS");
            } else {
                arrayList.add("android.permission.WRITE_SETTINGS");
            }
        }
        if (linkedHashSet.contains("android.permission.MANAGE_EXTERNAL_STORAGE")) {
            if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager()) {
                arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            } else {
                linkedHashSet2.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            }
        }
        if (linkedHashSet.contains("android.permission.REQUEST_INSTALL_PACKAGES")) {
            if (Build.VERSION.SDK_INT < 26 || so7Var.d() < 26 || !so7Var.a().getPackageManager().canRequestPackageInstalls()) {
                arrayList.add("android.permission.REQUEST_INSTALL_PACKAGES");
            } else {
                linkedHashSet2.add("android.permission.REQUEST_INSTALL_PACKAGES");
            }
        }
        if (linkedHashSet.contains("android.permission.POST_NOTIFICATIONS")) {
            if (tv.f(so7Var.a())) {
                linkedHashSet2.add("android.permission.POST_NOTIFICATIONS");
            } else {
                arrayList.add("android.permission.POST_NOTIFICATIONS");
            }
        }
        if (linkedHashSet.contains("android.permission.BODY_SENSORS_BACKGROUND")) {
            if (tv.J(so7Var.a(), "android.permission.BODY_SENSORS_BACKGROUND")) {
                linkedHashSet2.add("android.permission.BODY_SENSORS_BACKGROUND");
            } else {
                arrayList.add("android.permission.BODY_SENSORS_BACKGROUND");
            }
        }
        xu8 xu8Var = so7Var.n;
        if (xu8Var != null) {
            xu8Var.b(arrayList.isEmpty(), new ArrayList(linkedHashSet2), arrayList);
        }
        Fragment fragmentD = so7Var.b().D("InvisibleFragment");
        if (fragmentD != null) {
            a aVar = new a(so7Var.b());
            aVar.k(fragmentD);
            aVar.h();
        }
        if (Build.VERSION.SDK_INT != 26) {
            so7Var.a().setRequestedOrientation(so7Var.b);
        }
    }
}
