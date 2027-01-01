package io.adjoe.sdk.custom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends PlaytimeCustomException.Errors {
    public b() {
        super("REQUEST_PARTNER_APPS_NOT_IN_MAIN", 1, null);
    }

    @Override // io.adjoe.sdk.custom.PlaytimeCustomException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "requestPartnerApps must be called on the main process.";
    }
}
