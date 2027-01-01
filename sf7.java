package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sf7 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final Function0 e;

    public sf7(String str, String str2, int i2, int i3, Function0 function0) {
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = i3;
        this.e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf7)) {
            return false;
        }
        sf7 sf7Var = (sf7) obj;
        return this.a.equals(sf7Var.a) && this.b.equals(sf7Var.b) && this.c == sf7Var.c && this.d == sf7Var.d && this.e.equals(sf7Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ij6.d(this.d, ij6.d(this.c, y02.d(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PendingStart(bookId=", this.a, ", chapterId=", this.b, ", chapterPosition=");
        dv9.r(this.c, this.d, ", shelfId=", ", continuation=", sbO);
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
