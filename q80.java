package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q80 {
    public String a;

    public /* synthetic */ q80(String str) {
        this.a = str;
    }

    public static q80 b(hl7 hl7Var) {
        String str;
        hl7Var.B(2);
        int iQ = hl7Var.q();
        int i2 = iQ >> 1;
        int iQ2 = ((hl7Var.q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7) {
            str = "dvhe";
        } else if (i2 == 8) {
            str = "hev1";
        } else {
            if (i2 != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i2);
        return new q80(jl5.j(sb, iQ2 >= 10 ? "." : ".0", iQ2));
    }

    public r80 a() {
        String str = this.a;
        if (str != null) {
            return new r80(str);
        }
        j2b.h("Missing required properties: identifier");
        return null;
    }

    public void c(String str) {
        if (str != null) {
            this.a = str;
        } else {
            j2b.o("Null identifier");
        }
    }
}
