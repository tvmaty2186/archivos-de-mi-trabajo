package io.adjoe.core.net;

import io.adjoe.internal.SDKInfoProvider;
import io.adjoe.utils.ApplicationInfoProvider;
import io.adjoe.utils.DeviceInfoProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o2 extends Lambda implements Function0 {
    public static final o2 a = new o2();

    public o2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new ca((ApplicationInfoProvider) z3.K.getValue(), (SDKInfoProvider) z3.j.getValue(), new DeviceInfoProvider(), (cf) z3.Z.getValue(), (i7) z3.n.getValue());
    }
}
