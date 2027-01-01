package com.google.protobuf;

import defpackage.awa;
import defpackage.n68;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d1 extends f1 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(int i2, long j, Object obj) {
        List listMutableCopyWithCapacity2;
        List list = (List) awa.c.k(j, obj);
        if (list.isEmpty()) {
            if (list instanceof LazyStringList) {
                listMutableCopyWithCapacity2 = new LazyStringArrayList(i2);
            } else {
                listMutableCopyWithCapacity2 = ((list instanceof n68) && (list instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) list).mutableCopyWithCapacity2(i2) : new ArrayList(i2);
            }
            awa.q(obj, j, listMutableCopyWithCapacity2);
            return listMutableCopyWithCapacity2;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i2);
            arrayList.addAll(list);
            awa.q(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof UnmodifiableLazyStringList) {
            LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(list.size() + i2);
            lazyStringArrayList.addAll((UnmodifiableLazyStringList) list);
            awa.q(obj, j, lazyStringArrayList);
            return lazyStringArrayList;
        }
        if ((list instanceof n68) && (list instanceof Internal.ProtobufList)) {
            Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
            if (!protobufList.isModifiable()) {
                Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(list.size() + i2);
                awa.q(obj, j, protobufListMutableCopyWithCapacity2);
                return protobufListMutableCopyWithCapacity2;
            }
        }
        return list;
    }

    @Override // com.google.protobuf.f1
    public final void a(long j, Object obj) {
        Object objUnmodifiableList;
        List list = (List) awa.c.k(j, obj);
        if (list instanceof LazyStringList) {
            objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof n68) && (list instanceof Internal.ProtobufList)) {
                Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                if (protobufList.isModifiable()) {
                    protobufList.makeImmutable();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        awa.q(obj, j, objUnmodifiableList);
    }

    @Override // com.google.protobuf.f1
    public final void b(Object obj, long j, Object obj2) {
        List list = (List) awa.c.k(j, obj2);
        List listD = d(list.size(), j, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        awa.q(obj, j, list);
    }

    @Override // com.google.protobuf.f1
    public final List c(long j, Object obj) {
        return d(10, j, obj);
    }
}
