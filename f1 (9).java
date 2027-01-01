package com.google.common.collect;

import defpackage.q44;
import defpackage.te6;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1 {
    public static ArrayList a(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : b(iterable.iterator());
    }

    public static ArrayList b(Iterator it) {
        ArrayList arrayList = new ArrayList();
        te6.L(arrayList, it);
        return arrayList;
    }

    public static AbstractList c(List list, q44 q44Var) {
        return list instanceof RandomAccess ? new Lists$TransformingRandomAccessList(list, q44Var) : new Lists$TransformingSequentialList(list, q44Var);
    }
}
