package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum b implements c {
    FULLSCREEN_AD_SHOW_FAILED_NO_SUPPORTED_TYPE,
    FULLSCREEN_AD_COMPOSE_VIEW_NOT_AVAILABLE;

    public static final /* synthetic */ EnumEntries d = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return d;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
