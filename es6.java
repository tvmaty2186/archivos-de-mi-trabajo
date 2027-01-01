package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class es6 implements RandomAccess {
    public Object[] a;
    public bs6 b;
    public int c = 0;

    public es6(Object[] objArr) {
        this.a = objArr;
    }

    public final void a(int i2, Object obj) {
        g(this.c + 1);
        Object[] objArr = this.a;
        int i3 = this.c;
        if (i2 != i3) {
            lz.g(objArr, i2 + 1, objArr, i2, i3);
        }
        objArr[i2] = obj;
        this.c++;
    }

    public final void b(Object obj) {
        g(this.c + 1);
        Object[] objArr = this.a;
        int i2 = this.c;
        objArr[i2] = obj;
        this.c = i2 + 1;
    }

    public final void c(int i2, es6 es6Var) {
        if (es6Var.i()) {
            return;
        }
        g(this.c + es6Var.c);
        Object[] objArr = this.a;
        int i3 = this.c;
        if (i2 != i3) {
            lz.g(objArr, es6Var.c + i2, objArr, i2, i3);
        }
        lz.g(es6Var.a, i2, objArr, 0, es6Var.c);
        this.c += es6Var.c;
    }

    public final boolean d(int i2, Collection collection) {
        int i3 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        g(collection.size() + this.c);
        Object[] objArr = this.a;
        if (i2 != this.c) {
            lz.g(objArr, collection.size() + i2, objArr, i2, this.c);
        }
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            objArr[i3 + i2] = obj;
            i3 = i4;
        }
        this.c = collection.size() + this.c;
        return true;
    }

    public final void e() {
        Object[] objArr = this.a;
        int i2 = this.c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                this.c = 0;
                return;
            }
            objArr[i2] = null;
        }
    }

    public final boolean f(Object obj) {
        int i2 = this.c - 1;
        if (i2 >= 0) {
            for (int i3 = 0; !Intrinsics.b(this.a[i3], obj); i3++) {
                if (i3 != i2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void g(int i2) {
        Object[] objArr = this.a;
        if (objArr.length < i2) {
            this.a = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
        }
    }

    public final int h(Object obj) {
        int i2 = this.c;
        if (i2 <= 0) {
            return -1;
        }
        Object[] objArr = this.a;
        int i3 = 0;
        while (!Intrinsics.b(obj, objArr[i3])) {
            i3++;
            if (i3 >= i2) {
                return -1;
            }
        }
        return i3;
    }

    public final boolean i() {
        return this.c == 0;
    }

    public final boolean j() {
        return this.c != 0;
    }

    public final boolean k(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return false;
        }
        m(iH);
        return true;
    }

    public final void l(es6 es6Var) {
        int i2 = es6Var.c - 1;
        if (i2 < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            k(es6Var.a[i3]);
            if (i3 == i2) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final Object m(int i2) {
        Object[] objArr = this.a;
        Object obj = objArr[i2];
        int i3 = this.c;
        if (i2 != i3 - 1) {
            lz.g(objArr, i2, objArr, i2 + 1, i3);
        }
        int i4 = this.c - 1;
        this.c = i4;
        objArr[i4] = null;
        return obj;
    }
}
