package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gi0 extends j42 {
    public long j;
    public int k;
    public int l;

    @Override // defpackage.j42
    public final void g() {
        super.g();
        this.k = 0;
    }

    public final boolean k(j42 j42Var) {
        ByteBuffer byteBuffer;
        bxb.h(!j42Var.e(1073741824));
        bxb.h(!j42Var.e(268435456));
        bxb.h(!j42Var.e(4));
        if (l()) {
            if (this.k >= this.l) {
                return false;
            }
            ByteBuffer byteBuffer2 = j42Var.e;
            if (byteBuffer2 != null && (byteBuffer = this.e) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i2 = this.k;
        this.k = i2 + 1;
        if (i2 == 0) {
            this.g = j42Var.g;
            if (j42Var.e(1)) {
                this.b = 1;
            }
        }
        ByteBuffer byteBuffer3 = j42Var.e;
        if (byteBuffer3 != null) {
            i(byteBuffer3.remaining());
            this.e.put(byteBuffer3);
        }
        this.j = j42Var.g;
        return true;
    }

    public final boolean l() {
        return this.k > 0;
    }
}
