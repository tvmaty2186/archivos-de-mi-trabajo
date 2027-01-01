package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r84 implements fw8, rx4 {
    public final Drawable a;
    public final /* synthetic */ int b;

    public r84(Drawable drawable, int i2) {
        this.b = i2;
        in7.q(drawable, "Argument must not be null");
        this.a = drawable;
    }

    @Override // defpackage.fw8
    public final Class a() {
        switch (this.b) {
            case 0:
                return q84.class;
            default:
                return this.a.getClass();
        }
    }

    @Override // defpackage.fw8
    public final Object get() {
        Drawable drawable = this.a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // defpackage.fw8
    public final int getSize() {
        int i2 = this.b;
        Drawable drawable = this.a;
        switch (i2) {
            case 0:
                w84 w84Var = (w84) ((q84) drawable).a.b;
                au9 au9Var = w84Var.a;
                return (au9Var.j.length * 4) + au9Var.d.limit() + au9Var.f297i.length + w84Var.n;
            default:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    @Override // defpackage.rx4
    public void initialize() {
        int i2 = this.b;
        Drawable drawable = this.a;
        switch (i2) {
            case 0:
                ((w84) ((q84) drawable).a.b).l.prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof q84) {
                    ((w84) ((q84) drawable).a.b).l.prepareToDraw();
                }
                break;
        }
    }

    @Override // defpackage.fw8
    public final void recycle() {
        a36 a36Var;
        a36 a36Var2;
        a36 a36Var3;
        switch (this.b) {
            case 0:
                q84 q84Var = (q84) this.a;
                q84Var.stop();
                q84Var.d = true;
                w84 w84Var = (w84) q84Var.a.b;
                mv8 mv8Var = w84Var.d;
                w84Var.c.clear();
                Bitmap bitmap = w84Var.l;
                if (bitmap != null) {
                    w84Var.e.c(bitmap);
                    w84Var.l = null;
                }
                w84Var.f = false;
                u84 u84Var = w84Var.f4472i;
                if (u84Var != null) {
                    mv8Var.l(u84Var);
                    w84Var.f4472i = null;
                }
                u84 u84Var2 = w84Var.k;
                if (u84Var2 != null) {
                    mv8Var.l(u84Var2);
                    w84Var.k = null;
                }
                u84 u84Var3 = w84Var.m;
                if (u84Var3 != null) {
                    mv8Var.l(u84Var3);
                    w84Var.m = null;
                }
                au9 au9Var = w84Var.a;
                b72 b72Var = au9Var.c;
                au9Var.l = null;
                byte[] bArr = au9Var.f297i;
                if (bArr != null && (a36Var3 = (a36) b72Var.c) != null) {
                    a36Var3.h(bArr);
                }
                int[] iArr = au9Var.j;
                if (iArr != null && (a36Var2 = (a36) b72Var.c) != null) {
                    a36Var2.h(iArr);
                }
                Bitmap bitmap2 = au9Var.m;
                if (bitmap2 != null) {
                    ((mn0) b72Var.b).c(bitmap2);
                }
                au9Var.m = null;
                au9Var.d = null;
                au9Var.s = null;
                byte[] bArr2 = au9Var.e;
                if (bArr2 != null && (a36Var = (a36) b72Var.c) != null) {
                    a36Var.h(bArr2);
                }
                w84Var.j = true;
                break;
        }
    }

    private final void b() {
    }
}
