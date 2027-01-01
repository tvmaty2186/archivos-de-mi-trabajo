package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ska extends qka {
    public final l1 d;

    public ska(l1 l1Var) {
        this.d = l1Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.c;
        this.c = i2 + 2;
        Object[] objArr = this.a;
        return new pr6(this.d, objArr[i2], objArr[i2 + 1]);
    }
}
