package defpackage;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bi9 extends ai9 {
    public boolean f = false;
    public float g = 0.0f;

    public bi9(FrameLayout frameLayout) {
        d(frameLayout);
    }

    private void d(View view) {
        view.setOutlineProvider(new i61(this, 1));
    }

    @Override // defpackage.ai9
    public final void a(FrameLayout frameLayout) {
        bh9 bh9Var;
        bh9 bh9Var2;
        RectF rectF;
        bh9 bh9Var3 = this.c;
        this.g = (bh9Var3 == null || (rectF = this.d) == null) ? 0.0f : bh9Var3.f.b(rectF);
        boolean z = false;
        if ((this.d.isEmpty() || (bh9Var2 = this.c) == null) ? false : bh9Var2.f(this.d)) {
            z = true;
        } else if (!this.d.isEmpty() && (bh9Var = this.c) != null && this.b && !bh9Var.f(this.d)) {
            bh9 bh9Var4 = this.c;
            if ((bh9Var4.a instanceof x09) && (bh9Var4.b instanceof x09) && (bh9Var4.d instanceof x09) && (bh9Var4.c instanceof x09)) {
                float fB = bh9Var4.e.b(this.d);
                float fB2 = this.c.f.b(this.d);
                float fB3 = this.c.f353h.b(this.d);
                float fB4 = this.c.g.b(this.d);
                if (fB == 0.0f && fB3 == 0.0f && fB2 == fB4) {
                    RectF rectF2 = this.d;
                    rectF2.set(rectF2.left - fB2, rectF2.top, rectF2.right, rectF2.bottom);
                    this.g = fB2;
                } else if (fB == 0.0f && fB2 == 0.0f && fB3 == fB4) {
                    RectF rectF3 = this.d;
                    rectF3.set(rectF3.left, rectF3.top - fB3, rectF3.right, rectF3.bottom);
                    this.g = fB3;
                } else if (fB2 == 0.0f && fB4 == 0.0f && fB == fB3) {
                    RectF rectF4 = this.d;
                    rectF4.set(rectF4.left, rectF4.top, rectF4.right + fB, rectF4.bottom);
                    this.g = fB;
                } else if (fB3 == 0.0f && fB4 == 0.0f && fB == fB2) {
                    RectF rectF5 = this.d;
                    rectF5.set(rectF5.left, rectF5.top, rectF5.right, rectF5.bottom + fB);
                    this.g = fB;
                }
                z = true;
            }
        }
        this.f = z;
        frameLayout.setClipToOutline(!b());
        if (b()) {
            frameLayout.invalidate();
        } else {
            frameLayout.invalidateOutline();
        }
    }

    @Override // defpackage.ai9
    public final boolean b() {
        return !this.f || this.a;
    }
}
