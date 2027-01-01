package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jpa implements Comparable {

    @NotNull
    public static final ipa b = new ipa(null);
    public final long a;

    public /* synthetic */ jpa(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.d(this.a ^ Long.MIN_VALUE, ((jpa) obj).a ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jpa) {
            return this.a == ((jpa) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        if (j >= 0) {
            String string = Long.toString(j, CharsKt.checkRadix(10));
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        String string2 = Long.toString(j2, CharsKt.checkRadix(10));
        string2.getClass();
        String string3 = Long.toString(j3, CharsKt.checkRadix(10));
        string3.getClass();
        return string2.concat(string3);
    }
}
