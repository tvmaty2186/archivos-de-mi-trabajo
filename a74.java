package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a74 implements Iterator {
    public boolean a;
    public final m12 b;
    public final Iterator c;

    public a74(c74 c74Var, oy oyVar) {
        this.b = new m12((n12) oyVar.b);
        this.c = c74Var.unknownFields.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext() || this.c.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.a) {
            m12 m12Var = this.b;
            if (m12Var.hasNext()) {
                return (Map.Entry) m12Var.next();
            }
            this.a = true;
        }
        return (Map.Entry) this.c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.a) {
            this.c.remove();
        }
        this.b.remove();
    }
}
