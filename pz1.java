package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class pz1 extends g96 {
    public static final /* synthetic */ int z = 0;
    public nz1 y;

    @Override // defpackage.g96, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.y = new nz1(this.y);
        return this;
    }

    public final void x(float f, float f2, float f3, float f4) {
        RectF rectF = this.y.r;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
