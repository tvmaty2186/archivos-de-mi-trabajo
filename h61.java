package defpackage;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h61 extends yzb {
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ h61(Object obj, int i2) {
        this.t = i2;
        this.u = obj;
    }

    @Override // defpackage.yzb
    public final void y(int i2) {
        switch (this.t) {
            case 0:
                break;
            default:
                q9a q9aVar = (q9a) this.u;
                q9aVar.e = true;
                p9a p9aVar = (p9a) q9aVar.f.get();
                if (p9aVar != null) {
                    p9aVar.a();
                }
                break;
        }
    }

    @Override // defpackage.yzb
    public final void z(Typeface typeface, boolean z) {
        int i2 = this.t;
        Object obj = this.u;
        switch (i2) {
            case 0:
                Chip chip = (Chip) obj;
                k61 k61Var = chip.e;
                chip.setText(k61Var.D0 ? k61Var.F : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    q9a q9aVar = (q9a) obj;
                    q9aVar.e = true;
                    p9a p9aVar = (p9a) q9aVar.f.get();
                    if (p9aVar != null) {
                        p9aVar.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void Q(int i2) {
    }
}
