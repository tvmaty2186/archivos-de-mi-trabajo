package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import defpackage.ll5;
import defpackage.mn0;
import defpackage.xia;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.internal.Utils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class CropCircleWithBorderTransformation extends BitmapTransformation {
    private static final String ID = "jp.wasabeef.glide.transformations.CropCircleWithBorderTransformation.1";
    private static final int VERSION = 1;
    private int borderColor;
    private int borderSize;

    public CropCircleWithBorderTransformation() {
        this.borderSize = Utils.toDp(4);
        this.borderColor = -16777216;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public boolean equals(Object obj) {
        if (!(obj instanceof CropCircleWithBorderTransformation)) {
            return false;
        }
        CropCircleWithBorderTransformation cropCircleWithBorderTransformation = (CropCircleWithBorderTransformation) obj;
        return cropCircleWithBorderTransformation.borderSize == this.borderSize && cropCircleWithBorderTransformation.borderColor == this.borderColor;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public int hashCode() {
        return (this.borderSize * 100) + 882652245 + this.borderColor + 10;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull mn0 mn0Var, @NonNull Bitmap bitmap, int i2, int i3) {
        Bitmap bitmapC = xia.c(mn0Var, bitmap, i2, i3);
        setCanvasBitmapDensity(bitmap, bitmapC);
        Paint paint = new Paint();
        paint.setColor(this.borderColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.borderSize);
        paint.setAntiAlias(true);
        new Canvas(bitmapC).drawCircle(i2 / 2.0f, i3 / 2.0f, (Math.max(i2, i3) / 2.0f) - (this.borderSize / 2.0f), paint);
        return bitmapC;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.borderSize + this.borderColor).getBytes(ll5.a));
    }

    public CropCircleWithBorderTransformation(int i2, int i3) {
        this.borderSize = i2;
        this.borderColor = i3;
    }
}
