package com.google.protobuf;

import defpackage.awa;
import defpackage.xva;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends f1 {
    @Override // com.google.protobuf.f1
    public final void a(long j, Object obj) {
        ((Internal.ProtobufList) awa.c.k(j, obj)).makeImmutable();
    }

    @Override // com.google.protobuf.f1
    public final void b(Object obj, long j, Object obj2) {
        xva xvaVar = awa.c;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) xvaVar.k(j, obj);
        Internal.ProtobufList protobufList = (Internal.ProtobufList) xvaVar.k(j, obj2);
        int size = protobufListMutableCopyWithCapacity2.size();
        int size2 = protobufList.size();
        if (size > 0 && size2 > 0) {
            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size2 + size);
            }
            protobufListMutableCopyWithCapacity2.addAll(protobufList);
        }
        if (size > 0) {
            protobufList = protobufListMutableCopyWithCapacity2;
        }
        awa.q(obj, j, protobufList);
    }

    @Override // com.google.protobuf.f1
    public final List c(long j, Object obj) {
        Internal.ProtobufList protobufList = (Internal.ProtobufList) awa.c.k(j, obj);
        if (protobufList.isModifiable()) {
            return protobufList;
        }
        int size = protobufList.size();
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
        awa.q(obj, j, protobufListMutableCopyWithCapacity2);
        return protobufListMutableCopyWithCapacity2;
    }
}
