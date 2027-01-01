package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.crazymaple.reelshort.novel.widget.SegmentSliderView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h96 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public h96(boolean z, SegmentSliderView segmentSliderView, int i2) {
        this.b = z;
        this.d = segmentSliderView;
        this.c = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        Object obj = this.d;
        boolean z = this.b;
        int i3 = this.c;
        switch (i2) {
            case 0:
                i96 i96Var = (i96) obj;
                i96Var.b.setTranslationX(0.0f);
                i96Var.c(i3, 0.0f, z);
                break;
            default:
                animator.getClass();
                SegmentSliderView segmentSliderView = (SegmentSliderView) obj;
                if (!z) {
                    segmentSliderView.n = i3;
                } else {
                    int i4 = SegmentSliderView.q;
                    segmentSliderView.b(i3);
                }
                break;
        }
    }

    public h96(i96 i96Var, boolean z, int i2) {
        this.d = i96Var;
        this.b = z;
        this.c = i2;
    }
}
