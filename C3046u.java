package io.adjoe.foundation;

import io.adjoe.joshi.Joshi;
import io.adjoe.joshi.JsonAdapter;
import io.adjoe.utils.joshi.AnyNumberPreservingFactory;
import io.adjoe.utils.joshi.RawJsonAdapterFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3046u extends Lambda implements Function1 {
    public static final C3046u a = new C3046u();

    public C3046u() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Joshi.Builder builder = (Joshi.Builder) obj;
        builder.getClass();
        builder.add((JsonAdapter.Factory) new AnyNumberPreservingFactory());
        builder.add((JsonAdapter.Factory) new RawJsonAdapterFactory());
        return Unit.a;
    }
}
