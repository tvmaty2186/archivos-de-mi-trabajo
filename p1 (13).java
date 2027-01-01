package com.explorestack.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class p1 extends defpackage.g2 {
    public final /* synthetic */ r1 a;

    public p1(r1 r1Var) {
        this.a = r1Var;
    }

    @Override // defpackage.il7
    public final Object parsePartialFrom(j jVar, a2 a2Var) throws InvalidProtocolBufferException {
        q1 q1Var = new q1(this.a.a);
        try {
            q1Var.mergeFrom(jVar, a2Var);
            return q1Var.buildPartial();
        } catch (InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(q1Var.buildPartial());
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(q1Var.buildPartial());
        }
    }
}
