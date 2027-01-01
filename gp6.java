package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gp6 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public gp6(Context context, List list) {
        Context applicationContext = context.getApplicationContext();
        boolean z = false;
        this.a = a("sms", list) && applicationContext.getPackageManager().hasSystemFeature("android.hardware.telephony");
        if (a("tel", list) && applicationContext.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            z = true;
        }
        this.b = z;
        this.c = a("inlineVideo", list);
        this.d = a("calendar", list);
        this.e = a("storePicture", list);
    }

    public static boolean a(String str, List list) {
        return list != null && list.contains(str);
    }
}
