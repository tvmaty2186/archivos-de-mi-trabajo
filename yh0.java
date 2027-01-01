package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class yh0 implements wh4, Cloneable {
    public final String a;
    public final String b;
    public final su6[] c;

    public yh0(String str, String str2, su6[] su6VarArr) {
        yk7.G(str, "Name");
        this.a = str;
        this.b = str2;
        if (su6VarArr != null) {
            this.c = su6VarArr;
        } else {
            this.c = new su6[0];
        }
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wh4) {
            yh0 yh0Var = (yh0) obj;
            if (this.a.equals(yh0Var.a) && jr0.i(this.b, yh0Var.b)) {
                su6[] su6VarArr = yh0Var.c;
                su6[] su6VarArr2 = this.c;
                if (su6VarArr2 == null) {
                    if (su6VarArr == null) {
                        return true;
                    }
                } else if (su6VarArr != null && su6VarArr2.length == su6VarArr.length) {
                    for (int i2 = 0; i2 < su6VarArr2.length; i2++) {
                        if (jr0.i(su6VarArr2[i2], su6VarArr[i2])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = jr0.B(jr0.B(17, this.a), this.b);
        for (su6 su6Var : this.c) {
            iB = jr0.B(iB, su6Var);
        }
        return iB;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        String str = this.b;
        if (str != null) {
            sb.append("=");
            sb.append(str);
        }
        for (su6 su6Var : this.c) {
            sb.append("; ");
            sb.append(su6Var);
        }
        return sb.toString();
    }
}
