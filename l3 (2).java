package io.adjoe.core.net;

import io.adjoe.passkey.PasskeyClient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l3 extends Lambda implements Function0 {
    public static final l3 a = new l3();

    public l3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new q4((PasskeyClient) z3.m.getValue(), (cf) z3.Z.getValue(), (i7) z3.n.getValue());
    }
}
