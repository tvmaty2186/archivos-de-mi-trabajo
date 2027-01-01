package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class pl0 extends sea {
    public final short c;
    public final short d;

    public pl0(sea seaVar, int i2, int i3) {
        super(seaVar);
        this.c = (short) i2;
        this.d = (short) i3;
    }

    @Override // defpackage.sea
    public final void a(tm0 tm0Var, byte[] bArr) {
        int i2 = 0;
        while (true) {
            short s = this.d;
            if (i2 >= s) {
                return;
            }
            if (i2 == 0 || (i2 == 31 && s <= 62)) {
                tm0Var.b(31, 5);
                if (s > 62) {
                    tm0Var.b(s - 31, 16);
                } else if (i2 == 0) {
                    tm0Var.b(Math.min((int) s, 31), 5);
                } else {
                    tm0Var.b(s - 31, 5);
                }
            }
            tm0Var.b(bArr[this.c + i2], 8);
            i2++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        short s = this.c;
        sb.append((int) s);
        sb.append("::");
        sb.append((s + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
