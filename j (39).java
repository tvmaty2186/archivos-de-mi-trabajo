package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum j implements c {
    STATIC_FULLSCREEN_AD_UNKNOWN_ERROR,
    STATIC_FULLSCREEN_AD_WEBVIEW_DATA_WITH_DEFAULT_BASE_URL_ERROR,
    STATIC_FULLSCREEN_AD_WEBVIEW_RECEIVED_ERROR,
    STATIC_FULLSCREEN_AD_WEBVIEW_RENDER_PROCESS_GONE_ERROR,
    STATIC_FULLSCREEN_AD_NON_HTML_ADM_ERROR;

    public static final /* synthetic */ EnumEntries g = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return g;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
