package com.google.common.collect;

import defpackage.e3;
import defpackage.r76;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i2 extends e3 {
    public final /* synthetic */ int c;
    public final /* synthetic */ r76 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i2(r76 r76Var, int i2) {
        super(r76Var);
        this.c = i2;
        this.d = r76Var;
    }

    @Override // defpackage.e3, java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        int i2 = this.c;
        r76 r76Var = this.d;
        switch (i2) {
            case 0:
                return obj != null && ((j2) r76Var).d(com.google.common.base.e.c(com.google.common.base.e.d(obj), Maps$EntryFunction.VALUE));
            default:
                m2 m2Var = (m2) r76Var;
                Iterator it = m2Var.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Map) entry.getValue()).equals(obj)) {
                        StandardTable.access$1000(m2Var.d, entry.getKey());
                        return true;
                    }
                }
                break;
        }
    }

    @Override // defpackage.e3, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i2 = this.c;
        r76 r76Var = this.d;
        switch (i2) {
            case 0:
                return ((j2) r76Var).d(com.google.common.base.e.c(com.google.common.base.e.e(collection), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                StandardTable standardTable = ((m2) r76Var).d;
                ArrayList arrayListB = f1.b(standardTable.columnKeySet().iterator());
                int size = arrayListB.size();
                boolean z = false;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListB.get(i3);
                    i3++;
                    if (collection.contains(standardTable.column(obj))) {
                        StandardTable.access$1000(standardTable, obj);
                        z = true;
                    }
                }
                return z;
        }
    }

    @Override // defpackage.e3, java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i2 = this.c;
        r76 r76Var = this.d;
        switch (i2) {
            case 0:
                return ((j2) r76Var).d(com.google.common.base.e.c(com.google.common.base.e.g(com.google.common.base.e.e(collection)), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                StandardTable standardTable = ((m2) r76Var).d;
                ArrayList arrayListB = f1.b(standardTable.columnKeySet().iterator());
                int size = arrayListB.size();
                boolean z = false;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListB.get(i3);
                    i3++;
                    if (!collection.contains(standardTable.column(obj))) {
                        StandardTable.access$1000(standardTable, obj);
                        z = true;
                    }
                }
                return z;
        }
    }
}
