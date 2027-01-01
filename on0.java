package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class on0 implements via {
    public abstract Bitmap a(mn0 mn0Var, Bitmap bitmap, int i2, int i3);

    @Override // defpackage.via
    public final fw8 transform(Context context, fw8 fw8Var, int i2, int i3) {
        if (!hya.U(i2, i3)) {
            zg0.p(ij6.j(i2, i3, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        mn0 mn0Var = a.b(context).a;
        Bitmap bitmap = (Bitmap) fw8Var.get();
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getWidth();
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmap.getHeight();
        }
        Bitmap bitmapA = a(mn0Var, bitmap, i2, i3);
        return bitmap.equals(bitmapA) ? fw8Var : nn0.b(mn0Var, bitmapA);
    }
}
