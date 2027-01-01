package com.newleaf.app.android.victor.webReward;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.appchannel.AppInfoBean;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/TrafficTaskParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "appInfo", "Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", RequestParameters.POSITION, "", "<init>", "(Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;I)V", "getAppInfo", "()Lcom/newleaf/app/android/victor/appchannel/AppInfoBean;", "getPosition", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrafficTaskParams extends BaseBean {

    @Nullable
    private final AppInfoBean appInfo;
    private final int position;

    public TrafficTaskParams(@Nullable AppInfoBean appInfoBean, int i2) {
        this.appInfo = appInfoBean;
        this.position = i2;
    }

    public static /* synthetic */ TrafficTaskParams copy$default(TrafficTaskParams trafficTaskParams, AppInfoBean appInfoBean, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            appInfoBean = trafficTaskParams.appInfo;
        }
        if ((i3 & 2) != 0) {
            i2 = trafficTaskParams.position;
        }
        return trafficTaskParams.copy(appInfoBean, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AppInfoBean getAppInfo() {
        return this.appInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final TrafficTaskParams copy(@Nullable AppInfoBean appInfo, int position) {
        return new TrafficTaskParams(appInfo, position);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrafficTaskParams)) {
            return false;
        }
        TrafficTaskParams trafficTaskParams = (TrafficTaskParams) other;
        return Intrinsics.b(this.appInfo, trafficTaskParams.appInfo) && this.position == trafficTaskParams.position;
    }

    @Nullable
    public final AppInfoBean getAppInfo() {
        return this.appInfo;
    }

    public final int getPosition() {
        return this.position;
    }

    public int hashCode() {
        AppInfoBean appInfoBean = this.appInfo;
        return Integer.hashCode(this.position) + ((appInfoBean == null ? 0 : appInfoBean.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "TrafficTaskParams(appInfo=" + this.appInfo + ", position=" + this.position + ")";
    }
}
