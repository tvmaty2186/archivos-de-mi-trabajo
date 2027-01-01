package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f09 extends zx3 {
    public Drawable d;
    public pt e;

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            pt ptVar = this.e;
            if (ptVar != null && !ptVar.d) {
                xi3.l(e13.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(ptVar)), Integer.valueOf(System.identityHashCode((d13) ptVar.b)), ptVar.toString());
                ptVar.e = true;
                ptVar.f = true;
                ptVar.d();
            }
            super.draw(canvas);
            Drawable drawable = this.d;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.d.draw(canvas);
            }
        }
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // defpackage.zx3, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        pt ptVar = this.e;
        if (ptVar != null) {
            ptVar.h(z);
        }
        return super.setVisible(z, z2);
    }
}
