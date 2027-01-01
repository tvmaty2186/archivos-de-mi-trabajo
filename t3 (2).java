package io.adjoe.core.net;

import io.adjoe.joshi.Joshi;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t3 extends Lambda implements Function0 {
    public static final t3 a = new t3();

    public t3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new Storage(z3.a(), "adjoe", new LogConfig((JoeLogger) e7.a.getValue(), f7.d), (Joshi) z3.f3069h.getValue());
    }
}
