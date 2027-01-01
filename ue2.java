package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ue2 implements Sequence {
    public final CharSequence a;
    public final int b;
    public final Function2 c;

    public ue2(CharSequence charSequence, int i2, Function2 function2) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i2;
        this.c = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new te2(this);
    }
}
