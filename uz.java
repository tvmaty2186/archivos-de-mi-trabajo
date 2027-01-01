package defpackage;

import android.widget.FrameLayout;
import io.bidmachine.media3.ui.AspectRatioFrameLayout;
import razerdp.basepopup.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class uz implements Runnable {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uz(Object obj, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                this.b = false;
                int i2 = AspectRatioFrameLayout.d;
                break;
            case 1:
                this.b = false;
                int i3 = com.google.android.exoplayer2.ui.AspectRatioFrameLayout.d;
                break;
            case 2:
                a aVar = (a) this.c;
                aVar.a(this.b);
                aVar.c = null;
                break;
            case 3:
                hi2 hi2Var = (hi2) this.c;
                boolean z2 = this.b;
                hya.k();
                h20 h20Var = (h20) hi2Var.b;
                boolean z3 = h20Var.a;
                h20Var.a = z2;
                if (z3 != z2) {
                    ((gm9) h20Var.b).a(z2);
                }
                break;
            default:
                bfc bfcVar = (bfc) this.c;
                boolean zF = ((oec) bfcVar.b).f();
                oec oecVar = (oec) bfcVar.b;
                boolean z4 = oecVar.B != null && oecVar.B.booleanValue();
                oec oecVar2 = (oec) bfcVar.b;
                boolean z5 = this.b;
                oecVar2.B = Boolean.valueOf(z5);
                if (z4 == z5) {
                    odc odcVar = ((oec) bfcVar.b).f3800i;
                    oec.e(odcVar);
                    odcVar.o.b("Default data collection state already set to", Boolean.valueOf(z5));
                }
                if (((oec) bfcVar.b).f() != zF) {
                    boolean zF2 = ((oec) bfcVar.b).f();
                    oec oecVar3 = (oec) bfcVar.b;
                    if (oecVar3.B != null && oecVar3.B.booleanValue()) {
                        z = true;
                    }
                    if (zF2 != z) {
                        odc odcVar2 = ((oec) bfcVar.b).f3800i;
                        oec.e(odcVar2);
                        odcVar2.l.c("Default data collection is different than actual status", Boolean.valueOf(z5), Boolean.valueOf(zF));
                    }
                } else {
                    odc odcVar3 = ((oec) bfcVar.b).f3800i;
                    oec.e(odcVar3);
                    odcVar3.l.c("Default data collection is different than actual status", Boolean.valueOf(z5), Boolean.valueOf(zF));
                }
                bfcVar.j0();
                break;
        }
    }

    public /* synthetic */ uz(FrameLayout frameLayout, int i2) {
        this.a = i2;
        this.c = frameLayout;
    }
}
