package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import com.google.firebase.sessions.LogEnvironment;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ff9 {
    public static final ff9 a = new ff9();
    public static final aa4 b;

    static {
        oj5 oj5Var = new oj5();
        oj5Var.a(ef9.class, l60.a);
        oj5Var.a(if9.class, m60.a);
        oj5Var.a(e12.class, j60.a);
        oj5Var.a(kx.class, i60.a);
        oj5Var.a(kk.class, h60.a);
        oj5Var.a(n78.class, k60.a);
        oj5Var.d = true;
        b = new aa4(oj5Var, 19);
    }

    public static kx a(go3 go3Var) {
        Object obj;
        go3Var.getClass();
        go3Var.a();
        Context context = go3Var.a;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        go3Var.a();
        String str = go3Var.c.b;
        str.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        LogEnvironment logEnvironment = LogEnvironment.LOG_ENVIRONMENT_PROD;
        packageName.getClass();
        String str2 = packageInfo.versionName;
        if (str2 == null) {
            str2 = strValueOf;
        }
        Build.MANUFACTURER.getClass();
        go3Var.a();
        int iMyPid = Process.myPid();
        ArrayList arrayListF = ji1.f(context);
        int size = arrayListF.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListF.get(i2);
            i2++;
        } while (((n78) obj).b != iMyPid);
        n78 n78Var = (n78) obj;
        if (n78Var == null) {
            n78Var = new n78(iMyPid, 0, ji1.m(), false);
        }
        go3Var.a();
        return new kx(str, logEnvironment, new kk(packageName, str2, strValueOf, n78Var, ji1.f(context)));
    }
}
