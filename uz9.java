package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uz9 implements pu7, pca, View.OnClickListener, PopupWindow.OnDismissListener {
    public final /* synthetic */ StyledPlayerControlView a;

    public uz9(StyledPlayerControlView styledPlayerControlView) {
        this.a = styledPlayerControlView;
    }

    @Override // defpackage.pca
    public final void c(long j) {
        StyledPlayerControlView styledPlayerControlView = this.a;
        styledPlayerControlView.n0 = true;
        TextView textView = styledPlayerControlView.D;
        if (textView != null) {
            textView.setText(iya.r(styledPlayerControlView.F, styledPlayerControlView.G, j));
        }
        styledPlayerControlView.a.h();
    }

    @Override // defpackage.pca
    public final void d(long j) {
        StyledPlayerControlView styledPlayerControlView = this.a;
        TextView textView = styledPlayerControlView.D;
        if (textView != null) {
            textView.setText(iya.r(styledPlayerControlView.F, styledPlayerControlView.G, j));
        }
    }

    @Override // defpackage.pca
    public final void e(long j, boolean z) {
        tu7 tu7Var;
        int i2;
        StyledPlayerControlView styledPlayerControlView = this.a;
        styledPlayerControlView.n0 = false;
        if (!z && (tu7Var = styledPlayerControlView.h0) != null) {
            sf3 sf3Var = (sf3) tu7Var;
            kda kdaVarM = sf3Var.m();
            if (styledPlayerControlView.m0 && !kdaVarM.p()) {
                int iO = kdaVarM.o();
                i2 = 0;
                while (true) {
                    long jG = iya.G(kdaVarM.m(i2, styledPlayerControlView.I, 0L).m);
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
            styledPlayerControlView.n();
        }
        styledPlayerControlView.a.i();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StyledPlayerControlView styledPlayerControlView = this.a;
        ImageView imageView = styledPlayerControlView.w;
        View view2 = styledPlayerControlView.B;
        View view3 = styledPlayerControlView.A;
        View view4 = styledPlayerControlView.z;
        nx7 nx7Var = styledPlayerControlView.a;
        tu7 tu7Var = styledPlayerControlView.h0;
        if (tu7Var == null) {
            return;
        }
        nx7Var.i();
        if (styledPlayerControlView.n == view) {
            ((sf3) tu7Var).G();
            return;
        }
        if (styledPlayerControlView.m == view) {
            ((sf3) tu7Var).H();
            return;
        }
        if (styledPlayerControlView.p == view) {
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
        if (styledPlayerControlView.q == view) {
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
        if (styledPlayerControlView.o == view) {
            sf3 sf3Var3 = (sf3) tu7Var;
            int iR = sf3Var3.r();
            if (iR != 1 && iR != 4 && sf3Var3.q()) {
                sf3Var3.M(false);
                return;
            }
            int iR2 = sf3Var3.r();
            if (iR2 == 1) {
                sf3Var3.B();
            } else if (iR2 == 4) {
                y02.q(sf3Var3, C.TIME_UNSET, false);
            }
            sf3Var3.M(true);
            return;
        }
        if (styledPlayerControlView.t == view) {
            sf3 sf3Var4 = (sf3) tu7Var;
            sf3Var4.Y();
            sf3Var4.N(lb0.B(sf3Var4.F, styledPlayerControlView.q0));
            return;
        }
        if (styledPlayerControlView.u == view) {
            sf3 sf3Var5 = (sf3) tu7Var;
            sf3Var5.Y();
            sf3Var5.O(!sf3Var5.G);
            return;
        }
        if (view4 == view) {
            nx7Var.h();
            styledPlayerControlView.d(styledPlayerControlView.f, view4);
            return;
        }
        if (view3 == view) {
            nx7Var.h();
            styledPlayerControlView.d(styledPlayerControlView.g, view3);
        } else if (view2 == view) {
            nx7Var.h();
            styledPlayerControlView.d(styledPlayerControlView.f977i, view2);
        } else if (imageView == view) {
            nx7Var.h();
            styledPlayerControlView.d(styledPlayerControlView.f976h, imageView);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        StyledPlayerControlView styledPlayerControlView = this.a;
        if (styledPlayerControlView.w0) {
            styledPlayerControlView.a.i();
        }
    }

    @Override // defpackage.pu7
    public final void r(lu7 lu7Var) {
        boolean zB = lu7Var.b(4, 5);
        StyledPlayerControlView styledPlayerControlView = this.a;
        if (zB) {
            float[] fArr = StyledPlayerControlView.x0;
            styledPlayerControlView.l();
        }
        if (lu7Var.b(4, 5, 7)) {
            float[] fArr2 = StyledPlayerControlView.x0;
            styledPlayerControlView.n();
        }
        if (lu7Var.a(8)) {
            float[] fArr3 = StyledPlayerControlView.x0;
            styledPlayerControlView.o();
        }
        if (lu7Var.a(9)) {
            float[] fArr4 = StyledPlayerControlView.x0;
            styledPlayerControlView.q();
        }
        if (lu7Var.b(8, 9, 11, 0, 16, 17, 13)) {
            float[] fArr5 = StyledPlayerControlView.x0;
            styledPlayerControlView.k();
        }
        if (lu7Var.b(11, 0)) {
            float[] fArr6 = StyledPlayerControlView.x0;
            styledPlayerControlView.r();
        }
        if (lu7Var.a(12)) {
            float[] fArr7 = StyledPlayerControlView.x0;
            styledPlayerControlView.m();
        }
        if (lu7Var.a(2)) {
            float[] fArr8 = StyledPlayerControlView.x0;
            styledPlayerControlView.s();
        }
    }
}
