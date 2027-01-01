package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public enum a implements c {
    STATIC_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    VAST_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    MRAID_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    NATIVE_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    VAST_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    STATIC_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    VAST_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    MRAID_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR,
    STATIC_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR;

    public static final /* synthetic */ EnumEntries l = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return l;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
