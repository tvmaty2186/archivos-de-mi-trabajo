package defpackage;

import android.animation.Animator;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eq2 implements Animator.AnimatorListener {
    public final /* synthetic */ DiscoverFirstChannelFragment a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;

    public eq2(DiscoverFirstChannelFragment discoverFirstChannelFragment, float f, int i2) {
        this.a = discoverFirstChannelFragment;
        this.b = f;
        this.c = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.E(this.b, this.c);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
