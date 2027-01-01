package com.explorestack.protobuf;

import defpackage.gha;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u4 extends ByteString.AbstractByteIterator {
    public final w4 a;
    public ByteString.ByteIterator b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.explorestack.protobuf.ByteString$ByteIterator] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public u4(RopeByteString ropeByteString) {
        w4 w4Var = new w4(ropeByteString);
        this.a = w4Var;
        this.b = w4Var.hasNext() ? w4Var.next().iterator2() : 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.explorestack.protobuf.ByteString$ByteIterator] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.explorestack.protobuf.ByteString.ByteIterator
    public final byte nextByte() {
        ByteString.ByteIterator byteIterator = this.b;
        if (byteIterator == null) {
            gha.e();
            return (byte) 0;
        }
        byte bNextByte = byteIterator.nextByte();
        if (!this.b.hasNext()) {
            w4 w4Var = this.a;
            this.b = w4Var.hasNext() ? w4Var.next().iterator2() : 0;
        }
        return bNextByte;
    }
}
