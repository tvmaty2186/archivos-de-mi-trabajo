package defpackage;

import android.view.View;
import android.widget.TextView;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tw7 implements pu7, pca, View.OnClickListener {
    public final /* synthetic */ PlayerControlView a;

    public tw7(PlayerControlView playerControlView) {
        this.a = playerControlView;
    }

    @Override // defpackage.pca
    public final void c(long j) {
        PlayerControlView playerControlView = this.a;
        playerControlView.K = true;
        TextView textView = playerControlView.m;
        if (textView != null) {
            textView.setText(iya.r(playerControlView.o, playerControlView.p, j));
        }
    }

    @Override // defpackage.pca
    public final void d(long j) {
        PlayerControlView playerControlView = this.a;
        TextView textView = playerControlView.m;
        if (textView != null) {
            textView.setText(iya.r(playerControlView.o, playerControlView.p, j));
        }
    }

    @Override // defpackage.pca
    public final void e(long j, boolean z) {
        tu7 tu7Var;
        int i2;
        PlayerControlView playerControlView = this.a;
        playerControlView.K = false;
        if (z || (tu7Var = playerControlView.G) == null) {
            return;
        }
        sf3 sf3Var = (sf3) tu7Var;
        kda kdaVarM = sf3Var.m();
        if (playerControlView.J && !kdaVarM.p()) {
            int iO = kdaVarM.o();
            i2 = 0;
            while (true) {
                long jG = iya.G(kdaVarM.m(i2, playerControlView.r, 0L).m);
                if (j < jG) {
                    break;
                }
                if (i2 == iO - 1) {
                    j = jG;
                    break;
                } else {
                    j -= jG;
                    i2++;
                }
            }
        } else {
            i2 = sf3Var.i();
        }
        sf3Var.Y();
        sf3Var.F(i2, j, false);
        playerControlView.j();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView playerControlView = this.a;
        tu7 tu7Var = playerControlView.G;
        if (tu7Var == null) {
            return;
        }
        if (playerControlView.d == view) {
            ((sf3) tu7Var).G();
            return;
        }
        if (playerControlView.c == view) {
            ((sf3) tu7Var).H();
            return;
        }
        if (playerControlView.g == view) {
            sf3 sf3Var = (sf3) tu7Var;
            if (sf3Var.r() != 4) {
                sf3Var.Y();
                long jK = sf3Var.k() + sf3Var.v;
                long jP = sf3Var.p();
                if (jP != C.TIME_UNSET) {
                    jK = Math.min(jK, jP);
                }
                y02.q(sf3Var, Math.max(jK, 0L), false);
                return;
            }
            return;
        }
        if (playerControlView.f972h == view) {
            sf3 sf3Var2 = (sf3) tu7Var;
            sf3Var2.Y();
            long jK2 = sf3Var2.k() + (-sf3Var2.u);
            long jP2 = sf3Var2.p();
            if (jP2 != C.TIME_UNSET) {
                jK2 = Math.min(jK2, jP2);
            }
            y02.q(sf3Var2, Math.max(jK2, 0L), false);
            return;
        }
        if (playerControlView.e == view) {
            PlayerControlView.b(tu7Var);
            return;
        }
        if (playerControlView.f == view) {
            ((sf3) tu7Var).M(false);
            return;
        }
        if (playerControlView.f973i == view) {
            sf3 sf3Var3 = (sf3) tu7Var;
            sf3Var3.Y();
            sf3Var3.N(lb0.B(sf3Var3.F, playerControlView.N));
        } else if (playerControlView.j == view) {
            sf3 sf3Var4 = (sf3) tu7Var;
            sf3Var4.Y();
            sf3Var4.O(!sf3Var4.G);
        }
    }

    @Override // defpackage.pu7
    public final void r(lu7 lu7Var) {
        boolean zB = lu7Var.b(4, 5);
        PlayerControlView playerControlView = this.a;
        if (zB) {
            int i2 = PlayerControlView.d0;
            playerControlView.i();
        }
        if (lu7Var.b(4, 5, 7)) {
            int i3 = PlayerControlView.d0;
            playerControlView.j();
        }
        if (lu7Var.a(8)) {
            int i4 = PlayerControlView.d0;
            playerControlView.k();
        }
        if (lu7Var.a(9)) {
            int i5 = PlayerControlView.d0;
            playerControlView.l();
        }
        if (lu7Var.b(8, 9, 11, 0, 13)) {
            int i6 = PlayerControlView.d0;
            playerControlView.h();
        }
        if (lu7Var.b(11, 0)) {
            int i7 = PlayerControlView.d0;
            playerControlView.m();
        }
    }
}
