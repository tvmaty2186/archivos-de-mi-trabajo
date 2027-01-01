package io.adjoe.sdk.custom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends PlaytimeCustomException.Errors {
    public a() {
        super("CUSTOM_INTEGRATION_NOT_ALLOWED", 0, null);
    }

    @Override // io.adjoe.sdk.custom.PlaytimeCustomException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Please check with adjoe team about custom integration.";
    }
}
