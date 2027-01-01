package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class aq3 implements Sequence {
    public final Sequence a;
    public final Function1 b;
    public final Function1 c;

    public aq3(Sequence sequence, Function1 function1, Function1 function2) {
        sequence.getClass();
        function1.getClass();
        function2.getClass();
        this.a = sequence;
        this.b = function1;
        this.c = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new r23(this);
    }
}
