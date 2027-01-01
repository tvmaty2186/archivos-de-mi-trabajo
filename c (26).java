package io.adjoe.sdk.studio;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c extends PlaytimeStudioException.Errors {
    public c() {
        super("DISABLED_STUDIO_INTEGRATION", 0, null);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors
    public final PlaytimeException.ErrorType getErrorType() {
        return PlaytimeException.ErrorType.SDK_CONFIG;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeStudioException.Errors, io.adjoe.sdk.a
    public final String getMessage() {
        return "Studio integration is not enabled for your app. Check the integration steps in adjoe's documentation to enable it. Contact adjoe TAM to find out if you are eligible for this integration.";
    }
}
