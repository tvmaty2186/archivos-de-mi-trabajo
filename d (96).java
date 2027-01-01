package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum d implements c {
    MRAID_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR,
    MRAID_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR,
    MRAID_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR,
    MRAID_WEBVIEW_PAGE_DIDNT_LOAD_ERROR,
    MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR,
    MRAID_FULLSCREEN_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR,
    MRAID_FULLSCREEN_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR,
    MRAID_FULLSCREEN_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR,
    MRAID_FULLSCREEN_WEBVIEW_PAGE_DIDNT_LOAD_ERROR,
    MRAID_FULLSCREEN_AD_ACTIVITY_SHOW_FAILED_ERROR,
    MRAID_BANNER_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR,
    MRAID_BANNER_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR,
    MRAID_BANNER_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR,
    MRAID_BANNER_WEBVIEW_PAGE_DIDNT_LOAD_ERROR;

    public static final /* synthetic */ EnumEntries p = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return p;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
