package defpackage;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.manager.k;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class i2b {
    public static Vibrator a;
    public static final long[] b = {50, 50};
    public static final long[] c = {250, 500, 250, 500, 250, 500};
    public static final int[] d = {255, 255};
    public static final int[] e = {50, 50};
    public static final Lazy f = a.b(new tka(10));
    public static final Lazy g = a.b(new tka(11));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f2985h = a.b(new tka(12));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lazy f2986i = a.b(new tka(13));

    public static void a() {
        if (Build.VERSION.SDK_INT >= 26) {
            c();
            Vibrator vibrator = a;
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createWaveform(b, d, -1));
            }
        }
    }

    public static void b() {
        if (k.k.r().getTouch_impact_switch()) {
            c();
            if (Build.VERSION.SDK_INT < 26) {
                Vibrator vibrator = a;
                if (vibrator != null) {
                    vibrator.vibrate(100L);
                    return;
                }
                return;
            }
            Vibrator vibrator2 = a;
            if (vibrator2 != null) {
                vibrator2.vibrate(VibrationEffect.createWaveform(b, e, -1));
            }
        }
    }

    public static void c() {
        if (a == null) {
            a = (Vibrator) pq1.getSystemService(AppConfig.INSTANCE.getApplication(), Vibrator.class);
        }
    }

    public static void d() {
        if (Build.VERSION.SDK_INT < 26) {
            Vibrator vibrator = a;
            if (vibrator != null) {
                vibrator.vibrate(100L);
                return;
            }
            return;
        }
        c();
        Vibrator vibrator2 = a;
        if (vibrator2 != null) {
            vibrator2.vibrate(VibrationEffect.createWaveform(b, (int[]) g.getValue(), -1));
        }
    }

    public static void e() {
        if (Build.VERSION.SDK_INT < 26) {
            Vibrator vibrator = a;
            if (vibrator != null) {
                vibrator.vibrate(100L);
                return;
            }
            return;
        }
        c();
        Vibrator vibrator2 = a;
        if (vibrator2 != null) {
            vibrator2.vibrate(VibrationEffect.createWaveform(b, (int[]) f2985h.getValue(), -1));
        }
    }

    public static void f() {
        if (Build.VERSION.SDK_INT < 26) {
            Vibrator vibrator = a;
            if (vibrator != null) {
                vibrator.vibrate(100L);
                return;
            }
            return;
        }
        c();
        Vibrator vibrator2 = a;
        if (vibrator2 != null) {
            vibrator2.vibrate(VibrationEffect.createWaveform(c, (int[]) f2986i.getValue(), -1));
        }
    }

    public static void g() {
        if (Build.VERSION.SDK_INT < 26) {
            Vibrator vibrator = a;
            if (vibrator != null) {
                vibrator.vibrate(100L);
                return;
            }
            return;
        }
        c();
        Vibrator vibrator2 = a;
        if (vibrator2 != null) {
            vibrator2.vibrate(VibrationEffect.createWaveform(b, (int[]) f.getValue(), -1));
        }
    }
}
