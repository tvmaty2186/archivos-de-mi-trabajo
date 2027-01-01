package com.google.protobuf;

import defpackage.gha;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends k {
    public final x1 a;
    public ByteString.ByteIterator b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.protobuf.ByteString$ByteIterator] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public v1(RopeByteString ropeByteString) {
        x1 x1Var = new x1(ropeByteString);
        this.a = x1Var;
        this.b = x1Var.hasNext() ? x1Var.next().iterator2() : 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.protobuf.ByteString$ByteIterator] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // com.google.protobuf.ByteString.ByteIterator
    public final byte nextByte() {
        ByteString.ByteIterator byteIterator = this.b;
        if (byteIterator == null) {
            gha.e();
            return (byte) 0;
        }
        byte bNextByte = byteIterator.nextByte();
        if (!this.b.hasNext()) {
            x1 x1Var = this.a;
            this.b = x1Var.hasNext() ? x1Var.next().iterator2() : 0;
        }
        return bNextByte;
    }
}
