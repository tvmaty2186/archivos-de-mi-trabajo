package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import defpackage.js1;
import defpackage.ll5;
import defpackage.mn0;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.internal.FastBlur;
import jp.wasabeef.glide.transformations.internal.RSBlur;
import jp.wasabeef.glide.transformations.internal.SupportRSBlur;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class SupportRSBlurTransformation extends BitmapTransformation {
    private static int DEFAULT_DOWN_SAMPLING = 1;
    private static final String ID = "jp.wasabeef.glide.transformations.SupportRSBlurTransformation.1";
    private static int MAX_RADIUS = 25;
    private static final int VERSION = 1;
    private int radius;
    private int sampling;

    public SupportRSBlurTransformation() {
        this(MAX_RADIUS, DEFAULT_DOWN_SAMPLING);
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public boolean equals(Object obj) {
        if (!(obj instanceof SupportRSBlurTransformation)) {
            return false;
        }
        SupportRSBlurTransformation supportRSBlurTransformation = (SupportRSBlurTransformation) obj;
        return supportRSBlurTransformation.radius == this.radius && supportRSBlurTransformation.sampling == this.sampling;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public int hashCode() {
        return (this.sampling * 10) + (this.radius * 1000) + 1842095596;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SupportRSBlurTransformation(radius=");
        sb.append(this.radius);
        sb.append(", sampling=");
        return js1.k(sb, ")", this.sampling);
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull mn0 mn0Var, @NonNull Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = this.sampling;
        Bitmap bitmapG = mn0Var.g(width / i4, height / i4, Bitmap.Config.ARGB_8888);
        setCanvasBitmapDensity(bitmap, bitmapG);
        Canvas canvas = new Canvas(bitmapG);
        int i5 = this.sampling;
        canvas.scale(1.0f / i5, 1.0f / i5);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            return SupportRSBlur.blur(context, bitmapG, this.radius);
        } catch (NoClassDefFoundError unused) {
            return RSBlur.blur(context, bitmapG, this.radius);
        } catch (RuntimeException unused2) {
            return FastBlur.blur(bitmapG, this.radius, true);
        }
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.radius + this.sampling).getBytes(ll5.a));
    }

    public SupportRSBlurTransformation(int i2) {
        this(i2, DEFAULT_DOWN_SAMPLING);
    }

    public SupportRSBlurTransformation(int i2, int i3) {
        this.radius = i2;
        this.sampling = i3;
    }
}
