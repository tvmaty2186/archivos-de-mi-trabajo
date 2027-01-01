package com.moloco.sdk.internal.services.bidtoken;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.moloco.sdk.internal.services.bidtoken.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC2840b {
    UNKNOWN(-100),
    HTTP_REQUEST_TIMEOUT(-101),
    UNKNOWN_HOST(-102);

    public static final /* synthetic */ EnumEntries f = kotlin.enums.a.a(a());
    public final int a;

    EnumC2840b(int i2) {
        this.a = i2;
    }

    @NotNull
    public static EnumEntries b() {
        return f;
    }

    public final int c() {
        return this.a;
    }
}
