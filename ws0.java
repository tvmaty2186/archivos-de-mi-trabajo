package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ws0 extends cg0 implements ln0 {
    public ws0(u57 u57Var, y28 y28Var, v57 v57Var) {
        super(u57Var, y28Var, v57Var);
        u57Var.getClass();
        v57Var.getClass();
    }

    @Override // defpackage.cg0
    public final Object a(int i2) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i2) / 2.0d), Bitmap.Config.RGB_565);
    }

    @Override // defpackage.cg0
    public final void c(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        bitmap.recycle();
    }

    @Override // defpackage.cg0
    public final int g(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return bitmap.getAllocationByteCount();
    }

    @Override // defpackage.cg0
    public final Object i(us0 us0Var) {
        Bitmap bitmap = (Bitmap) super.i(us0Var);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    @Override // defpackage.cg0
    public final boolean k(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    @Override // defpackage.cg0
    public final int f(int i2) {
        return i2;
    }

    @Override // defpackage.cg0
    public final int h(int i2) {
        return i2;
    }
}
