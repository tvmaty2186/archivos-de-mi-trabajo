package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.BuildConfig;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum t {
    Loading("loading"),
    Default(BuildConfig.FLAVOR),
    Resized("resized"),
    Expanded("expanded"),
    Hidden(TJAdUnitConstants.String.HIDDEN);


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1743h = kotlin.enums.a.a(a());

    @NotNull
    public final String a;

    t(String str) {
        this.a = str;
    }

    @NotNull
    public static EnumEntries b() {
        return f1743h;
    }

    @NotNull
    public final String c() {
        return this.a;
    }
}
