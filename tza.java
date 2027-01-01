package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class tza {
    public static final WeakHashMap a = new WeakHashMap();
    public static final sza b = new sza();
    public static final IntentFilter c;
    public static boolean d;
    public static boolean e;

    static {
        IntentFilter intentFilter = new IntentFilter();
        c = intentFilter;
        d = false;
        e = false;
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
    }

    public static synchronized void a(Context context) {
        if (!d) {
            synchronized (tza.class) {
                try {
                    if (!d) {
                        e = ((PowerManager) context.getSystemService("power")).isScreenOn();
                        context.getApplicationContext().registerReceiver(b, c);
                        d = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
