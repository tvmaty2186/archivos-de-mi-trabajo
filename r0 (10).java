package com.google.common.collect;

import defpackage.j2b;
import defpackage.l55;
import defpackage.qhc;
import defpackage.rv;
import defpackage.yu4;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class r0 {
    public AbstractMap a;

    public r0(int i2) {
        if (i2 > 0) {
            this.a = new LinkedHashMap(qhc.n(i2));
        }
    }

    public final void a(r0 r0Var) {
        AbstractMap abstractMap = r0Var.a;
        if (abstractMap != null) {
            for (Map.Entry entry : abstractMap.entrySet()) {
                Object key = entry.getKey();
                ImmutableCollection immutableCollectionB = ((yu4) entry.getValue()).b();
                if (key != null) {
                    Iterator<E> it = immutableCollectionB.iterator();
                    if (it.hasNext()) {
                        AbstractMap abstractMapCreate = this.a;
                        if (abstractMapCreate == null) {
                            abstractMapCreate = CompactHashMap.create();
                            this.a = abstractMapCreate;
                        }
                        yu4 yu4VarC = (yu4) abstractMapCreate.get(key);
                        if (yu4VarC == null) {
                            yu4VarC = c(b(immutableCollectionB));
                            AbstractMap abstractMapCreate2 = this.a;
                            if (abstractMapCreate2 == null) {
                                abstractMapCreate2 = CompactHashMap.create();
                                this.a = abstractMapCreate2;
                            }
                            abstractMapCreate2.put(key, yu4VarC);
                        }
                        while (it.hasNext()) {
                            Object next = it.next();
                            rv.j(key, next);
                            yu4VarC.a(next);
                        }
                    }
                } else {
                    j2b.o("null key in entry: null=".concat(l55.a0(immutableCollectionB)));
                }
            }
        }
    }

    public int b(Iterable iterable) {
        if (iterable instanceof Collection) {
            return Math.max(4, ((Collection) iterable).size());
        }
        return 4;
    }

    public yu4 c(int i2) {
        return ImmutableList.builderWithExpectedSize(i2);
    }

    public r0 d(Object obj, Object obj2) {
        rv.j(obj, obj2);
        AbstractMap abstractMapCreate = this.a;
        if (abstractMapCreate == null) {
            abstractMapCreate = CompactHashMap.create();
            this.a = abstractMapCreate;
        }
        yu4 yu4VarC = (yu4) abstractMapCreate.get(obj);
        if (yu4VarC == null) {
            yu4VarC = c(4);
            AbstractMap abstractMapCreate2 = this.a;
            if (abstractMapCreate2 == null) {
                abstractMapCreate2 = CompactHashMap.create();
                this.a = abstractMapCreate2;
            }
            abstractMapCreate2.put(obj, yu4VarC);
        }
        yu4VarC.a(obj2);
        return this;
    }

    public void e(Map.Entry entry) {
        d(entry.getKey(), entry.getValue());
    }
}
