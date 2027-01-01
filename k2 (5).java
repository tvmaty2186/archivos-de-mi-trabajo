package com.google.protobuf;

import defpackage.bn8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2 {
    public abstract UnknownFieldSetLite a(Object obj);

    public final boolean b(Object obj, bn8 bn8Var, int i2) throws InvalidProtocolBufferException {
        s sVar = (s) bn8Var;
        int iC = sVar.c();
        int tagFieldNumber = WireFormat.getTagFieldNumber(iC);
        int tagWireType = WireFormat.getTagWireType(iC);
        if (tagWireType == 0) {
            ((UnknownFieldSetLite) obj).storeField(WireFormat.makeTag(tagFieldNumber, 0), Long.valueOf(sVar.z()));
            return true;
        }
        if (tagWireType == 1) {
            ((UnknownFieldSetLite) obj).storeField(WireFormat.makeTag(tagFieldNumber, 1), Long.valueOf(sVar.s()));
            return true;
        }
        if (tagWireType == 2) {
            ((UnknownFieldSetLite) obj).storeField(WireFormat.makeTag(tagFieldNumber, 2), sVar.j());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            ((UnknownFieldSetLite) obj).storeField(WireFormat.makeTag(tagFieldNumber, 5), Integer.valueOf(sVar.q()));
            return true;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        int i3 = i2 + 1;
        if (i3 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        while (sVar.b() != Integer.MAX_VALUE && b(unknownFieldSetLiteNewInstance, sVar, i3)) {
        }
        if (iMakeTag != sVar.c()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        unknownFieldSetLiteNewInstance.makeImmutable();
        ((UnknownFieldSetLite) obj).storeField(WireFormat.makeTag(tagFieldNumber, 3), unknownFieldSetLiteNewInstance);
        return true;
    }

    public abstract void c(Object obj, Object obj2);
}
