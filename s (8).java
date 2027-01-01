package io.adjoe.executor;

import defpackage.do3;
import io.adjoe.executor.s;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class s {
    public static final Thread a(String str, AtomicInteger atomicInteger, Runnable runnable) {
        str.getClass();
        atomicInteger.getClass();
        StringBuilder sbM = do3.m(str, '-');
        sbM.append(atomicInteger.getAndIncrement());
        return new Thread(runnable, sbM.toString());
    }

    public static final ThreadFactory a(final String str) {
        str.getClass();
        final AtomicInteger atomicInteger = new AtomicInteger(1);
        return new ThreadFactory() { // from class: q6c
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return s.a(str, atomicInteger, runnable);
            }
        };
    }
}
