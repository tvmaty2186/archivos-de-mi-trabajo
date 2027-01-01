package defpackage;

import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class uz2 {
    public static final uz2 b = new uz2(0);
    public static final uz2 c = new uz2(3);
    public static final uz2 d = new uz2(1);
    public static final uz2 e;
    public static final uz2 f;
    public static final uz2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final eh7 f4327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f4328i;
    public final /* synthetic */ int a;

    static {
        uz2 uz2Var = new uz2(2);
        e = uz2Var;
        f = new uz2(4);
        g = uz2Var;
        f4327h = eh7.a(uz2Var, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f4328i = true;
    }

    public /* synthetic */ uz2(int i2) {
        this.a = i2;
    }

    public final DownsampleStrategy$SampleSizeRounding a(int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 0:
                return DownsampleStrategy$SampleSizeRounding.MEMORY;
            case 1:
                return b(i2, i3, i4, i5) == 1.0f ? DownsampleStrategy$SampleSizeRounding.QUALITY : c.a(i2, i3, i4, i5);
            case 2:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
            case 3:
                return f4328i ? DownsampleStrategy$SampleSizeRounding.QUALITY : DownsampleStrategy$SampleSizeRounding.MEMORY;
            default:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
        }
    }

    public final float b(int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 0:
                int iCeil = (int) Math.ceil(Math.max(i3 / i5, i2 / i4));
                int iMax = Math.max(1, Integer.highestOneBit(iCeil));
                return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
            case 1:
                return Math.min(1.0f, c.b(i2, i3, i4, i5));
            case 2:
                return Math.max(i4 / i2, i5 / i3);
            case 3:
                if (f4328i) {
                    return Math.min(i4 / i2, i5 / i3);
                }
                int iMax2 = Math.max(i3 / i5, i2 / i4);
                if (iMax2 == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax2);
            default:
                return 1.0f;
        }
    }
}
