package androidx.datastore.preferences.protobuf;

import defpackage.gha;
import defpackage.wv0;
import defpackage.zv0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends wv0 {
    public final t a;
    public zv0 b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [zv0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public r(RopeByteString ropeByteString) {
        t tVar = new t(ropeByteString);
        this.a = tVar;
        this.b = tVar.hasNext() ? tVar.next().iterator() : 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [zv0] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.zv0
    public final byte nextByte() {
        zv0 zv0Var = this.b;
        if (zv0Var == null) {
            gha.e();
            return (byte) 0;
        }
        byte bNextByte = zv0Var.nextByte();
        if (!this.b.hasNext()) {
            t tVar = this.a;
            this.b = tVar.hasNext() ? tVar.next().iterator() : 0;
        }
        return bNextByte;
    }
}
