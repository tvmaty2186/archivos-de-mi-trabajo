package com.tiktok.open.sdk.auth;

import android.os.Bundle;
import com.tiktok.open.sdk.auth.constants.Keys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toAuthResponse", "Lcom/tiktok/open/sdk/auth/AuthResponse;", "Landroid/os/Bundle;", "tiktok-open-sdk-auth_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AuthResponseKt {
    @NotNull
    public static final AuthResponse toAuthResponse(@NotNull Bundle bundle) {
        bundle.getClass();
        String string = bundle.getString(Keys.Auth.AUTH_CODE, "");
        String string2 = bundle.getString(Keys.Auth.STATE);
        String string3 = bundle.getString(Keys.Auth.GRANTED_PERMISSION, "");
        int i2 = bundle.getInt(com.tiktok.open.sdk.core.constants.Keys.Base.ERROR_CODE);
        String string4 = bundle.getString(com.tiktok.open.sdk.core.constants.Keys.Base.ERROR_MSG);
        Bundle bundle2 = bundle.getBundle(com.tiktok.open.sdk.core.constants.Keys.Base.EXTRA);
        String string5 = bundle.getString(Keys.Auth.AUTH_ERROR);
        String string6 = bundle.getString(Keys.Auth.AUTH_ERROR_DESCRIPTION);
        string.getClass();
        string3.getClass();
        return new AuthResponse(string, string2, string3, i2, string4, bundle2, string5, string6);
    }
}
