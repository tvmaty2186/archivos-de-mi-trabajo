package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y69 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;

    public y69(float f, float f2, float f3, String str) {
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropResult{direction='");
        sb.append(this.a);
        sb.append("', totalCropRatio=");
        sb.append(this.b);
        sb.append(", singleSideCropRatio=");
        sb.append(this.c);
        sb.append(", singleSideCropPixels=");
        return ij6.p(sb, this.d, '}');
    }
}
