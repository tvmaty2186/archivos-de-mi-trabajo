package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class x64 implements Iterator, bl5 {
    public Object a;
    public int b = -2;
    public final /* synthetic */ y64 c;

    public x64(y64 y64Var) {
        this.c = y64Var;
    }

    public final void a() {
        Object objInvoke;
        int i2 = this.b;
        y64 y64Var = this.c;
        if (i2 == -2) {
            objInvoke = y64Var.a.invoke();
        } else {
            Function1 function1 = y64Var.b;
            Object obj = this.a;
            obj.getClass();
            objInvoke = function1.invoke(obj);
        }
        this.a = objInvoke;
        this.b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < 0) {
            a();
        }
        return this.b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b < 0) {
            a();
        }
        if (this.b == 0) {
            gha.e();
            return null;
        }
        Object obj = this.a;
        obj.getClass();
        this.b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
