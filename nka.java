package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nka extends j1 {
    public int c;
    public Object[] d;
    public boolean e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public nka(Object[] objArr, int i2, int i3, int i4) {
        super(i2, i3);
        this.c = i4;
        Object[] objArr2 = new Object[i4];
        this.d = objArr2;
        ?? r5 = i2 == i3 ? 1 : 0;
        this.e = r5;
        objArr2[0] = objArr;
        b(i2 - r5, 1);
    }

    public final Object a() {
        int i2 = this.a & 31;
        Object obj = this.d[this.c - 1];
        obj.getClass();
        return ((Object[]) obj)[i2];
    }

    public final void b(int i2, int i3) {
        int i4 = (this.c - i3) * 5;
        while (i3 < this.c) {
            Object[] objArr = this.d;
            Object obj = objArr[i3 - 1];
            obj.getClass();
            objArr[i3] = ((Object[]) obj)[mq5.J(i2, i4)];
            i4 -= 5;
            i3++;
        }
    }

    public final void c(int i2) {
        int i3 = 0;
        while (mq5.J(this.a, i3) == i2) {
            i3 += 5;
        }
        if (i3 > 0) {
            b(this.a, ((this.c - 1) - (i3 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            gha.e();
            return null;
        }
        Object objA = a();
        int i2 = this.a + 1;
        this.a = i2;
        if (i2 == this.b) {
            this.e = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            gha.e();
            return null;
        }
        this.a--;
        if (this.e) {
            this.e = false;
            return a();
        }
        c(31);
        return a();
    }
}
