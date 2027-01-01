package defpackage;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e2c {
    public final ls0 a;
    public final /* synthetic */ int b;

    public e2c(ls0 ls0Var, int i2) {
        this.b = i2;
        this.a = ls0Var;
    }

    public static float a(int i2, int i3) {
        float fH = x20.H(i2) - x20.H(i3);
        float fZ = x20.z(i2) - x20.z(i3);
        float fD = x20.d(i2) - x20.d(i3);
        return (float) Math.sqrt((fD * fD) + (fZ * fZ) + (fH * fH));
    }

    public static int d(int i2) {
        return (int) ((Color.blue(i2) * 0.114f) + (Color.green(i2) * 0.587f) + (Color.red(i2) * 0.299f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0192, code lost:
    
        r16 = r16;
        r16 = r16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [int] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean b(android.graphics.Bitmap r25) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e2c.b(android.graphics.Bitmap):java.lang.Boolean");
    }

    public final void c(Float f, Boolean bool) {
        if (mq5.o) {
            mq5.b("BrokenCreativeDetector", this.a.a.name() + " result - " + f + " (isBroken - " + bool + ')', false, new Object[0]);
        }
    }
}
