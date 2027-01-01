package defpackage;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nqb extends op {
    public final Pattern d;

    public nqb() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.d = Pattern.compile("\\A\\d+");
    }

    @Override // defpackage.op
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // defpackage.op
    public final boolean b() {
        int i2;
        PackageInfo packageInfoC;
        boolean zB = super.b();
        if (!zB || (i2 = Build.VERSION.SDK_INT) >= 29) {
            return zB;
        }
        boolean z = mqb.a;
        if (i2 >= 26) {
            packageInfoC = x20.s();
        } else {
            try {
                packageInfoC = mqb.c();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                packageInfoC = null;
            }
        }
        if (packageInfoC == null) {
            return false;
        }
        Matcher matcher = this.d.matcher(packageInfoC.versionName);
        return matcher.find() && Integer.parseInt(packageInfoC.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
