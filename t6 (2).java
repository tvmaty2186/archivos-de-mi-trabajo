package io.adjoe.core.net;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t6 {
    public final Context a;
    public final Lazy b;

    public t6(Context context) {
        context.getClass();
        this.a = context;
        this.b = kotlin.a.b(new s6(this));
    }

    public static final Bundle a(t6 t6Var) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = t6Var.a.getPackageManager();
        int i2 = Build.VERSION.SDK_INT;
        Context context = t6Var.a;
        if (i2 >= 33) {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
            applicationInfo.getClass();
        } else {
            applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            applicationInfo.getClass();
        }
        return applicationInfo.metaData;
    }

    public final String a() {
        Bundle bundle = (Bundle) this.b.getValue();
        if (bundle != null) {
            return bundle.getString("wrapper", "java");
        }
        return null;
    }
}
