package defpackage;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f19 extends e19 {
    @Override // defpackage.e19, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        w34.y();
        if (!this.b && !this.c && this.d <= 0.0f) {
            super.draw(canvas);
            w34.y();
            return;
        }
        d();
        b();
        canvas.clipPath(this.e);
        super.draw(canvas);
        w34.y();
    }
}
