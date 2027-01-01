package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y87 {
    public static String d;
    public static x87 g;
    public final Context a;
    public final NotificationManager b;
    public static final Object c = new Object();
    public static HashSet e = new HashSet();
    public static final Object f = new Object();

    public y87(Context context) {
        this.a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public static y87 d(Context context) {
        return new y87(context);
    }

    public final boolean a() {
        return r87.a(this.b);
    }

    public final boolean b() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29) {
            return true;
        }
        if (i2 < 34) {
            return this.a.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0;
        }
        return t87.a(this.b);
    }

    public final void c(String str, int i2) {
        this.b.cancel(str, i2);
    }

    public final List e() {
        return q87.a(this.b);
    }

    public final void f(String str, int i2, Notification notification) {
        Bundle extras = NotificationCompat.getExtras(notification);
        if (extras == null || !extras.getBoolean("android.support.useSideChannel")) {
            this.b.notify(str, i2, notification);
            return;
        }
        u87 u87Var = new u87(this.a.getPackageName(), i2, str, notification);
        synchronized (f) {
            try {
                if (g == null) {
                    g = new x87(this.a.getApplicationContext());
                }
                g.b.obtainMessage(0, u87Var).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b.cancel(str, i2);
    }
}
