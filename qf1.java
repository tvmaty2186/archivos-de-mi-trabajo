package defpackage;

import android.animation.Animator;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideView;
import com.newleaf.app.android.victor.interackPlayer.fragment.InteractPlayerOptionsFragment;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.view.ShimmerOverlayTextView;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV3;
import com.newleaf.app.android.victor.view.refresh.VictorRefreshLayoutV4;
import com.opensource.svgaplayer.SVGAImageView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qf1 implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final Object b;

    public qf1(SVGAImageView sVGAImageView) {
        this.a = 8;
        this.b = new WeakReference(sVGAImageView);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                bxb.N((LottieAnimationView) obj, true);
                break;
            case 4:
                animator.getClass();
                break;
            case 8:
                if (((SVGAImageView) ((WeakReference) obj).get()) != null) {
                    int i3 = SVGAImageView.m;
                }
                break;
            case 10:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.a;
        int i3 = 0;
        int i4 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ComicControlPanelFragment comicControlPanelFragment = (ComicControlPanelFragment) obj;
                ConstraintLayout constraintLayout = ((ez3) comicControlPanelFragment.k()).r;
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
                View view = ((ez3) comicControlPanelFragment.k()).C.d;
                view.getClass();
                view.setVisibility(8);
                break;
            case 1:
                animator.getClass();
                InteractPlayerOptionsFragment interactPlayerOptionsFragment = (InteractPlayerOptionsFragment) obj;
                if (!ji1.x()) {
                    LinearLayout linearLayout = ((g04) interactPlayerOptionsFragment.k()).q;
                    linearLayout.getClass();
                    Lazy lazy = u8b.a;
                    r34.h(linearLayout, new float[]{0.0f, -linearLayout.getWidth()}, new h25(i4, linearLayout));
                } else {
                    LinearLayout linearLayout2 = ((g04) interactPlayerOptionsFragment.k()).q;
                    linearLayout2.getClass();
                    r34.h(linearLayout2, new float[]{0.0f, linearLayout2.getWidth()}, new h25(i3, linearLayout2));
                }
                break;
            case 2:
                animator.getClass();
                bxb.N((LottieAnimationView) obj, false);
                break;
            case 3:
                NovelControlPanelFragment novelControlPanelFragment = (NovelControlPanelFragment) obj;
                ConstraintLayout constraintLayout2 = ((e14) novelControlPanelFragment.k()).r;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                View view2 = ((e14) novelControlPanelFragment.k()).F.d;
                view2.getClass();
                view2.setVisibility(8);
                break;
            case 4:
                animator.getClass();
                LottieAnimationView lottieAnimationView = ((kg5) obj).D;
                lottieAnimationView.getClass();
                lottieAnimationView.setVisibility(8);
                lottieAnimationView.e.b.removeListener(this);
                break;
            case 5:
                break;
            case 6:
                int i5 = RecommendView.l;
                ((RecommendView) obj).c(true);
                break;
            case 7:
                RewardGuideView rewardGuideView = (RewardGuideView) obj;
                rewardGuideView.l.setEmpty();
                rewardGuideView.postInvalidateOnAnimation();
                break;
            case 8:
                SVGAImageView sVGAImageView = (SVGAImageView) ((WeakReference) obj).get();
                if (sVGAImageView != null) {
                    SVGAImageView.b(sVGAImageView);
                }
                break;
            case 9:
                ShimmerOverlayTextView shimmerOverlayTextView = (ShimmerOverlayTextView) obj;
                shimmerOverlayTextView.postDelayed(new gi5(shimmerOverlayTextView, 23), shimmerOverlayTextView.r);
                break;
            case 10:
                animator.getClass();
                ConstraintLayout constraintLayout3 = ((Test3WatchTaskFloatChildView) obj).getMBinding().w;
                constraintLayout3.getClass();
                constraintLayout3.setVisibility(8);
                break;
            case 11:
                VictorRefreshLayoutV3 victorRefreshLayoutV3 = (VictorRefreshLayoutV3) obj;
                if (victorRefreshLayoutV3.c != 1) {
                    victorRefreshLayoutV3.b();
                }
                break;
            default:
                VictorRefreshLayoutV4 victorRefreshLayoutV4 = (VictorRefreshLayoutV4) obj;
                if (victorRefreshLayoutV4.c != 1) {
                    victorRefreshLayoutV4.b();
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 4:
                animator.getClass();
                break;
            case 8:
                SVGAImageView sVGAImageView = (SVGAImageView) ((WeakReference) this.b).get();
                if (sVGAImageView != null) {
                    sVGAImageView.getCallback();
                }
                break;
            case 10:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                animator.getClass();
                break;
            case 2:
                animator.getClass();
                break;
            case 4:
                animator.getClass();
                break;
            case 5:
                ((gdb) obj).r.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
                break;
            case 8:
                if (((SVGAImageView) ((WeakReference) obj).get()) != null) {
                    int i3 = SVGAImageView.m;
                }
                break;
            case 10:
                animator.getClass();
                ConstraintLayout constraintLayout = ((Test3WatchTaskFloatChildView) obj).getMBinding().w;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                break;
        }
    }

    public /* synthetic */ qf1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }

    private final void s(Animator animator) {
    }

    private final void t(Animator animator) {
    }

    private final void u(Animator animator) {
    }

    private final void v(Animator animator) {
    }

    private final void w(Animator animator) {
    }

    private final void x(Animator animator) {
    }
}
