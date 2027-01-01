package defpackage;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.react.views.swiperefresh.ReactSwipeRefreshLayout;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m3a implements Animation.AnimationListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SwipeRefreshLayout b;

    public /* synthetic */ m3a(SwipeRefreshLayout swipeRefreshLayout, int i2) {
        this.a = i2;
        this.b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        q3a q3aVar;
        int i2 = this.a;
        SwipeRefreshLayout swipeRefreshLayout = this.b;
        switch (i2) {
            case 0:
                if (!swipeRefreshLayout.c) {
                    swipeRefreshLayout.l();
                } else {
                    swipeRefreshLayout.z.setAlpha(255);
                    swipeRefreshLayout.z.start();
                    if (swipeRefreshLayout.E && (q3aVar = swipeRefreshLayout.b) != null) {
                        hf6 hf6Var = (hf6) q3aVar;
                        SwipeRefreshLayoutManager.addEventEmitters$lambda$0((qba) hf6Var.b, (ReactSwipeRefreshLayout) hf6Var.c);
                    }
                    swipeRefreshLayout.n = swipeRefreshLayout.t.getTop();
                }
                break;
            default:
                n3a n3aVar = new n3a(swipeRefreshLayout, 1);
                swipeRefreshLayout.B = n3aVar;
                n3aVar.setDuration(150L);
                b71 b71Var = swipeRefreshLayout.t;
                b71Var.a = null;
                b71Var.clearAnimation();
                swipeRefreshLayout.t.startAnimation(swipeRefreshLayout.B);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.a;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
