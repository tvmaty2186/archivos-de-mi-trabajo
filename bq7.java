package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.MainActivity;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bq7 implements x52 {
    public static boolean b;

    public static boolean a(boolean z) {
        if (z) {
            b = true;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        if (Build.VERSION.SDK_INT >= 31) {
            CopyOnWriteArrayList<Activity> copyOnWriteArrayList = os6.a.b;
            copyOnWriteArrayList.getClass();
            for (Activity activity : copyOnWriteArrayList) {
                if (activity.isInPictureInPictureMode()) {
                    activity.runOnUiThread(new oi5(28, ref$BooleanRef, activity));
                }
            }
        }
        return ref$BooleanRef.element;
    }

    public static AudioAttributes c(d20 d20Var, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) d20Var.a().b;
    }

    public static boolean d() {
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 26) {
                Object systemService = e().getSystemService("appops");
                systemService.getClass();
                AppOpsManager appOpsManager = (AppOpsManager) systemService;
                if (i2 >= 29) {
                    if (appOpsManager.unsafeCheckOpNoThrow("android:picture_in_picture", e().getApplicationInfo().uid, e().getPackageName()) == 0) {
                        return true;
                    }
                } else if (appOpsManager.checkOpNoThrow("android:picture_in_picture", e().getApplicationInfo().uid, e().getPackageName()) == 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static Context e() {
        MainActivity mainActivity = l8c.f3547i;
        if (mainActivity != null) {
            return mainActivity;
        }
        Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
        applicationContext.getClass();
        return applicationContext;
    }

    public AudioTrack b(m3 m3Var, d20 d20Var, int i2) {
        boolean z = m3Var.d;
        int i3 = m3Var.a;
        int i4 = m3Var.c;
        int i5 = m3Var.b;
        int i6 = jya.a;
        if (i6 < 23) {
            return new AudioTrack(c(d20Var, z), jya.r(i5, i4, i3), m3Var.f, 1, i2);
        }
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(c(d20Var, z)).setAudioFormat(jya.r(i5, i4, i3)).setTransferMode(1).setBufferSizeInBytes(m3Var.f).setSessionId(i2);
        if (i6 >= 29) {
            sessionId.setOffloadedPlayback(m3Var.e);
        }
        return sessionId.build();
    }
}
