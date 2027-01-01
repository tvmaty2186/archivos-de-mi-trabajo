package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fv0 implements u12, dh7 {
    public final ByteBuffer a;

    public fv0() {
        this.a = ByteBuffer.allocate(4);
    }

    @Override // defpackage.dh7
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.a) {
            this.a.position(0);
            messageDigest.update(this.a.putInt(num.intValue()).array());
        }
    }

    @Override // defpackage.u12
    public Object d() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position(0);
        return byteBuffer;
    }

    public fv0(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }

    @Override // defpackage.u12
    public void b() {
    }
}
