package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class es4 {
    public static final es4 c;
    public final Bitmap.Config a;
    public final Bitmap.Config b;

    static {
        b72 b72Var = new b72(21, false);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        b72Var.b = config;
        b72Var.c = config;
        c = new es4(b72Var);
    }

    public es4(b72 b72Var) {
        this.a = (Bitmap.Config) b72Var.b;
        this.b = (Bitmap.Config) b72Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || es4.class != obj.getClass()) {
            return false;
        }
        es4 es4Var = (es4) obj;
        return this.a == es4Var.a && this.b == es4Var.b;
    }

    public final int hashCode() {
        int iOrdinal = (this.a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.b;
        return (iOrdinal + (config != null ? config.ordinal() : 0)) * 29791;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDecodeOptions{");
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.y(String.valueOf(100), "minDecodeIntervalMs");
        i93VarJ0.y(String.valueOf(Integer.MAX_VALUE), "maxDimensionPx");
        i93VarJ0.x("decodePreviewFrame", false);
        i93VarJ0.x("useLastFrameForPreview", false);
        i93VarJ0.x("useEncodedImageForPreview", false);
        i93VarJ0.x("decodeAllFrames", false);
        i93VarJ0.x("forceStaticImage", false);
        i93VarJ0.y(this.a.name(), "bitmapConfigName");
        i93VarJ0.y(this.b.name(), "animatedBitmapConfigName");
        i93VarJ0.y(null, "customImageDecoder");
        i93VarJ0.y(null, "bitmapTransformation");
        i93VarJ0.y(null, "colorSpace");
        return dv9.l(sb, i93VarJ0.toString(), "}");
    }
}
