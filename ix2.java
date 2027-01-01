package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ix2 extends a1 {
    public final Iterator c;
    public final HashSet d;

    public ix2(Iterator it, it8 it8Var) {
        it.getClass();
        this.c = it;
        this.d = new HashSet();
    }

    @Override // defpackage.a1
    public final void a() {
        Object next;
        do {
            Iterator it = this.c;
            if (!it.hasNext()) {
                this.a = 2;
                return;
            }
            next = it.next();
        } while (!this.d.add(next));
        this.b = next;
        this.a = 1;
    }
}
