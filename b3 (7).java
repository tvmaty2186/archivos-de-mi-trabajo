package com.explorestack.protobuf;

import defpackage.zva;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b3 extends b {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void b(Class cls) {
        ConcurrentHashMap concurrentHashMap = a;
        if (concurrentHashMap.get(cls) != null) {
            throw new ClassCastException();
        }
        try {
            Class.forName(cls.getName(), true, cls.getClassLoader());
            if (concurrentHashMap.get(cls) != null) {
                throw new ClassCastException();
            }
            zva.b(cls).getClass();
            throw new ClassCastException();
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Class initialization cannot fail.", e);
        }
    }
}
