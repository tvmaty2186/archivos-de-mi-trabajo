package com.crazymaple.eventtracking;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class EventTrackingClient$createRuntime$3 extends FunctionReferenceImpl implements Function0<Boolean> {
    public EventTrackingClient$createRuntime$3(Object obj) {
        super(0, obj, AtomicBoolean.class, "get", "get()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Boolean invoke() {
        return Boolean.valueOf(((AtomicBoolean) this.receiver).get());
    }
}
