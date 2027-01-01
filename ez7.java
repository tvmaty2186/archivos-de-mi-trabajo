package defpackage;

import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import io.bidmachine.media3.ui.PlayerControlView;
import io.bidmachine.media3.ui.PlayerView;
import io.bidmachine.media3.ui.SubtitleView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ez7 implements ou7, View.OnClickListener, ex7, uw7 {
    public final gda a = new gda();
    public Object b;
    public final /* synthetic */ PlayerView c;

    public ez7(PlayerView playerView) {
        this.c = playerView;
    }

    @Override // defpackage.ou7
    public final void a(int i2, int i3) {
        PlayerView playerView = this.c;
        View view = playerView.d;
        if (jya.a == 34 && (view instanceof SurfaceView) && playerView.F) {
            iz7 iz7Var = playerView.f;
            iz7Var.getClass();
            playerView.o.post(new bw4(iz7Var, 19, (SurfaceView) view, new zo6(playerView, 29)));
        }
    }

    @Override // defpackage.ou7
    public final void f(boolean z, int i2) {
        int i3 = PlayerView.G;
        PlayerView playerView = this.c;
        playerView.k();
        if (!playerView.d() || !playerView.D) {
            playerView.e(false);
            return;
        }
        PlayerControlView playerControlView = playerView.l;
        if (playerControlView != null) {
            playerControlView.f();
        }
    }

    @Override // defpackage.ou7
    public final void i(int i2) {
        int i3 = PlayerView.G;
        PlayerView playerView = this.c;
        playerView.k();
        playerView.m();
        if (!playerView.d() || !playerView.D) {
            playerView.e(false);
            return;
        }
        PlayerControlView playerControlView = playerView.l;
        if (playerControlView != null) {
            playerControlView.f();
        }
    }

    @Override // defpackage.ou7
    public final void n(zha zhaVar) {
        int iB;
        PlayerView playerView = this.c;
        uu7 uu7Var = playerView.s;
        uu7Var.getClass();
        rf3 rf3Var = (rf3) uu7Var;
        lda ldaVarK = rf3Var.s(17) ? rf3Var.k() : lda.a;
        if (ldaVarK.p()) {
            this.b = null;
        } else {
            boolean zS = rf3Var.s(30);
            gda gdaVar = this.a;
            if (!zS || rf3Var.l().a.isEmpty()) {
                Object obj = this.b;
                if (obj != null) {
                    int iB2 = ldaVarK.b(obj);
                    if (iB2 != -1) {
                        if (rf3Var.h() == ldaVarK.f(iB2, gdaVar, false).c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                rf3Var.S();
                if (rf3Var.h0.a.p()) {
                    iB = 0;
                } else {
                    xt7 xt7Var = rf3Var.h0;
                    iB = xt7Var.a.b(xt7Var.b.a);
                }
                this.b = ldaVarK.f(iB, gdaVar, true).b;
            }
        }
        playerView.n(false);
    }

    @Override // defpackage.ou7
    public final void o(q5b q5bVar) {
        PlayerView playerView;
        uu7 uu7Var;
        if (q5bVar.equals(q5b.d) || (uu7Var = (playerView = this.c).s) == null || ((rf3) uu7Var).p() == 1) {
            return;
        }
        playerView.j();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = PlayerView.G;
        this.c.i();
    }

    @Override // defpackage.ou7
    public final void onRenderedFirstFrame() {
        PlayerView playerView = this.c;
        View view = playerView.c;
        if (view != null) {
            view.setVisibility(4);
            if (!playerView.b()) {
                playerView.c();
                return;
            }
            ImageView imageView = playerView.g;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    @Override // defpackage.ou7
    public final void s(ru7 ru7Var, ru7 ru7Var2, int i2) {
        PlayerControlView playerControlView;
        int i3 = PlayerView.G;
        PlayerView playerView = this.c;
        if (playerView.d() && playerView.D && (playerControlView = playerView.l) != null) {
            playerControlView.f();
        }
    }

    @Override // defpackage.ou7
    public final void v(dx1 dx1Var) {
        SubtitleView subtitleView = this.c.f3219i;
        if (subtitleView != null) {
            subtitleView.setCues(dx1Var.a);
        }
    }
}
