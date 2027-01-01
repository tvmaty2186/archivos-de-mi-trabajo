package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.ui.PlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sw7 implements ou7, oca, View.OnClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ PlayerControlView a;

    public sw7(PlayerControlView playerControlView) {
        this.a = playerControlView;
    }

    @Override // defpackage.oca
    public final void c(long j) {
        PlayerControlView playerControlView = this.a;
        playerControlView.p0 = true;
        TextView textView = playerControlView.D;
        if (textView != null) {
            textView.setText(jya.C(playerControlView.F, playerControlView.G, j));
        }
        playerControlView.a.h();
    }

    @Override // defpackage.oca
    public final void d(long j) {
        PlayerControlView playerControlView = this.a;
        TextView textView = playerControlView.D;
        if (textView != null) {
            textView.setText(jya.C(playerControlView.F, playerControlView.G, j));
        }
    }

    @Override // defpackage.oca
    public final void e(long j, boolean z) {
        uu7 uu7Var;
        PlayerControlView playerControlView = this.a;
        playerControlView.p0 = false;
        if (!z && (uu7Var = playerControlView.j0) != null) {
            if (playerControlView.o0) {
                rf3 rf3Var = (rf3) uu7Var;
                if (rf3Var.s(17) && rf3Var.s(10)) {
                    lda ldaVarK = rf3Var.k();
                    int iO = ldaVarK.o();
                    int i2 = 0;
                    while (true) {
                        long jB0 = jya.b0(ldaVarK.m(i2, playerControlView.I, 0L).l);
                        if (j < jB0) {
                            break;
                        }
                        if (i2 == iO - 1) {
                            j = jB0;
                            break;
                        } else {
                            j -= jB0;
                            i2++;
                        }
                    }
                    rf3Var.D(i2, j, false);
                }
            } else {
                rf3 rf3Var2 = (rf3) uu7Var;
                if (rf3Var2.s(5)) {
                    rf3Var2.D(rf3Var2.h(), j, false);
                }
            }
            playerControlView.o();
        }
        playerControlView.a.i();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlayerControlView playerControlView = this.a;
        ImageView imageView = playerControlView.w;
        View view2 = playerControlView.B;
        View view3 = playerControlView.A;
        View view4 = playerControlView.z;
        nx7 nx7Var = playerControlView.a;
        uu7 uu7Var = playerControlView.j0;
        if (uu7Var == null) {
            return;
        }
        nx7Var.i();
        if (playerControlView.n == view) {
            rf3 rf3Var = (rf3) uu7Var;
            if (rf3Var.s(9)) {
                rf3Var.E();
                return;
            }
            return;
        }
        if (playerControlView.m == view) {
            rf3 rf3Var2 = (rf3) uu7Var;
            if (rf3Var2.s(7)) {
                rf3Var2.F();
                return;
            }
            return;
        }
        if (playerControlView.p == view) {
            rf3 rf3Var3 = (rf3) uu7Var;
            if (rf3Var3.p() == 4 || !rf3Var3.s(12)) {
                return;
            }
            rf3Var3.S();
            long jI = rf3Var3.i() + rf3Var3.w;
            long jN = rf3Var3.n();
            if (jN != C.TIME_UNSET) {
                jI = Math.min(jI, jN);
            }
            rf3Var3.D(rf3Var3.h(), Math.max(jI, 0L), false);
            return;
        }
        if (playerControlView.q == view) {
            rf3 rf3Var4 = (rf3) uu7Var;
            if (rf3Var4.s(11)) {
                rf3Var4.S();
                long jI2 = rf3Var4.i() + (-rf3Var4.v);
                long jN2 = rf3Var4.n();
                if (jN2 != C.TIME_UNSET) {
                    jI2 = Math.min(jI2, jN2);
                }
                rf3Var4.D(rf3Var4.h(), Math.max(jI2, 0L), false);
                return;
            }
            return;
        }
        if (playerControlView.o == view) {
            if (jya.Y(uu7Var, playerControlView.n0)) {
                jya.G(uu7Var);
                return;
            } else {
                jya.F(uu7Var);
                return;
            }
        }
        if (playerControlView.t == view) {
            rf3 rf3Var5 = (rf3) uu7Var;
            if (rf3Var5.s(15)) {
                rf3Var5.S();
                rf3Var5.J(tv.A(rf3Var5.G, playerControlView.s0));
                return;
            }
            return;
        }
        if (playerControlView.u == view) {
            rf3 rf3Var6 = (rf3) uu7Var;
            if (rf3Var6.s(14)) {
                rf3Var6.S();
                rf3Var6.K(!rf3Var6.H);
                return;
            }
            return;
        }
        if (view4 == view) {
            nx7Var.h();
            playerControlView.d(playerControlView.f, view4);
            return;
        }
        if (view3 == view) {
            nx7Var.h();
            playerControlView.d(playerControlView.g, view3);
        } else if (view2 == view) {
            nx7Var.h();
            playerControlView.d(playerControlView.f3217i, view2);
        } else if (imageView == view) {
            nx7Var.h();
            playerControlView.d(playerControlView.f3216h, imageView);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        PlayerControlView playerControlView = this.a;
        if (playerControlView.y0) {
            playerControlView.a.i();
        }
    }

    @Override // defpackage.ou7
    public final void q(mu7 mu7Var) {
        boolean zA = mu7Var.a(4, 5, 13);
        PlayerControlView playerControlView = this.a;
        if (zA) {
            float[] fArr = PlayerControlView.z0;
            playerControlView.m();
        }
        if (mu7Var.a(4, 5, 7, 13)) {
            float[] fArr2 = PlayerControlView.z0;
            playerControlView.o();
        }
        if (mu7Var.a(8, 13)) {
            float[] fArr3 = PlayerControlView.z0;
            playerControlView.p();
        }
        if (mu7Var.a(9, 13)) {
            float[] fArr4 = PlayerControlView.z0;
            playerControlView.r();
        }
        if (mu7Var.a(8, 9, 11, 0, 16, 17, 13)) {
            float[] fArr5 = PlayerControlView.z0;
            playerControlView.l();
        }
        if (mu7Var.a(11, 0, 13)) {
            float[] fArr6 = PlayerControlView.z0;
            playerControlView.s();
        }
        if (mu7Var.a(12, 13)) {
            float[] fArr7 = PlayerControlView.z0;
            playerControlView.n();
        }
        if (mu7Var.a(2, 13)) {
            float[] fArr8 = PlayerControlView.z0;
            playerControlView.t();
        }
    }
}
