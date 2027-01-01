package io.adjoe.sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t extends PlaytimeNotInitializedException.Errors {
    public t() {
        super("SDK_NOT_FOUND_IN_MANIFEST", 1, null);
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.PlaytimeNotInitializedException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Please provide the sdk_hash value in your manifest";
    }
}
