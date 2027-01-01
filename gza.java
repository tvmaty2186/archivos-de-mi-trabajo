package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$AnimatorsBatch$BatchPlayMode;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gza {
    public Long b;
    public Interpolator c;
    public final ArrayList a = new ArrayList();
    public ValueAnimatorSet$AnimatorsBatch$BatchPlayMode d = ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER;

    public final void a(ValueAnimator valueAnimator) {
        this.a.add(valueAnimator);
    }

    public final void b(ValueAnimator... valueAnimatorArr) {
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            if (valueAnimator != null) {
                this.a.add(valueAnimator);
            }
        }
    }

    public final void c(ValueAnimatorSet$AnimatorsBatch$BatchPlayMode valueAnimatorSet$AnimatorsBatch$BatchPlayMode) {
        valueAnimatorSet$AnimatorsBatch$BatchPlayMode.getClass();
        this.d = valueAnimatorSet$AnimatorsBatch$BatchPlayMode;
    }

    public final void d() {
        this.b = 120L;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ValueAnimator) obj).setDuration(120L);
        }
    }
}
