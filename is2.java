package defpackage;

import android.animation.Animator;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class is2 implements Animator.AnimatorListener {
    public final /* synthetic */ DiscoverSecondChannelFragment a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public is2(DiscoverSecondChannelFragment discoverSecondChannelFragment, TextView textView, boolean z, boolean z2) {
        this.a = discoverSecondChannelFragment;
        this.b = textView;
        this.c = z;
        this.d = z2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        int iG = this.a.n ? ji1.g(R.color.color_ffffff_alpha_90) : ji1.g(R.color.color_ffffff_alpha_50);
        if (this.c) {
            iG = ji1.g(R.color.color_ffffff_alpha_90);
        } else if (this.d) {
            iG = ji1.g(R.color.color_ffffff_alpha_50);
        }
        this.b.setTextColor(iG);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
