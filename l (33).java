package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum l implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c {
    UNKNOWN_ERROR,
    WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR,
    WEBVIEW_RECEIVED_ERROR,
    WEBVIEW_REQUIRED_CONTENT_HTTP_ERROR,
    WEBVIEW_RENDER_PROCESS_GONE_ERROR,
    WEBVIEW_TIMEOUT_ERROR,
    WEBVIEW_NOT_AVAILABLE_ERROR,
    WEBVIEW_FULLSCREEN_ACTIVITY_START_FAILED;

    public static final /* synthetic */ EnumEntries j = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return j;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
