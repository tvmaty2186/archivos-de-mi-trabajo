package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import defpackage.fw8;
import defpackage.hya;
import defpackage.ij6;
import defpackage.mn0;
import defpackage.nn0;
import defpackage.via;
import defpackage.zg0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BitmapTransformation implements via {
    @Override // defpackage.ll5
    public abstract boolean equals(Object obj);

    @Override // defpackage.ll5
    public abstract int hashCode();

    public void setCanvasBitmapDensity(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2) {
        bitmap2.setDensity(bitmap.getDensity());
    }

    public abstract Bitmap transform(@NonNull Context context, @NonNull mn0 mn0Var, @NonNull Bitmap bitmap, int i2, int i3);

    @Override // defpackage.via
    @NonNull
    public final fw8 transform(@NonNull Context context, @NonNull fw8 fw8Var, int i2, int i3) {
        if (!hya.U(i2, i3)) {
            zg0.p(ij6.j(i2, i3, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
            return null;
        }
        mn0 mn0Var = a.b(context).a;
        Bitmap bitmap = (Bitmap) fw8Var.get();
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getWidth();
        }
        int i4 = i2;
        if (i3 == Integer.MIN_VALUE) {
            i3 = bitmap.getHeight();
        }
        Bitmap bitmapTransform = transform(context.getApplicationContext(), mn0Var, bitmap, i4, i3);
        return bitmap.equals(bitmapTransform) ? fw8Var : nn0.b(mn0Var, bitmapTransform);
    }

    @Override // defpackage.ll5
    public abstract void updateDiskCacheKey(@NonNull MessageDigest messageDigest);
}
