package io.adjoe.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k extends PlaytimeException.Errors {
    public k() {
        super("INTERNAL_ERROR", 16, null);
    }

    @Override // io.adjoe.sdk.PlaytimeException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "An internal service error occurred.";
    }
}
