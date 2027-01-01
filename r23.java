package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class r23 implements Iterator, bl5 {
    public final /* synthetic */ int a;
    public final Iterator b;
    public int c;
    public Object d;
    public final /* synthetic */ Sequence e;

    public r23(jx2 jx2Var) {
        this.a = 0;
        this.e = jx2Var;
        this.b = ((lt5) jx2Var.b).iterator();
        this.c = -1;
    }

    public void a() {
        Iterator it = this.b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((Function1) ((jx2) this.e).c).invoke(next)).booleanValue()) {
                this.c = 1;
                this.d = next;
                return;
            }
        }
        this.c = 0;
    }

    public void b() {
        Object next;
        do {
            Iterator it = this.b;
            if (!it.hasNext()) {
                this.c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((Function1) ((jx2) this.e).c).invoke(next)).booleanValue());
        this.d = next;
        this.c = 1;
    }

    public boolean c() {
        Iterator it;
        Iterator it2 = (Iterator) this.d;
        if (it2 != null && it2.hasNext()) {
            this.c = 1;
            return true;
        }
        do {
            Iterator it3 = this.b;
            if (!it3.hasNext()) {
                this.c = 2;
                this.d = null;
                return false;
            }
            Object next = it3.next();
            aq3 aq3Var = (aq3) this.e;
            it = (Iterator) aq3Var.c.invoke(aq3Var.b.invoke(next));
        } while (!it.hasNext());
        this.d = it;
        this.c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.c == -1) {
                    b();
                }
                return this.c == 1 || this.b.hasNext();
            case 1:
                int i2 = this.c;
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    return false;
                }
                return c();
            default:
                if (this.c == -1) {
                    a();
                }
                return this.c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                if (this.c == -1) {
                    b();
                }
                if (this.c != 1) {
                    return this.b.next();
                }
                Object obj = this.d;
                this.d = null;
                this.c = 0;
                return obj;
            case 1:
                int i2 = this.c;
                if (i2 == 2) {
                    gha.e();
                    return null;
                }
                if (i2 == 0 && !c()) {
                    gha.e();
                    return null;
                }
                this.c = 0;
                Iterator it = (Iterator) this.d;
                it.getClass();
                return it.next();
            default:
                if (this.c == -1) {
                    a();
                }
                if (this.c == 0) {
                    gha.e();
                    return null;
                }
                Object obj2 = this.d;
                this.d = null;
                this.c = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r23(jx2 jx2Var, byte b) {
        this.a = 2;
        this.e = jx2Var;
        this.b = jx2Var.b.iterator();
        this.c = -1;
    }

    public r23(aq3 aq3Var) {
        this.a = 1;
        this.e = aq3Var;
        this.b = aq3Var.a.iterator();
    }
}
