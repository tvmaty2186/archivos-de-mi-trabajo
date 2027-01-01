package defpackage;

import android.view.View;
import android.view.animation.Animation;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.remove.UgcRemoveSeriesFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hr1 implements Animation.AnimationListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hr1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                animation.getClass();
                ContinueWatchCardView continueWatchCardView = (ContinueWatchCardView) obj;
                continueWatchCardView.post(new fr1(continueWatchCardView, 1));
                break;
            case 1:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) obj;
                playerContainerView2.getMBinding().y.setVisibility(8);
                LandingPageRecBook landingPageRecBook = playerContainerView2.getMViewModel().S1;
                if (landingPageRecBook != null) {
                    landingPageRecBook.setTitle("");
                }
                break;
            case 2:
                ((Function1) obj).invoke(animation);
                break;
            case 3:
                View view = ((UgcPlaylistEditFragment) obj).getView();
                if (view != null) {
                    view.setLayerType(0, null);
                }
                break;
            default:
                View view2 = ((UgcRemoveSeriesFragment) obj).getView();
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        switch (this.a) {
            case 0:
                animation.getClass();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                animation.getClass();
                break;
            case 1:
            case 2:
                break;
            case 3:
                View view = ((UgcPlaylistEditFragment) obj).getView();
                if (view != null) {
                    view.setLayerType(2, null);
                }
                break;
            default:
                View view2 = ((UgcRemoveSeriesFragment) obj).getView();
                if (view2 != null) {
                    view2.setLayerType(2, null);
                }
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    private final void e(Animation animation) {
    }

    private final void f(Animation animation) {
    }
}
