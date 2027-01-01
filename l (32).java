package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum l implements c {
    VAST_AD_EXOPLAYER_VIDEO_LAYER_ERROR,
    VAST_AD_EXOPLAYER_STYLED_PLAYER_VIEW_INFLATE_EXCEPTION_ERROR,
    VAST_AD_EXOPLAYER_SET_MEDIA_ITEM_EXCEPTION_ERROR,
    VAST_AD_EXOPLAYER_SET_MEDIA_FILE_NOT_EXISTS_ERROR,
    VAST_AD_COMPOSE_VIEW_NOT_AVAILABLE;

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
