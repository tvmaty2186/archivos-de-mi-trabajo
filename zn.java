package defpackage;

import android.util.SparseArray;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import razerdp.util.animation.a;
import razerdp.util.animation.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zn {
    public SparseArray a;

    public AnimationSet a() {
        AnimationSet animationSet = new AnimationSet(false);
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                ScaleAnimation scaleAnimationA = ((a) this.a.valueAt(i2)).a(false);
                if (scaleAnimationA.isFillEnabled()) {
                    animationSet.setFillEnabled(true);
                }
                if (scaleAnimationA.getFillBefore()) {
                    animationSet.setFillBefore(true);
                }
                if (scaleAnimationA.getFillAfter()) {
                    animationSet.setFillAfter(true);
                }
                animationSet.addAnimation(scaleAnimationA);
            }
        }
        return animationSet;
    }

    public void b(b bVar) {
        if (this.a == null) {
            this.a = new SparseArray();
        }
        this.a.delete(String.valueOf(bVar.getClass()).hashCode());
        this.a.append(String.valueOf(bVar.getClass()).hashCode(), bVar);
    }
}
