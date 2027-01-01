package com.vungle.ads.internal.task;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class i implements com.vungle.ads.internal.executor.h {
    public abstract int a();

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        obj.getClass();
        if (!(obj instanceof i)) {
            return -1;
        }
        return Intrinsics.c(((i) obj).a(), a());
    }
}
