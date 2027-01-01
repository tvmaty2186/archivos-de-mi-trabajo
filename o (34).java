package com.moloco.sdk.internal;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum o implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c {
    AD_LOAD_LIMIT_REACHED,
    BID_LOAD_ERROR_CANNOT_PROCESS_BID_RESPONSE,
    BID_LOAD_ERROR_PARSE_INVALID_JSON,
    BID_LOAD_ERROR_PARSE_MISSING_REQUIRED_FIELD,
    BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE,
    AD_SHOW_ERROR_NOT_LOADED,
    AD_SHOW_ERROR_ALREADY_DISPLAYING;


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1632i = kotlin.enums.a.a(b());

    @NotNull
    public static EnumEntries c() {
        return f1632i;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }
}
