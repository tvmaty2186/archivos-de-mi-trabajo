package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i8 extends p8 {
    public i8() {
        super("ERROR_WITH_ARGUMENT", 20);
    }

    @Override // io.adjoe.core.net.p8
    public final PlaytimeException.ErrorType a() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.a
    public final String getMessage() {
        return "The supplied request argument is empty or invalid";
    }
}
