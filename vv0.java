package defpackage;

import androidx.datastore.preferences.protobuf.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vv0 extends wv0 {
    public int a = 0;
    public final int b;
    public final /* synthetic */ ByteString c;

    public vv0(ByteString byteString) {
        this.c = byteString;
        this.b = byteString.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b;
    }

    @Override // defpackage.zv0
    public final byte nextByte() {
        int i2 = this.a;
        if (i2 < this.b) {
            this.a = i2 + 1;
            return this.c.internalByteAt(i2);
        }
        gha.e();
        return (byte) 0;
    }
}
