package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import defpackage.js1;
import defpackage.ll5;
import defpackage.mn0;
import java.security.MessageDigest;
import jp.wasabeef.glide.transformations.internal.Utils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class MaskTransformation extends BitmapTransformation {
    private static final String ID = "jp.wasabeef.glide.transformations.MaskTransformation.1";
    private static final int VERSION = 1;
    private static Paint paint;
    private int maskId;

    static {
        Paint paint2 = new Paint();
        paint = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public MaskTransformation(int i2) {
        this.maskId = i2;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public boolean equals(Object obj) {
        return (obj instanceof MaskTransformation) && ((MaskTransformation) obj).maskId == this.maskId;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public int hashCode() {
        return (this.maskId * 10) - 1949385457;
    }

    public String toString() {
        return js1.k(new StringBuilder("MaskTransformation(maskId="), ")", this.maskId);
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull mn0 mn0Var, @NonNull Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapG = mn0Var.g(width, height, Bitmap.Config.ARGB_8888);
        bitmapG.setHasAlpha(true);
        Drawable maskDrawable = Utils.getMaskDrawable(context.getApplicationContext(), this.maskId);
        setCanvasBitmapDensity(bitmap, bitmapG);
        Canvas canvas = new Canvas(bitmapG);
        maskDrawable.setBounds(0, 0, width, height);
        maskDrawable.draw(canvas);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapG;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.maskId).getBytes(ll5.a));
    }
}
