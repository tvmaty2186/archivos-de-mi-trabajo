package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ye7 extends ve implements am6 {
    public final Function1 c;
    public long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye7(Function1 function1, Function1 function2) {
        super(function2);
        function2.getClass();
        this.c = function1;
        this.d = w34.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye7)) {
            return false;
        }
        return Intrinsics.b(this.c, ((ye7) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
