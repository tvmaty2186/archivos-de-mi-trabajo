package com.tiktok.open.sdk.auth.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/tiktok/open/sdk/auth/constants/Constants;", "", "()V", "AUTH_REQUEST", "", "AUTH_RESPONSE", "WEB_AUTH_ENDPOINT", "", "WEB_AUTH_HOST", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Constants {
    public static final int AUTH_REQUEST = 1;
    public static final int AUTH_RESPONSE = 2;

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String WEB_AUTH_ENDPOINT = "/v2/auth/authorize";

    @NotNull
    public static final String WEB_AUTH_HOST = "www.tiktok.com";

    private Constants() {
    }
}
