package com.google.common.hash;

import defpackage.f06;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class LongAddables$PureJavaLongAddable extends AtomicLong implements f06 {
    private LongAddables$PureJavaLongAddable() {
    }

    @Override // defpackage.f06
    public void add(long j) {
        getAndAdd(j);
    }

    @Override // defpackage.f06
    public void increment() {
        getAndIncrement();
    }

    @Override // defpackage.f06
    public long sum() {
        return get();
    }

    public /* synthetic */ LongAddables$PureJavaLongAddable(b bVar) {
        this();
    }
}
