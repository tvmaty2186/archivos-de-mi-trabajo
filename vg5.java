package defpackage;

import com.google.common.collect.a1;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vg5 extends ft3 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Iterable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vg5(Iterable iterable, Object obj, int i2) {
        this.b = i2;
        this.c = iterable;
        this.d = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.b;
        Object obj = this.d;
        Iterable iterable = this.c;
        switch (i2) {
            case 0:
                Iterator it = iterable.iterator();
                k48 k48Var = (k48) obj;
                it.getClass();
                k48Var.getClass();
                return new a1(it, k48Var);
            default:
                return new ah5(iterable.iterator(), (q44) obj);
        }
    }
}
