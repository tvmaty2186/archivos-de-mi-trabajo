package com.cms.ad.sdk.interceptor;

import com.cms.ad.sdk.api.Const;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"resolveAdUnitSource", "Lcom/cms/ad/sdk/interceptor/AdUnitSource;", "unitChannel", "", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdUnitSourceKt {
    @NotNull
    public static final AdUnitSource resolveAdUnitSource(@NotNull String str) {
        str.getClass();
        if (Intrinsics.b(str, String.valueOf(Const.AggType.ADMOB_GAM.getValue()))) {
            return AdUnitSource.GAM;
        }
        return Intrinsics.b(str, String.valueOf(Const.AggType.META_S2S.getValue())) ? AdUnitSource.META_S2S : AdUnitSource.MAIN;
    }
}
