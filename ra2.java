package defpackage;

import android.text.TextUtils;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ra2 {
    public final /* synthetic */ int a = 1;
    public String b;

    public ra2(String str) {
        this.b = str;
    }

    public static void a(i93 i93Var, qg9 qg9Var) {
        String str = qg9Var.a;
        if (str != null) {
            i93Var.L("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        i93Var.L("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        i93Var.L("X-CRASHLYTICS-API-CLIENT-VERSION", "19.4.0");
        i93Var.L(ApmOkHttpEventUploader.HEADER_ACCEPT, ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        i93Var.L("X-CRASHLYTICS-DEVICE-MODEL", qg9Var.b);
        String str2 = qg9Var.c;
        if (str2 != null) {
            i93Var.L("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = qg9Var.d;
        if (str3 != null) {
            i93Var.L("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = qg9Var.e.c().a;
        if (str4 != null) {
            i93Var.L("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(qg9 qg9Var) {
        HashMap map = new HashMap();
        map.put("build_version", qg9Var.f3963h);
        map.put("display_version", qg9Var.g);
        map.put("source", Integer.toString(qg9Var.f3964i));
        String str = qg9Var.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return ij6.i('>', this.b, new StringBuilder("<"));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ra2() {
    }

    public ra2(fi4 fi4Var, String str) {
        this.b = str;
    }
}
