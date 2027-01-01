package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum r {
    Inline("inline"),
    Interstitial("interstitial");

    public static final /* synthetic */ EnumEntries e = kotlin.enums.a.a(a());

    @NotNull
    public final String a;

    r(String str) {
        this.a = str;
    }

    @NotNull
    public static EnumEntries b() {
        return e;
    }

    @NotNull
    public final String c() {
        return this.a;
    }
}
