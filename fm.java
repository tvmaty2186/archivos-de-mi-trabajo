package defpackage;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fm implements ll5 {
    public final int b;
    public final ll5 c;

    public fm(int i2, ll5 ll5Var) {
        this.b = i2;
        this.c = ll5Var;
    }

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        if (!(obj instanceof fm)) {
            return false;
        }
        fm fmVar = (fm) obj;
        return this.b == fmVar.b && this.c.equals(fmVar.c);
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return hya.Q(this.b, this.c);
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }
}
