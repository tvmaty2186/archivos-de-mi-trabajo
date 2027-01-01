package com.jeremyliao.liveeventbus.core;

import androidx.annotation.NonNull;
import defpackage.ds5;
import defpackage.jc7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface Observable<T> {
    @Deprecated
    void broadcast(T t);

    void broadcast(T t, boolean z, boolean z2);

    void observe(@NonNull ds5 ds5Var, @NonNull jc7 jc7Var);

    void observeForever(@NonNull jc7 jc7Var);

    void observeSticky(@NonNull ds5 ds5Var, @NonNull jc7 jc7Var);

    void observeStickyForever(@NonNull jc7 jc7Var);

    void post(T t);

    void postAcrossApp(T t);

    void postAcrossProcess(T t);

    void postDelay(ds5 ds5Var, T t, long j);

    void postDelay(T t, long j);

    void postOrderly(T t);

    void removeObserver(@NonNull jc7 jc7Var);
}
