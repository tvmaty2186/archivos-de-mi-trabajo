package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a80 {
    public String a;
    public int b;
    public List c;
    public byte d;

    public final b80 a() {
        String str;
        List list;
        if (this.d == 1 && (str = this.a) != null && (list = this.c) != null) {
            return new b80(str, this.b, list);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if ((1 & this.d) == 0) {
            sb.append(" importance");
        }
        if (this.c == null) {
            sb.append(" frames");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(List list) {
        if (list != null) {
            this.c = list;
        } else {
            j2b.o("Null frames");
        }
    }

    public final void c(int i2) {
        this.b = i2;
        this.d = (byte) (this.d | 1);
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
        } else {
            j2b.o("Null name");
        }
    }
}
