package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rd7 extends xd1 {
    public static final float[] d;
    public static final float[] e;
    public static final float[] f;
    public static final float[] g;

    static {
        float[] fArrO = mq5.O(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, mq5.o((float[]) ab6.c.b, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        d = fArrO;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        e = fArr;
        f = mq5.L(fArrO);
        g = mq5.L(fArr);
    }

    @Override // defpackage.xd1
    public final float[] a(float[] fArr) {
        fArr.getClass();
        mq5.P(d, fArr);
        fArr[0] = Math.signum(fArr[0]) * ((float) Math.pow(Math.abs(fArr[0]), 0.3333333432674408d));
        fArr[1] = Math.signum(fArr[1]) * ((float) Math.pow(Math.abs(fArr[1]), 0.3333333432674408d));
        fArr[2] = Math.signum(fArr[2]) * ((float) Math.pow(Math.abs(fArr[2]), 0.3333333432674408d));
        mq5.P(e, fArr);
        return fArr;
    }

    @Override // defpackage.xd1
    public final float b(int i2) {
        return i2 == 0 ? 1.0f : 0.5f;
    }

    @Override // defpackage.xd1
    public final float c(int i2) {
        return i2 == 0 ? 0.0f : -0.5f;
    }

    @Override // defpackage.xd1
    public final float[] e(float[] fArr) {
        fArr[0] = jg8.c(fArr[0], 0.0f, 1.0f);
        fArr[1] = jg8.c(fArr[1], -0.5f, 0.5f);
        fArr[2] = jg8.c(fArr[2], -0.5f, 0.5f);
        mq5.P(g, fArr);
        float f2 = fArr[0];
        fArr[0] = f2 * f2 * f2;
        float f3 = fArr[1];
        fArr[1] = f3 * f3 * f3;
        float f4 = fArr[2];
        fArr[2] = f4 * f4 * f4;
        mq5.P(f, fArr);
        return fArr;
    }
}
