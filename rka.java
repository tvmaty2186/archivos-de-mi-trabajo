package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rka extends qka {
    public final /* synthetic */ int d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.d) {
            case 0:
                int i2 = this.c;
                this.c = i2 + 2;
                Object[] objArr = this.a;
                return new t56(objArr[i2], objArr[i2 + 1]);
            case 1:
                int i3 = this.c;
                this.c = i3 + 2;
                return this.a[i3];
            default:
                int i4 = this.c;
                this.c = i4 + 2;
                return this.a[i4 + 1];
        }
    }
}
