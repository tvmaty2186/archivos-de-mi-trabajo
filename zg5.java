package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zg5 extends cva {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public zg5(vg5 vg5Var, Comparator comparator) {
        this.b = new PriorityQueue(2, new vv4(comparator, 1));
        Iterator it = vg5Var.iterator();
        while (true) {
            yia yiaVar = (yia) it;
            if (!yiaVar.a.hasNext()) {
                return;
            }
            Iterator it2 = (Iterator) yiaVar.next();
            if (it2.hasNext()) {
                ((PriorityQueue) this.b).add(te6.u0(it2));
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Iterator) obj).hasNext();
            default:
                return !((PriorityQueue) obj).isEmpty();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Iterator) obj).next();
            default:
                PriorityQueue priorityQueue = (PriorityQueue) obj;
                dh5 dh5Var = (dh5) priorityQueue.remove();
                Object next = dh5Var.next();
                if (dh5Var.hasNext()) {
                    priorityQueue.add(dh5Var);
                }
                return next;
        }
    }

    public zg5(Iterator it) {
        this.b = it;
    }
}
