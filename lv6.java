package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lv6 {
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public mv6 b;

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f A[LOOP:0: B:6:0x000d->B:26:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0027 A[EDGE_INSN: B:29:0x0027->B:14:0x0027 BREAK  A[LOOP:0: B:6:0x000d->B:26:0x004f], SYNTHETIC] */
    public final void a(long j, wv6 wv6Var) {
        mv6 mv6Var;
        ArrayList arrayList = null;
        if (!b()) {
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                mv6 mv6Var2 = this.b;
                if (mv6Var2 != null) {
                    if (mv6Var2.a <= j) {
                        arrayList2.add(mv6Var2);
                        this.b = null;
                        mv6Var = (mv6) this.a.poll();
                        if (mv6Var != null) {
                            break;
                            break;
                        } else {
                            if (mv6Var.a > j) {
                                this.b = mv6Var;
                                break;
                            }
                            arrayList2.add(mv6Var);
                        }
                    } else {
                        break;
                    }
                } else {
                    mv6Var = (mv6) this.a.poll();
                    if (mv6Var != null) {
                        break;
                    }
                    if (mv6Var.a > j) {
                        this.b = mv6Var;
                        break;
                    }
                    arrayList2.add(mv6Var);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mv6 mv6Var3 = (mv6) obj;
                if (wv6Var == null) {
                    j2b.h("Required value was null.");
                    return;
                }
                mv6Var3.a(wv6Var);
            }
        }
    }

    public final boolean b() {
        return this.a.isEmpty() && this.b == null;
    }
}
