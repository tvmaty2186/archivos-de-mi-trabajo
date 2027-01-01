package io.adjoe.core.net;

import io.adjoe.joshi.Joshi;
import io.adjoe.utils.Time;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x2 extends Lambda implements Function0 {
    public static final x2 a = new x2();

    public x2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Joshi.Builder builder = new Joshi.Builder();
        builder.add(Time.JsonAdapter.INSTANCE);
        return new Joshi(builder);
    }
}
