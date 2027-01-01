package defpackage;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lt5 implements Sequence {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ lt5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new kt5(this);
            default:
                return new jt5((CharSequence) this.b);
        }
    }
}
