package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vwa extends rr4 {
    public final String b;
    public final String c;

    public vwa(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vwa.class != obj.getClass()) {
            return false;
        }
        vwa vwaVar = (vwa) obj;
        return this.a.equals(vwaVar.a) && Objects.equals(this.b, vwaVar.b) && this.c.equals(vwaVar.c);
    }

    public final int hashCode() {
        int iD = y02.d(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iD + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.rr4
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
