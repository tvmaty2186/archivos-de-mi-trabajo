package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e05 extends a05 {
    public final int a;
    public final int b;
    public boolean c;
    public int d;

    public e05(int i2, int i3, int i4) {
        this.a = i4;
        this.b = i3;
        boolean z = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z = true;
        }
        this.c = z;
        this.d = z ? i2 : i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // defpackage.a05
    public final int nextInt() {
        int i2 = this.d;
        if (i2 != this.b) {
            this.d = this.a + i2;
            return i2;
        }
        if (this.c) {
            this.c = false;
            return i2;
        }
        gha.e();
        return 0;
    }
}
