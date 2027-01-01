package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kn1 implements g29, Mutex {
    public final g29 a;
    public final Mutex b;
    public CoroutineContext c;
    public Throwable d;

    public kn1(g29 g29Var) {
        a aVarA = rv.a();
        g29Var.getClass();
        this.a = g29Var;
        this.b = aVarA;
    }

    @Override // defpackage.g29
    public final n29 O(String str) {
        str.getClass();
        return this.a.O(str);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final Object a(Continuation continuation) {
        return this.b.a(continuation);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    public final void b(Object obj) {
        this.b.b(null);
    }

    public final void c(StringBuilder sb) {
        Iterable iterableB;
        if (this.c == null && this.d == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        CoroutineContext coroutineContext = this.c;
        if (coroutineContext != null) {
            sb.append("\t\tCoroutine: " + coroutineContext);
            sb.append('\n');
        }
        Throwable th = this.d;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            String strB = nd3.b(th);
            strB.getClass();
            jt5 jt5Var = new jt5(strB);
            if (jt5Var.hasNext()) {
                Object next = jt5Var.next();
                if (jt5Var.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (jt5Var.hasNext()) {
                        arrayList.add(jt5Var.next());
                    }
                    iterableB = arrayList;
                } else {
                    iterableB = kotlin.collections.a.b(next);
                }
            } else {
                iterableB = EmptyList.INSTANCE;
            }
            Iterator it = CollectionsKt.J(iterableB, 1).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.a.close();
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // defpackage.g29
    public final boolean u() {
        return this.a.u();
    }
}
