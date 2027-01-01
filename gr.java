package defpackage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gr {
    public final File a;
    public final long b;
    public final long c;

    public gr(File file, long j, long j2) {
        file.getClass();
        this.a = file;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr)) {
            return false;
        }
        gr grVar = (gr) obj;
        return Intrinsics.b(this.a, grVar.a) && this.b == grVar.b && this.c == grVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + y02.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(file=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", modified=");
        return js1.j(sb, this.c, ')');
    }
}
