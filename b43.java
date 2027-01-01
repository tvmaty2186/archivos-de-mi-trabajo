package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b43 extends hya {
    public final /* synthetic */ int j;

    public /* synthetic */ b43(int i2) {
        this.j = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hya
    public final float J(dh2 dh2Var) {
        switch (this.j) {
            case 0:
                return ((View) dh2Var).getAlpha();
            case 1:
                return ((View) dh2Var).getScaleX();
            case 2:
                return ((View) dh2Var).getScaleY();
            case 3:
                return ((View) dh2Var).getRotation();
            case 4:
                return ((View) dh2Var).getRotationX();
            default:
                return ((View) dh2Var).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hya
    public final void p0(dh2 dh2Var, float f) {
        switch (this.j) {
            case 0:
                ((View) dh2Var).setAlpha(f);
                break;
            case 1:
                ((View) dh2Var).setScaleX(f);
                break;
            case 2:
                ((View) dh2Var).setScaleY(f);
                break;
            case 3:
                ((View) dh2Var).setRotation(f);
                break;
            case 4:
                ((View) dh2Var).setRotationX(f);
                break;
            default:
                ((View) dh2Var).setRotationY(f);
                break;
        }
    }
}
