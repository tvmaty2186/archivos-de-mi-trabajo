package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ax4 extends c13 {
    public final r13 l;
    public x3 m;
    public x0b n;

    public ax4(Context context, sg0 sg0Var, r13 r13Var, x3 x3Var) {
        super(context, sg0Var);
        this.l = r13Var;
        this.m = x3Var;
        x3Var.a = this;
    }

    @Override // defpackage.c13
    public final boolean d(boolean z, boolean z2, boolean z3) {
        x0b x0bVar;
        boolean zD = super.d(z, z2, z3);
        if (this.c != null && Settings.Global.getFloat(this.a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (x0bVar = this.n) != null) {
            return x0bVar.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.m.c();
        }
        if (z && z3) {
            this.m.y();
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i2;
        x0b x0bVar;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            no noVar = this.c;
            sg0 sg0Var = this.b;
            if (noVar != null && Settings.Global.getFloat(this.a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (x0bVar = this.n) != null) {
                x0bVar.setBounds(getBounds());
                n03.g(this.n, sg0Var.c[0]);
                this.n.draw(canvas);
                return;
            }
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.d;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.e;
            boolean z2 = objectAnimator2 != null && objectAnimator2.isRunning();
            r13 r13Var = this.l;
            r13Var.a.a();
            r13Var.a(canvas, bounds, fB, z, z2);
            int i3 = sg0Var.g;
            int i4 = this.j;
            Paint paint = this.f394i;
            if (i3 == 0) {
                this.l.d(canvas, paint, 0.0f, 1.0f, sg0Var.d, i4, 0);
                i2 = i3;
            } else {
                q13 q13Var = (q13) ((ArrayList) this.m.b).get(0);
                q13 q13Var2 = (q13) yz0.e(1, (ArrayList) this.m.b);
                r13 r13Var2 = this.l;
                if (r13Var2 instanceof ts5) {
                    i2 = i3;
                    r13Var2.d(canvas, paint, 0.0f, q13Var.a, sg0Var.d, i4, i2);
                    this.l.d(canvas, paint, q13Var2.b, 1.0f, sg0Var.d, i4, i2);
                } else {
                    i2 = i3;
                    i4 = 0;
                    r13Var2.d(canvas, paint, q13Var2.b, q13Var.a + 1.0f, sg0Var.d, 0, i2);
                }
            }
            for (int i5 = 0; i5 < ((ArrayList) this.m.b).size(); i5++) {
                q13 q13Var3 = (q13) ((ArrayList) this.m.b).get(i5);
                this.l.c(canvas, paint, q13Var3, this.j);
                if (i5 > 0 && i2 > 0) {
                    this.l.d(canvas, paint, ((q13) ((ArrayList) this.m.b).get(i5 - 1)).b, q13Var3.a, sg0Var.d, i4, i2);
                }
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.l.f();
    }
}
