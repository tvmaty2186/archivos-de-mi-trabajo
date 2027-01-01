package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nz1 extends f96 {
    public final RectF r;

    public nz1(nz1 nz1Var) {
        super(nz1Var);
        this.r = nz1Var.r;
    }

    @Override // defpackage.f96, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        oz1 oz1Var = new oz1(this);
        oz1Var.y = this;
        oz1Var.invalidateSelf();
        return oz1Var;
    }

    public nz1(bh9 bh9Var, RectF rectF) {
        super(bh9Var);
        this.r = rectF;
    }
}
