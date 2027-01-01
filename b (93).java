package androidx.datastore.preferences.protobuf;

import defpackage.j2b;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final j a;
    public final byte[] b;

    public b(int i2) {
        byte[] bArr = new byte[i2];
        this.b = bArr;
        Logger logger = l.b;
        this.a = new j(bArr, i2);
    }

    public final ByteString a() {
        if (this.a.E() == 0) {
            return new ByteString.LiteralByteString(this.b);
        }
        j2b.h("Did not write as much data as expected.");
        return null;
    }

    public final j b() {
        return this.a;
    }
}
