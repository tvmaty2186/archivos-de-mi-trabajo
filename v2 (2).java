package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.internal.imageloader.DefaultImageLoader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v2 extends Lambda implements Function0 {
    public static final v2 a = new v2();

    public v2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new DefaultImageLoader((JoExecutorScope) g9.a.getValue());
    }
}
