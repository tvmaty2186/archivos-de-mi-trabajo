package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wm5 extends xd1 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm5(int i2, int i3, String str, long j) {
        super(str, j, i2);
        this.d = i3;
    }

    public static float f(float f) {
        return jg8.c(f, -2.0f, 2.0f);
    }

    @Override // defpackage.xd1
    public final float[] a(float[] fArr) {
        int i2 = this.d;
        fArr.getClass();
        switch (i2) {
            case 0:
                float f = fArr[0];
                float[] fArr2 = c94.f418h;
                float f2 = f / fArr2[0];
                float f3 = fArr[1] / fArr2[1];
                float f4 = fArr[2] / fArr2[2];
                float fPow = f2 > 0.008856452f ? (float) Math.pow(f2, 0.3333333432674408d) : (f2 * 7.787037f) + 0.13793103f;
                float fPow2 = f3 > 0.008856452f ? (float) Math.pow(f3, 0.3333333432674408d) : (f3 * 7.787037f) + 0.13793103f;
                float fPow3 = f4 > 0.008856452f ? (float) Math.pow(f4, 0.3333333432674408d) : (f4 * 7.787037f) + 0.13793103f;
                fArr[0] = jg8.c((116.0f * fPow2) - 16.0f, 0.0f, 100.0f);
                fArr[1] = jg8.c((fPow - fPow2) * 500.0f, -128.0f, 128.0f);
                fArr[2] = jg8.c((fPow2 - fPow3) * 200.0f, -128.0f, 128.0f);
                break;
            default:
                fArr[0] = f(fArr[0]);
                fArr[1] = f(fArr[1]);
                fArr[2] = f(fArr[2]);
                break;
        }
        return fArr;
    }

    @Override // defpackage.xd1
    public final float b(int i2) {
        switch (this.d) {
            case 0:
                return i2 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // defpackage.xd1
    public final float c(int i2) {
        switch (this.d) {
            case 0:
                return i2 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // defpackage.xd1
    public final float[] e(float[] fArr) {
        switch (this.d) {
            case 0:
                fArr[0] = jg8.c(fArr[0], 0.0f, 100.0f);
                fArr[1] = jg8.c(fArr[1], -128.0f, 128.0f);
                float fC = jg8.c(fArr[2], -128.0f, 128.0f);
                fArr[2] = fC;
                float f = (fArr[0] + 16.0f) / 116.0f;
                float f2 = (fArr[1] * 0.002f) + f;
                float f3 = f - (fC * 0.005f);
                float f4 = f2 > 0.20689656f ? f2 * f2 * f2 : (f2 - 0.13793103f) * 0.12841855f;
                float f5 = f > 0.20689656f ? f * f * f : (f - 0.13793103f) * 0.12841855f;
                float f6 = f3 > 0.20689656f ? f3 * f3 * f3 : (f3 - 0.13793103f) * 0.12841855f;
                float[] fArr2 = c94.f418h;
                fArr[0] = f4 * fArr2[0];
                fArr[1] = f5 * fArr2[1];
                fArr[2] = f6 * fArr2[2];
                break;
            default:
                fArr[0] = f(fArr[0]);
                fArr[1] = f(fArr[1]);
                fArr[2] = f(fArr[2]);
                break;
        }
        return fArr;
    }
}
