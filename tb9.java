package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class tb9 extends sb9 {
    public static rn1 c(Iterator it) {
        it.getClass();
        return new rn1(new nz(it, 3));
    }

    public static Sequence d(Object obj, Function1 function1) {
        function1.getClass();
        return obj == null ? m83.a : new y64(new u58(obj, 18), function1);
    }
}
