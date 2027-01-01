package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wl9 extends sea {
    public final short c;
    public final short d;

    public wl9(sea seaVar, int i2, int i3) {
        super(seaVar);
        this.c = (short) i2;
        this.d = (short) i3;
    }

    @Override // defpackage.sea
    public final void a(tm0 tm0Var, byte[] bArr) {
        tm0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
