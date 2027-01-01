package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class nz implements Sequence {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nz(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return mq5.M((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return rb9.a((Function2) obj);
            default:
                return (Iterator) obj;
        }
    }
}
