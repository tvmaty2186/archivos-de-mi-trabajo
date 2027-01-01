package kotlin.ranges;

import defpackage.bl5;
import defpackage.d05;
import defpackage.e05;
import defpackage.ki1;
import defpackage.zg0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, bl5 {

    @NotNull
    public static final d05 d = new d05(null);
    public final int a;
    public final int b;
    public final int c;

    public a(int i2, int i3, int i4) {
        if (i4 == 0) {
            zg0.p("Step must be non-zero.");
            throw null;
        }
        if (i4 == Integer.MIN_VALUE) {
            zg0.p("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.a = i2;
        this.b = ki1.t(i2, i3, i4);
        this.c = i4;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final e05 iterator() {
        return new e05(this.a, this.b, this.c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (isEmpty() && ((a) obj).isEmpty()) {
            return true;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.a;
        if (i3 > 0) {
            return i4 > i2;
        }
        return i4 < i2;
    }

    public String toString() {
        StringBuilder sb;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.a;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append("..");
            sb.append(i2);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i4);
            sb.append(" downTo ");
            sb.append(i2);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
