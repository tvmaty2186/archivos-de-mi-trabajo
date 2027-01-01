package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeOptionsListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z9 extends Lambda implements Function1 {
    public final /* synthetic */ PlaytimeOptionsListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(PlaytimeOptionsListener playtimeOptionsListener) {
        super(1);
        this.a = playtimeOptionsListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String localizedMessage;
        Exception exc = (Exception) obj;
        if (exc != null && (localizedMessage = exc.getLocalizedMessage()) != null) {
            this.a.onError(localizedMessage);
        }
        return Unit.a;
    }
}
