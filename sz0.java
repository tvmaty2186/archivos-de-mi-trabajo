package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sz0 extends yzb {
    public final Typeface t;
    public final rz0 u;
    public boolean v;

    public sz0(rz0 rz0Var, Typeface typeface) {
        this.t = typeface;
        this.u = rz0Var;
    }

    @Override // defpackage.yzb
    public final void y(int i2) {
        if (this.v) {
            return;
        }
        this.u.o(this.t);
    }

    @Override // defpackage.yzb
    public final void z(Typeface typeface, boolean z) {
        if (this.v) {
            return;
        }
        this.u.o(typeface);
    }
}
