package com.newleaf.app.android.victor.hall.foryou.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/bean/ForYouChannelInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "type", "", "tabId", "tabName", "", "<init>", "(IILjava/lang/String;)V", "getType", "()I", "getTabId", "getTabName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ForYouChannelInfo extends BaseBean {

    @SerializedName("tab_id")
    private final int tabId;

    @SerializedName("tab_title")
    @Nullable
    private final String tabName;

    @SerializedName("tab_type")
    private final int type;

    public ForYouChannelInfo(int i2, int i3, @Nullable String str) {
        this.type = i2;
        this.tabId = i3;
        this.tabName = str;
    }

    public static /* synthetic */ ForYouChannelInfo copy$default(ForYouChannelInfo forYouChannelInfo, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = forYouChannelInfo.type;
        }
        if ((i4 & 2) != 0) {
            i3 = forYouChannelInfo.tabId;
        }
        if ((i4 & 4) != 0) {
            str = forYouChannelInfo.tabName;
        }
        return forYouChannelInfo.copy(i2, i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTabId() {
        return this.tabId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    @NotNull
    public final ForYouChannelInfo copy(int type, int tabId, @Nullable String tabName) {
        return new ForYouChannelInfo(type, tabId, tabName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForYouChannelInfo)) {
            return false;
        }
        ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) other;
        return this.type == forYouChannelInfo.type && this.tabId == forYouChannelInfo.tabId && Intrinsics.b(this.tabName, forYouChannelInfo.tabName);
    }

    public final int getTabId() {
        return this.tabId;
    }

    @Nullable
    public final String getTabName() {
        return this.tabName;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = ij6.d(this.tabId, Integer.hashCode(this.type) * 31, 31);
        String str = this.tabName;
        return iD + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.tabId;
        return dv9.l(jl5.m(i2, i3, "ForYouChannelInfo(type=", ", tabId=", ", tabName="), this.tabName, ")");
    }
}
