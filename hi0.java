package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hi0 extends k42 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2941i;
    public int j;
    public int k;

    @Override // defpackage.k42
    public final void g() {
        super.g();
        this.j = 0;
    }

    public final boolean k(k42 k42Var) {
        ByteBuffer byteBuffer;
        jna.d(!k42Var.e(1073741824));
        jna.d(!k42Var.e(268435456));
        jna.d(!k42Var.e(4));
        int i2 = this.j;
        if (i2 > 0) {
            if (i2 >= this.k || k42Var.e(Integer.MIN_VALUE) != e(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = k42Var.d;
            if (byteBuffer2 != null && (byteBuffer = this.d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i3 = this.j;
        this.j = i3 + 1;
        if (i3 == 0) {
            this.f = k42Var.f;
            if (k42Var.e(1)) {
                this.b = 1;
            }
        }
        if (k42Var.e(Integer.MIN_VALUE)) {
            this.b = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = k42Var.d;
        if (byteBuffer3 != null) {
            i(byteBuffer3.remaining());
            this.d.put(byteBuffer3);
        }
        this.f2941i = k42Var.f;
        return true;
    }
}
