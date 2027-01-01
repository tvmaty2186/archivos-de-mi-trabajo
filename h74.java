package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class h74 {
    public final g74 a;
    public final int[] b;

    public h74(g74 g74Var, int[] iArr) {
        if (iArr.length == 0) {
            gx8.c();
            throw null;
        }
        this.a = g74Var;
        int length = iArr.length;
        int i2 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i2 < length && iArr[i2] == 0) {
            i2++;
        }
        if (i2 == length) {
            this.b = new int[]{0};
            return;
        }
        int i3 = length - i2;
        int[] iArr2 = new int[i3];
        this.b = iArr2;
        System.arraycopy(iArr, i2, iArr2, 0, i3);
    }

    public final h74 a(h74 h74Var) {
        g74 g74Var = h74Var.a;
        g74 g74Var2 = this.a;
        if (!g74Var2.equals(g74Var)) {
            zg0.p("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        int[] iArr = this.b;
        if (iArr[0] == 0) {
            return h74Var;
        }
        int[] iArr2 = h74Var.b;
        if (iArr2[0] == 0) {
            return this;
        }
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i2 = length; i2 < iArr.length; i2++) {
            iArr3[i2] = iArr2[i2 - length] ^ iArr[i2];
        }
        return new h74(g74Var2, iArr3);
    }

    public final int b() {
        return this.b.length - 1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int[] iArr = this.b;
            int i2 = iArr[(iArr.length - 1) - iB];
            if (i2 != 0) {
                if (i2 < 0) {
                    sb.append(" - ");
                    i2 = -i2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || i2 != 1) {
                    g74 g74Var = this.a;
                    if (i2 == 0) {
                        g74Var.getClass();
                        gx8.c();
                        return null;
                    }
                    int i3 = g74Var.b[i2];
                    if (i3 == 0) {
                        sb.append('1');
                    } else if (i3 == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(i3);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
        }
        return sb.toString();
    }
}
