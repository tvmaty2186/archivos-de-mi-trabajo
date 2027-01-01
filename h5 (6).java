package com.explorestack.protobuf;

import defpackage.cn8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h5 {
    public final boolean a(Object obj, cn8 cn8Var) throws InvalidProtocolBufferException {
        int tag = cn8Var.getTag();
        int i2 = tag >>> 3;
        int i3 = tag & 7;
        if (i3 == 0) {
            ((l5) obj).b(i2 << 3, Long.valueOf(cn8Var.u()));
            return true;
        }
        if (i3 == 1) {
            ((l5) obj).b((i2 << 3) | 1, Long.valueOf(cn8Var.v()));
            return true;
        }
        if (i3 == 2) {
            ((l5) obj).b((i2 << 3) | 2, cn8Var.h());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            ((l5) obj).b(5 | (i2 << 3), Integer.valueOf(cn8Var.G()));
            return true;
        }
        l5 l5VarA = l5.a();
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (cn8Var.o() != Integer.MAX_VALUE && a(l5VarA, cn8Var)) {
        }
        if (i5 != cn8Var.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        l5VarA.d = false;
        ((l5) obj).b(i4 | 3, l5VarA);
        return true;
    }
}
