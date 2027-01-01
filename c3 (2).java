package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.johttp.JoHttp;
import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c3 extends Lambda implements Function0 {
    public static final c3 a = new c3();

    public c3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PasskeyClient.INSTANCE.create(z3.a(), (JoExecutorScope) g9.a.getValue(), (JoHttp) z3.l.getValue(), (JoeLogger) e7.a.getValue());
    }
}
