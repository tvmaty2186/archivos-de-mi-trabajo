package defpackage;

import com.google.common.collect.ImmutableCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xu4 extends yu4 {
    public Object[] a;
    public int b;
    public boolean c;

    public xu4(int i2) {
        rv.k(i2, "initialCapacity");
        this.a = new Object[i2];
        this.b = 0;
    }

    public final void d(Object obj) {
        obj.getClass();
        g(1);
        Object[] objArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        objArr[i2] = obj;
    }

    public final void e(int i2, Object[] objArr) {
        xz8.n(i2, objArr);
        g(i2);
        System.arraycopy(objArr, 0, this.a, this.b, i2);
        this.b += i2;
    }

    public final void f(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            g(collection.size());
            if (collection instanceof ImmutableCollection) {
                this.b = ((ImmutableCollection) collection).copyIntoArray(this.a, this.b);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public final void g(int i2) {
        Object[] objArr = this.a;
        int iC = yu4.c(objArr.length, this.b + i2);
        if (iC > objArr.length || this.c) {
            this.a = Arrays.copyOf(this.a, iC);
            this.c = false;
        }
    }
}
