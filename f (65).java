package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum f implements c {
    NATIVE_AD_ORTB_RESPONSE_NULL_ERROR,
    NATIVE_AD_IMAGE_ASSET_MEDIA_FETCH_ERROR,
    NATIVE_AD_IMAGE_PREPARE_ASSET_UNKNOWN_ERROR,
    NATIVE_AD_VIDEO_ASSET_MEDIA_NOT_ENOUGH_ERROR,
    NATIVE_AD_VIDEO_ASSET_MEDIA_FETCH_ERROR,
    NATIVE_AD_COMPOSE_VIEW_NOT_AVAILABLE_ERROR;


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1720h = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return f1720h;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
