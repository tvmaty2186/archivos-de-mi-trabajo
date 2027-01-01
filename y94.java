package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y94 {
    public static final Map a = Collections.synchronizedMap(new WeakHashMap());
    public static final Map b = Collections.synchronizedMap(new WeakHashMap());
    public static final Lazy c = a.b(new qy3(5));

    public static AnimatorSet a(FrameLayout frameLayout) {
        Map map = b;
        AnimatorSet animatorSet = (AnimatorSet) map.get(frameLayout);
        if (animatorSet == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            map.put(frameLayout, animatorSet2);
            c(animatorSet2);
            return animatorSet2;
        }
        animatorSet.removeAllListeners();
        if (animatorSet.isStarted()) {
            animatorSet.cancel();
        }
        c(animatorSet);
        return animatorSet;
    }

    public static boolean b() {
        return ((Boolean) c.getValue()).booleanValue();
    }

    public static void c(Animator animator) {
        if (animator == null) {
            return;
        }
        Map map = a;
        map.getClass();
        map.put(animator, 1);
    }

    public static void d(FrameLayout frameLayout) {
        AnimatorSet animatorSet = (AnimatorSet) b.remove(frameLayout);
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            if (animatorSet.isStarted()) {
                animatorSet.cancel();
            }
            a.remove(animatorSet);
        }
    }
}
