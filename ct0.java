package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ct0 extends j1 {
    public final /* synthetic */ int c = 1;
    public final Object d;

    public ct0(Object[] objArr, int i2, int i3) {
        super(i2, i3);
        this.d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.c) {
            case 0:
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                Object[] objArr = (Object[]) this.d;
                int i2 = this.a;
                this.a = i2 + 1;
                return objArr[i2];
            default:
                if (hasNext()) {
                    this.a++;
                    return this.d;
                }
                gha.e();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.c) {
            case 0:
                if (!hasPrevious()) {
                    gha.e();
                    return null;
                }
                Object[] objArr = (Object[]) this.d;
                int i2 = this.a - 1;
                this.a = i2;
                return objArr[i2];
            default:
                if (hasPrevious()) {
                    this.a--;
                    return this.d;
                }
                gha.e();
                return null;
        }
    }

    public ct0(Object obj, int i2) {
        super(i2, 1);
        this.d = obj;
    }
}
