package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t0b extends s0b {
    public xm7[] a;
    public String b;
    public int c;

    public t0b(t0b t0bVar) {
        this.a = null;
        this.c = 0;
        this.b = t0bVar.b;
        xm7[] xm7VarArr = t0bVar.a;
        xm7[] xm7VarArr2 = new xm7[xm7VarArr.length];
        for (int i2 = 0; i2 < xm7VarArr.length; i2++) {
            xm7VarArr2[i2] = new xm7(xm7VarArr[i2]);
        }
        this.a = xm7VarArr2;
    }

    public xm7[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(xm7[] xm7VarArr) {
        xm7[] xm7VarArr2 = this.a;
        if (xm7VarArr2 != null && xm7VarArr != null && xm7VarArr2.length == xm7VarArr.length) {
            int i2 = 0;
            while (true) {
                if (i2 >= xm7VarArr2.length) {
                    xm7[] xm7VarArr3 = this.a;
                    for (int i3 = 0; i3 < xm7VarArr.length; i3++) {
                        xm7VarArr3[i3].a = xm7VarArr[i3].a;
                        int i4 = 0;
                        while (true) {
                            float[] fArr = xm7VarArr[i3].b;
                            if (i4 < fArr.length) {
                                xm7VarArr3[i3].b[i4] = fArr[i4];
                                i4++;
                            }
                        }
                    }
                    return;
                }
                xm7 xm7Var = xm7VarArr2[i2];
                char c = xm7Var.a;
                xm7 xm7Var2 = xm7VarArr[i2];
                if (c != xm7Var2.a || xm7Var.b.length != xm7Var2.b.length) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        xm7[] xm7VarArr4 = new xm7[xm7VarArr.length];
        for (int i5 = 0; i5 < xm7VarArr.length; i5++) {
            xm7VarArr4[i5] = new xm7(xm7VarArr[i5]);
        }
        this.a = xm7VarArr4;
    }

    public t0b() {
        this.a = null;
        this.c = 0;
    }
}
