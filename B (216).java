package com.moloco.sdk.internal.services.bidtoken;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum B {
    NEEDS_REFRESH,
    EXPIRING,
    NO_REFRESH_NEEDED;

    public static final /* synthetic */ EnumEntries e = kotlin.enums.a.a(a());

    @NotNull
    public static EnumEntries c() {
        return e;
    }

    public final boolean b() {
        return this == EXPIRING || this == NO_REFRESH_NEEDED;
    }
}
