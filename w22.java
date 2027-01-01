package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class w22 implements r45 {
    public final r45[] a;
    public final int b;

    public w22(r45[] r45VarArr) {
        int iEstimateParsedLength;
        this.a = r45VarArr;
        int length = r45VarArr.length;
        int i2 = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.b = i2;
                return;
            }
            r45 r45Var = r45VarArr[length];
            if (r45Var != null && (iEstimateParsedLength = r45Var.estimateParsedLength()) > i2) {
                i2 = iEstimateParsedLength;
            }
        }
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return this.b;
    }

    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        int i3;
        int i4;
        r45[] r45VarArr = this.a;
        int length = r45VarArr.length;
        if (h32Var.f2908i == null) {
            h32Var.f2908i = new g32(h32Var);
        }
        g32 g32Var = h32Var.f2908i;
        boolean z = false;
        g32 g32Var2 = null;
        int i5 = i2;
        int i6 = i5;
        for (int i7 = 0; i7 < length; i7++) {
            r45 r45Var = r45VarArr[i7];
            if (r45Var == null) {
                if (i5 > i2) {
                    z = true;
                    break;
                }
                return i2;
            }
            int into = r45Var.parseInto(h32Var, charSequence, i2);
            if (into >= i2) {
                if (into <= i5) {
                    continue;
                } else {
                    if (into >= charSequence.length() || (i4 = i7 + 1) >= length || r45VarArr[i4] == null) {
                        return into;
                    }
                    if (h32Var.f2908i == null) {
                        h32Var.f2908i = new g32(h32Var);
                    }
                    g32Var2 = h32Var.f2908i;
                    i5 = into;
                }
            } else if (into < 0 && (i3 = ~into) > i6) {
                i6 = i3;
            }
            h32Var.d(g32Var);
        }
        if (i5 <= i2 && (i5 != i2 || !z)) {
            return ~i6;
        }
        if (g32Var2 != null) {
            h32Var.d(g32Var2);
        }
        return i5;
    }
}
