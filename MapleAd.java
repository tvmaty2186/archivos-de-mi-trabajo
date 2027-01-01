package com.newleaf.app.android.victor.ad.mapleAd;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAd;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "flow_rate", "", "advert", "Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "<init>", "(ILcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;)V", "getFlow_rate", "()I", "getAdvert", "()Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapleAd extends BaseBean {

    @NotNull
    private final MapleAdInfo advert;
    private final int flow_rate;

    public MapleAd(int i2, @NotNull MapleAdInfo mapleAdInfo) {
        mapleAdInfo.getClass();
        this.flow_rate = i2;
        this.advert = mapleAdInfo;
    }

    public static /* synthetic */ MapleAd copy$default(MapleAd mapleAd, int i2, MapleAdInfo mapleAdInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = mapleAd.flow_rate;
        }
        if ((i3 & 2) != 0) {
            mapleAdInfo = mapleAd.advert;
        }
        return mapleAd.copy(i2, mapleAdInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFlow_rate() {
        return this.flow_rate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MapleAdInfo getAdvert() {
        return this.advert;
    }

    @NotNull
    public final MapleAd copy(int flow_rate, @NotNull MapleAdInfo advert) {
        advert.getClass();
        return new MapleAd(flow_rate, advert);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapleAd)) {
            return false;
        }
        MapleAd mapleAd = (MapleAd) other;
        return this.flow_rate == mapleAd.flow_rate && Intrinsics.b(this.advert, mapleAd.advert);
    }

    @NotNull
    public final MapleAdInfo getAdvert() {
        return this.advert;
    }

    public final int getFlow_rate() {
        return this.flow_rate;
    }

    public int hashCode() {
        return this.advert.hashCode() + (Integer.hashCode(this.flow_rate) * 31);
    }

    @NotNull
    public String toString() {
        return "MapleAd(flow_rate=" + this.flow_rate + ", advert=" + this.advert + ")";
    }
}
