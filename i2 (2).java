package io.adjoe.core.net;

import io.adjoe.utils.ApplicationInfoProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i2 extends Lambda implements Function0 {
    public static final i2 a = new i2();

    public i2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new ApplicationInfoProvider(z3.a());
    }
}
