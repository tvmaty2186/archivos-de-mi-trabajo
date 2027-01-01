package com.cms.ad.sdk.serviceconfig;

import com.cms.ad.sdk.api.Const;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\"\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/ChannelPolicy;", "", "<init>", "()V", "isGamEnabled", "", "channels", "", "Lcom/cms/ad/sdk/serviceconfig/AdChannel;", "isGamAllowed", "unitChannels", "", "", "keepUnit", "unitChannel", "gamEnabled", "metaS2sEnable", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChannelPolicy {

    @NotNull
    public static final ChannelPolicy INSTANCE = new ChannelPolicy();

    private ChannelPolicy() {
    }

    public final boolean isGamAllowed(@NotNull List<AdChannel> channels, @NotNull Set<String> unitChannels) {
        Object next;
        channels.getClass();
        unitChannels.getClass();
        if (!isGamEnabled(channels)) {
            return false;
        }
        Iterator<T> it = channels.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AdChannel adChannel = (AdChannel) next;
            if (adChannel.getEnable() && (Intrinsics.b(adChannel.getChannel(), Const.ChannelType.ADMOB.getValue()) || Intrinsics.b(adChannel.getChannel(), Const.ChannelType.MAX.getValue()))) {
                break;
            }
        }
        AdChannel adChannel2 = (AdChannel) next;
        if (adChannel2 == null || !unitChannels.contains(adChannel2.getChannelId())) {
            return true;
        }
        return Intrinsics.b(adChannel2.getChannel(), Const.ChannelType.ADMOB.getValue());
    }

    public final boolean isGamEnabled(@NotNull List<AdChannel> channels) {
        channels.getClass();
        List<AdChannel> list = channels;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AdChannel adChannel : list) {
            if (adChannel.getEnable() && (Intrinsics.b(adChannel.getChannelId(), String.valueOf(Const.AggType.ADMOB_GAM.getValue())) || d.q(adChannel.getChannel(), Const.ADMOB_GAM, true))) {
                return true;
            }
        }
        return false;
    }

    public final boolean keepUnit(@NotNull String unitChannel, boolean gamEnabled, boolean metaS2sEnable) {
        unitChannel.getClass();
        if (Intrinsics.b(unitChannel, String.valueOf(Const.AggType.META_S2S.getValue()))) {
            return metaS2sEnable;
        }
        if (Intrinsics.b(unitChannel, String.valueOf(Const.AggType.ADMOB_GAM.getValue()))) {
            return gamEnabled;
        }
        return true;
    }
}
