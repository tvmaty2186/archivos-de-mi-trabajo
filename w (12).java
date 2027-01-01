package androidx.datastore.preferences.protobuf;

import defpackage.yb1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public abstract x a(Object obj);

    public final boolean b(int i2, i iVar, Object obj) throws InvalidProtocolBufferException {
        int i3 = iVar.b;
        yb1 yb1Var = iVar.a;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            iVar.w(0);
            ((x) obj).d(i4 << 3, Long.valueOf(yb1Var.q()));
            return true;
        }
        if (i5 == 1) {
            iVar.w(1);
            ((x) obj).d((i4 << 3) | 1, Long.valueOf(yb1Var.n()));
            return true;
        }
        if (i5 == 2) {
            ((x) obj).d((i4 << 3) | 2, iVar.e());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            iVar.w(5);
            ((x) obj).d(5 | (i4 << 3), Integer.valueOf(yb1Var.m()));
            return true;
        }
        x xVarC = x.c();
        int i6 = i4 << 3;
        int i7 = i6 | 4;
        int i8 = i2 + 1;
        if (i8 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        while (iVar.a() != Integer.MAX_VALUE && b(i8, iVar, xVarC)) {
        }
        if (i7 != iVar.b) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        if (xVarC.e) {
            xVarC.e = false;
        }
        ((x) obj).d(i6 | 3, xVarC);
        return true;
    }
}
