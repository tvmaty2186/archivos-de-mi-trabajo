package defpackage;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oz1 extends pz1 {
    @Override // defpackage.g96
    public final void f(Canvas canvas) {
        if (this.y.r.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        int i2 = Build.VERSION.SDK_INT;
        nz1 nz1Var = this.y;
        if (i2 >= 26) {
            canvas.clipOutRect(nz1Var.r);
        } else {
            canvas.clipRect(nz1Var.r, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }
}
