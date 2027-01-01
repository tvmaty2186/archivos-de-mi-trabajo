package defpackage;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.b;
import com.facebook.g0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qp7 extends j1 {
    public final b c;
    public int d;
    public nka e;
    public int f;

    public qp7(b bVar, int i2) {
        super(i2, bVar.size());
        this.c = bVar;
        this.d = bVar.l();
        this.f = -1;
        b();
    }

    public final void a() {
        if (this.d == this.c.l()) {
            return;
        }
        cp.m();
    }

    @Override // defpackage.j1, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.a;
        b bVar = this.c;
        bVar.add(i2, obj);
        this.a++;
        this.b = bVar.size();
        this.d = bVar.l();
        this.f = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        b bVar = this.c;
        Object[] objArr = bVar.f;
        if (objArr == null) {
            this.e = null;
            return;
        }
        int size = (bVar.size() - 1) & (-32);
        int i2 = this.a;
        if (i2 > size) {
            i2 = size;
        }
        int i3 = (bVar.d / 5) + 1;
        nka nkaVar = this.e;
        if (nkaVar == null) {
            this.e = new nka(objArr, i2, size, i3);
            return;
        }
        nkaVar.a = i2;
        nkaVar.b = size;
        nkaVar.c = i3;
        if (nkaVar.d.length < i3) {
            nkaVar.d = new Object[i3];
        }
        nkaVar.d[0] = objArr;
        ?? r0 = i2 == size ? 1 : 0;
        nkaVar.e = r0;
        nkaVar.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            gha.e();
            return null;
        }
        int i2 = this.a;
        this.f = i2;
        nka nkaVar = this.e;
        b bVar = this.c;
        if (nkaVar == null) {
            Object[] objArr = bVar.g;
            this.a = i2 + 1;
            return objArr[i2];
        }
        if (nkaVar.hasNext()) {
            this.a++;
            return nkaVar.next();
        }
        Object[] objArr2 = bVar.g;
        int i3 = this.a;
        this.a = i3 + 1;
        return objArr2[i3 - nkaVar.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            gha.e();
            return null;
        }
        int i2 = this.a;
        this.f = i2 - 1;
        nka nkaVar = this.e;
        b bVar = this.c;
        if (nkaVar == null) {
            Object[] objArr = bVar.g;
            int i3 = i2 - 1;
            this.a = i3;
            return objArr[i3];
        }
        int i4 = nkaVar.b;
        if (i2 <= i4) {
            this.a = i2 - 1;
            return nkaVar.previous();
        }
        Object[] objArr2 = bVar.g;
        int i5 = i2 - 1;
        this.a = i5;
        return objArr2[i5 - i4];
    }

    @Override // defpackage.j1, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f;
        if (i2 == -1) {
            g0.e();
            return;
        }
        b bVar = this.c;
        bVar.remove(i2);
        int i3 = this.f;
        if (i3 < this.a) {
            this.a = i3;
        }
        this.b = bVar.size();
        this.d = bVar.l();
        this.f = -1;
        b();
    }

    @Override // defpackage.j1, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f;
        if (i2 == -1) {
            g0.e();
            return;
        }
        b bVar = this.c;
        bVar.set(i2, obj);
        this.d = bVar.l();
        b();
    }
}
