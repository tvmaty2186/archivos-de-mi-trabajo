package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ep7 implements Iterator, bl5 {
    public final qka[] a;
    public int b;
    public boolean c = true;

    public ep7(pka pkaVar, qka[] qkaVarArr) {
        this.a = qkaVarArr;
        qkaVarArr[0].a(pkaVar.d, Integer.bitCount(pkaVar.a) * 2, 0);
        this.b = 0;
        a();
    }

    public final void a() {
        int i2 = this.b;
        qka[] qkaVarArr = this.a;
        qka qkaVar = qkaVarArr[i2];
        if (qkaVar.c < qkaVar.b) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1) {
                qka qkaVar2 = qkaVarArr[i2];
                int i3 = qkaVar2.c;
                Object[] objArr = qkaVar2.a;
                if (i3 < objArr.length) {
                    int length = objArr.length;
                    qkaVar2.c = i3 + 1;
                    iB = b(i2);
                }
            }
            if (iB != -1) {
                this.b = iB;
                return;
            }
            if (i2 > 0) {
                qka qkaVar3 = qkaVarArr[i2 - 1];
                int i4 = qkaVar3.c;
                int length2 = qkaVar3.a.length;
                qkaVar3.c = i4 + 1;
            }
            qkaVarArr[i2].a(pka.e.d, 0, 0);
            i2--;
        }
        this.c = false;
    }

    public final int b(int i2) {
        qka[] qkaVarArr = this.a;
        qka qkaVar = qkaVarArr[i2];
        int i3 = qkaVar.c;
        if (i3 < qkaVar.b) {
            return i2;
        }
        Object[] objArr = qkaVar.a;
        if (i3 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i3];
        obj.getClass();
        pka pkaVar = (pka) obj;
        if (i2 == 6) {
            qka qkaVar2 = qkaVarArr[i2 + 1];
            Object[] objArr2 = pkaVar.d;
            qkaVar2.a(objArr2, objArr2.length, 0);
        } else {
            qkaVarArr[i2 + 1].a(pkaVar.d, Integer.bitCount(pkaVar.a) * 2, 0);
        }
        return b(i2 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.c) {
            gha.e();
            return null;
        }
        Object next = this.a[this.b].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
