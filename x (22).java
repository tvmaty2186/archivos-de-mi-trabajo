package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public enum x {
    XmlParsing(100),
    Wrapper(300),
    WrapperTimeout(Sdk.SDKError.Reason.MRAID_ERROR_VALUE),
    WrapperLimit(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE),
    WrapperNoAds(303),
    Linear(400),
    LinearFileNotFound(TTAdConstant.MATE_IS_NULL_CODE),
    LinearNotSupportedMedia(TTAdConstant.DEEPLINK_UNAVAILABLE_CODE),
    Companion(600),
    Undefined(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);

    public static final /* synthetic */ EnumEntries m = kotlin.enums.a.a(a());
    public final int a;

    x(int i2) {
        this.a = i2;
    }

    @NotNull
    public static EnumEntries b() {
        return m;
    }

    public final int c() {
        return this.a;
    }
}
