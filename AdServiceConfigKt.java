package com.cms.ad.sdk.serviceconfig;

import com.cms.ad.sdk.api.Const;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¨\u0006\u0005"}, d2 = {"isMetaChannelEnabled", "", "channels", "", "Lcom/cms/ad/sdk/serviceconfig/AdChannel;", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AdServiceConfigKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMetaChannelEnabled(List<AdChannel> list) {
        List<AdChannel> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (AdChannel adChannel : list2) {
            if (adChannel.getEnable() && (Intrinsics.b(adChannel.getChannelId(), String.valueOf(Const.AggType.META_S2S.getValue())) || d.q(adChannel.getChannel(), Const.META_S2S, true))) {
                return true;
            }
        }
        return false;
    }
}
