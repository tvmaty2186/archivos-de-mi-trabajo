package defpackage;

import java.nio.FloatBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class na8 {
    public final int a;
    public final FloatBuffer b;
    public final FloatBuffer c;
    public final int d;

    public na8(ka8 ka8Var) {
        float[] fArr = ka8Var.c;
        this.a = fArr.length / 3;
        this.b = yk7.p(fArr);
        this.c = yk7.p(ka8Var.d);
        int i2 = ka8Var.b;
        if (i2 == 1) {
            this.d = 5;
        } else if (i2 != 2) {
            this.d = 4;
        } else {
            this.d = 6;
        }
    }

    public na8(ka8 ka8Var, boolean z) {
        float[] fArr = ka8Var.c;
        this.a = fArr.length / 3;
        this.b = in7.t(fArr);
        this.c = in7.t(ka8Var.d);
        int i2 = ka8Var.b;
        if (i2 == 1) {
            this.d = 5;
        } else if (i2 != 2) {
            this.d = 4;
        } else {
            this.d = 6;
        }
    }
}
