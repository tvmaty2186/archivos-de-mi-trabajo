package defpackage;

import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.ui.LegacyPlayerControlView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pq5 implements ou7, oca, View.OnClickListener {
    public final /* synthetic */ LegacyPlayerControlView a;

    public pq5(LegacyPlayerControlView legacyPlayerControlView) {
        this.a = legacyPlayerControlView;
    }

    @Override // defpackage.oca
    public final void c(long j) {
        LegacyPlayerControlView legacyPlayerControlView = this.a;
        legacyPlayerControlView.L = true;
        TextView textView = legacyPlayerControlView.m;
        if (textView != null) {
            textView.setText(jya.C(legacyPlayerControlView.o, legacyPlayerControlView.p, j));
        }
    }

    @Override // defpackage.oca
    public final void d(long j) {
        LegacyPlayerControlView legacyPlayerControlView = this.a;
        TextView textView = legacyPlayerControlView.m;
        if (textView != null) {
            textView.setText(jya.C(legacyPlayerControlView.o, legacyPlayerControlView.p, j));
        }
    }

    @Override // defpackage.oca
    public final void e(long j, boolean z) {
        uu7 uu7Var;
        int iH;
        LegacyPlayerControlView legacyPlayerControlView = this.a;
        legacyPlayerControlView.L = false;
        if (z || (uu7Var = legacyPlayerControlView.G) == null) {
            return;
        }
        rf3 rf3Var = (rf3) uu7Var;
        lda ldaVarK = rf3Var.k();
        if (legacyPlayerControlView.K && !ldaVarK.p()) {
            int iO = ldaVarK.o();
            iH = 0;
            while (true) {
                long jB0 = jya.b0(ldaVarK.m(iH, legacyPlayerControlView.r, 0L).l);
                if (j < jB0) {
                    break;
                }
                if (iH == iO - 1) {
                    j = jB0;
                    break;
                } else {
                    j -= jB0;
                    iH++;
                }
            }
        } else {
            iH = rf3Var.h();
        }
        rf3Var.D(iH, j, false);
        legacyPlayerControlView.g();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LegacyPlayerControlView legacyPlayerControlView = this.a;
        uu7 uu7Var = legacyPlayerControlView.G;
        if (uu7Var == null) {
            return;
        }
        if (legacyPlayerControlView.d == view) {
            ((rf3) uu7Var).E();
            return;
        }
        if (legacyPlayerControlView.c == view) {
            ((rf3) uu7Var).F();
            return;
        }
        if (legacyPlayerControlView.g == view) {
            rf3 rf3Var = (rf3) uu7Var;
            if (rf3Var.p() != 4) {
                rf3Var.S();
                long jI = rf3Var.i() + rf3Var.w;
                long jN = rf3Var.n();
                if (jN != C.TIME_UNSET) {
                    jI = Math.min(jI, jN);
                }
                rf3Var.D(rf3Var.h(), Math.max(jI, 0L), false);
                return;
            }
            return;
        }
        if (legacyPlayerControlView.f3214h == view) {
            rf3 rf3Var2 = (rf3) uu7Var;
            rf3Var2.S();
            long jI2 = rf3Var2.i() + (-rf3Var2.v);
            long jN2 = rf3Var2.n();
            if (jN2 != C.TIME_UNSET) {
                jI2 = Math.min(jI2, jN2);
            }
            rf3Var2.D(rf3Var2.h(), Math.max(jI2, 0L), false);
            return;
        }
        if (legacyPlayerControlView.e == view) {
            jya.G(uu7Var);
            return;
        }
        if (legacyPlayerControlView.f == view) {
            jya.F(uu7Var);
            return;
        }
        if (legacyPlayerControlView.f3215i == view) {
            rf3 rf3Var3 = (rf3) uu7Var;
            rf3Var3.S();
            rf3Var3.J(tv.A(rf3Var3.G, legacyPlayerControlView.O));
        } else if (legacyPlayerControlView.j == view) {
            rf3 rf3Var4 = (rf3) uu7Var;
            rf3Var4.S();
            rf3Var4.K(!rf3Var4.H);
        }
    }

    @Override // defpackage.ou7
    public final void q(mu7 mu7Var) {
        yp3 yp3Var = mu7Var.a;
        boolean zA = mu7Var.a(4, 5);
        LegacyPlayerControlView legacyPlayerControlView = this.a;
        if (zA) {
            int i2 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.f();
        }
        if (mu7Var.a(4, 5, 7)) {
            int i3 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.g();
        }
        if (yp3Var.a.get(8)) {
            int i4 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.h();
        }
        if (yp3Var.a.get(9)) {
            int i5 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.i();
        }
        if (mu7Var.a(8, 9, 11, 0, 13)) {
            int i6 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.e();
        }
        if (mu7Var.a(11, 0)) {
            int i7 = LegacyPlayerControlView.e0;
            legacyPlayerControlView.j();
        }
    }
}
