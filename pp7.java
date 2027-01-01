package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pp7 extends j1 {
    public final Object[] c;
    public final nka d;

    public pp7(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        super(i2, i3);
        this.c = objArr2;
        int i5 = (i3 - 1) & (-32);
        this.d = new nka(objArr, i2 > i5 ? i5 : i2, i5, i4);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        nka nkaVar = this.d;
        if (nkaVar.hasNext()) {
            this.a++;
            return nkaVar.next();
        }
        int i2 = this.a;
        this.a = i2 + 1;
        return this.c[i2 - nkaVar.b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            gha.e();
            return null;
        }
        int i2 = this.a;
        nka nkaVar = this.d;
        int i3 = nkaVar.b;
        if (i2 <= i3) {
            this.a = i2 - 1;
            return nkaVar.previous();
        }
        int i4 = i2 - 1;
        this.a = i4;
        return this.c[i4 - i3];
    }
}
