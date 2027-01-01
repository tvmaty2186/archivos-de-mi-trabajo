package defpackage;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.LandControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class on5 implements Animation.AnimationListener {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ LandControlView b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ EpisodeEntity d;

    public on5(LandControlView landControlView, boolean z, EpisodeEntity episodeEntity) {
        this.b = landControlView;
        this.c = z;
        this.d = episodeEntity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        int i2 = this.a;
        EpisodeEntity episodeEntity = this.d;
        LandControlView landControlView = this.b;
        boolean z = this.c;
        animation.getClass();
        switch (i2) {
            case 0:
                if (!z) {
                    int i3 = LandControlView.l;
                    landControlView.f(episodeEntity);
                } else {
                    landControlView.c();
                }
                break;
            default:
                if (landControlView.f2243h == null) {
                    landControlView.f2243h = AnimationUtils.loadAnimation(landControlView.getContext(), R.anim.baner_text_anim_click_out);
                }
                Animation animation2 = landControlView.f2243h;
                if (animation2 != null) {
                    animation2.setDuration(120L);
                }
                Animation animation3 = landControlView.f2243h;
                if (animation3 != null) {
                    animation3.setAnimationListener(new on5(z, landControlView, episodeEntity));
                }
                gx7 gx7Var = landControlView.f2244i;
                if (!z) {
                    gx7Var.s.startAnimation(landControlView.f2243h);
                } else {
                    gx7Var.r.startAnimation(landControlView.f2243h);
                }
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i2 = this.a;
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i2 = this.a;
        animation.getClass();
    }

    public on5(boolean z, LandControlView landControlView, EpisodeEntity episodeEntity) {
        this.c = z;
        this.b = landControlView;
        this.d = episodeEntity;
    }
}
