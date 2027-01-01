package jp.wasabeef.glide.transformations;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import defpackage.ll5;
import defpackage.mn0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class CropTransformation extends BitmapTransformation {
    private static final String ID = "jp.wasabeef.glide.transformations.CropTransformation.1";
    private static final int VERSION = 1;
    private CropType cropType;
    private int height;
    private int width;

    /* JADX INFO: renamed from: jp.wasabeef.glide.transformations.CropTransformation$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$jp$wasabeef$glide$transformations$CropTransformation$CropType;

        static {
            int[] iArr = new int[CropType.values().length];
            $SwitchMap$jp$wasabeef$glide$transformations$CropTransformation$CropType = iArr;
            try {
                iArr[CropType.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$jp$wasabeef$glide$transformations$CropTransformation$CropType[CropType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$jp$wasabeef$glide$transformations$CropTransformation$CropType[CropType.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum CropType {
        TOP,
        CENTER,
        BOTTOM
    }

    public CropTransformation(int i2, int i3, CropType cropType) {
        CropType cropType2 = CropType.TOP;
        this.width = i2;
        this.height = i3;
        this.cropType = cropType;
    }

    private float getTop(float f) {
        int i2 = AnonymousClass1.$SwitchMap$jp$wasabeef$glide$transformations$CropTransformation$CropType[this.cropType.ordinal()];
        if (i2 == 2) {
            return (this.height - f) / 2.0f;
        }
        if (i2 != 3) {
            return 0.0f;
        }
        return this.height - f;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public boolean equals(Object obj) {
        if (!(obj instanceof CropTransformation)) {
            return false;
        }
        CropTransformation cropTransformation = (CropTransformation) obj;
        return cropTransformation.width == this.width && cropTransformation.height == this.height && cropTransformation.cropType == this.cropType;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public int hashCode() {
        return (this.cropType.ordinal() * 10) + (this.height * 1000) + ((this.width * DefaultOggSeeker.MATCH_BYTE_RANGE) - 1462327117);
    }

    public String toString() {
        return "CropTransformation(width=" + this.width + ", height=" + this.height + ", cropType=" + this.cropType + ")";
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation
    public Bitmap transform(@NonNull Context context, @NonNull mn0 mn0Var, @NonNull Bitmap bitmap, int i2, int i3) {
        int width = this.width;
        if (width == 0) {
            width = bitmap.getWidth();
        }
        this.width = width;
        int height = this.height;
        if (height == 0) {
            height = bitmap.getHeight();
        }
        this.height = height;
        Bitmap bitmapG = mn0Var.g(this.width, this.height, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapG.setHasAlpha(true);
        float fMax = Math.max(this.width / bitmap.getWidth(), this.height / bitmap.getHeight());
        float width2 = bitmap.getWidth() * fMax;
        float height2 = fMax * bitmap.getHeight();
        float f = (this.width - width2) / 2.0f;
        float top = getTop(height2);
        RectF rectF = new RectF(f, top, width2 + f, height2 + top);
        setCanvasBitmapDensity(bitmap, bitmapG);
        new Canvas(bitmapG).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
        return bitmapG;
    }

    @Override // jp.wasabeef.glide.transformations.BitmapTransformation, defpackage.ll5
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + this.width + this.height + this.cropType).getBytes(ll5.a));
    }

    public CropTransformation(int i2, int i3) {
        this(i2, i3, CropType.CENTER);
    }
}
