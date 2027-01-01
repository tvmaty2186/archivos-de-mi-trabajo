package defpackage;

import android.view.View;
import android.view.Window;
import com.cicada.player.utils.webVtt.VttCssStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ltb extends rv {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Window f3596i;
    public final qp9 j;

    public ltb(Window window, qp9 qp9Var) {
        this.f3596i = window;
        this.j = qp9Var;
    }

    @Override // defpackage.rv
    public final void R(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    w0(4);
                } else if (i3 == 2) {
                    w0(2);
                } else if (i3 == 8) {
                    ((aa4) this.j.a).i();
                }
            }
        }
    }

    @Override // defpackage.rv
    public final boolean T() {
        return (this.f3596i.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // defpackage.rv
    public final void k0(boolean z) {
        if (!z) {
            x0(8192);
            return;
        }
        Window window = this.f3596i;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        w0(8192);
    }

    @Override // defpackage.rv
    public final void m0() {
        x0(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        w0(4096);
    }

    @Override // defpackage.rv
    public final void n0(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    x0(4);
                    this.f3596i.clearFlags(1024);
                } else if (i3 == 2) {
                    x0(2);
                } else if (i3 == 8) {
                    ((aa4) this.j.a).p();
                }
            }
        }
    }

    public final void w0(int i2) {
        View decorView = this.f3596i.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    public final void x0(int i2) {
        View decorView = this.f3596i.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }
}
