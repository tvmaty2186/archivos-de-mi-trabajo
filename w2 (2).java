package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.johttp.JoHttp;
import io.adjoe.joshi.Joshi;
import io.adjoe.network.DefaultAdjoeHeadersInterceptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w2 extends Lambda implements Function0 {
    public static final w2 a = new w2();

    public w2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JoHttp.Builder builder = new JoHttp.Builder((JoExecutorScope) g9.a.getValue(), (Joshi) z3.f3069h.getValue());
        builder.baseUrl("https://prod.adjoe.zone/");
        builder.addRequestInterceptor((DefaultAdjoeHeadersInterceptor) z3.k.getValue());
        return builder.build();
    }
}
