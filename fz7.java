package defpackage;

import android.view.TextureView;
import android.view.View;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.ui.SubtitleView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fz7 implements pu7, View.OnLayoutChangeListener, View.OnClickListener, fx7 {
    public final hda a = new hda();
    public Object b;
    public final /* synthetic */ PlayerView c;

    public fz7(PlayerView playerView) {
        this.c = playerView;
    }

    @Override // defpackage.pu7
    public final void f(boolean z, int i2) {
        int i3 = PlayerView.z;
        PlayerView playerView = this.c;
        playerView.i();
        if (!playerView.b() || !playerView.w) {
            playerView.c(false);
            return;
        }
        PlayerControlView playerControlView = playerView.j;
        if (playerControlView != null) {
            playerControlView.c();
        }
    }

    @Override // defpackage.pu7
    public final void i(int i2) {
        int i3 = PlayerView.z;
        PlayerView playerView = this.c;
        playerView.i();
        playerView.k();
        if (!playerView.b() || !playerView.w) {
            playerView.c(false);
            return;
        }
        PlayerControlView playerControlView = playerView.j;
        if (playerControlView != null) {
            playerControlView.c();
        }
    }

    @Override // defpackage.pu7
    public final void n(p5b p5bVar) {
        int i2 = PlayerView.z;
        this.c.h();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = PlayerView.z;
        this.c.g();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        PlayerView.a((TextureView) view, this.c.y);
    }

    @Override // defpackage.pu7
    public final void onRenderedFirstFrame() {
        View view = this.c.c;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // defpackage.pu7
    public final void q(yha yhaVar) {
        PlayerView playerView = this.c;
        tu7 tu7Var = playerView.m;
        tu7Var.getClass();
        sf3 sf3Var = (sf3) tu7Var;
        kda kdaVarM = sf3Var.m();
        if (kdaVarM.p()) {
            this.b = null;
        } else {
            boolean zIsEmpty = sf3Var.n().a.isEmpty();
            hda hdaVar = this.a;
            if (zIsEmpty) {
                Object obj = this.b;
                if (obj != null) {
                    int iB = kdaVarM.b(obj);
                    if (iB != -1) {
                        if (sf3Var.i() == kdaVarM.f(iB, hdaVar, false).c) {
                            return;
                        }
                    }
                    this.b = null;
                }
            } else {
                this.b = kdaVarM.f(sf3Var.j(), hdaVar, true).b;
            }
        }
        playerView.l(false);
    }

    @Override // defpackage.pu7
    public final void x(qu7 qu7Var, qu7 qu7Var2, int i2) {
        PlayerControlView playerControlView;
        int i3 = PlayerView.z;
        PlayerView playerView = this.c;
        if (playerView.b() && playerView.w && (playerControlView = playerView.j) != null) {
            playerControlView.c();
        }
    }

    @Override // defpackage.pu7
    public final void z(cx1 cx1Var) {
        SubtitleView subtitleView = this.c.g;
        if (subtitleView != null) {
            subtitleView.setCues(cx1Var.a);
        }
    }
}
