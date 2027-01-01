package com.newleaf.app.android.victor.hall.foryou.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/bean/ForYouChannelResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isCurrent", "", "list", "", "Lcom/newleaf/app/android/victor/hall/foryou/bean/ForYouChannelInfo;", "cfgId", "", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "()I", "getList", "()Ljava/util/List;", "getCfgId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ForYouChannelResp extends BaseBean {

    @SerializedName("cfg_id")
    @Nullable
    private final String cfgId;

    @SerializedName("jump_tab_id")
    private final int isCurrent;

    @Nullable
    private final List<ForYouChannelInfo> list;

    public ForYouChannelResp(int i2, @Nullable List<ForYouChannelInfo> list, @Nullable String str) {
        this.isCurrent = i2;
        this.list = list;
        this.cfgId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ForYouChannelResp copy$default(ForYouChannelResp forYouChannelResp, int i2, List list, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = forYouChannelResp.isCurrent;
        }
        if ((i3 & 2) != 0) {
            list = forYouChannelResp.list;
        }
        if ((i3 & 4) != 0) {
            str = forYouChannelResp.cfgId;
        }
        return forYouChannelResp.copy(i2, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsCurrent() {
        return this.isCurrent;
    }

    @Nullable
    public final List<ForYouChannelInfo> component2() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCfgId() {
        return this.cfgId;
    }

    @NotNull
    public final ForYouChannelResp copy(int isCurrent, @Nullable List<ForYouChannelInfo> list, @Nullable String cfgId) {
        return new ForYouChannelResp(isCurrent, list, cfgId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForYouChannelResp)) {
            return false;
        }
        ForYouChannelResp forYouChannelResp = (ForYouChannelResp) other;
        return this.isCurrent == forYouChannelResp.isCurrent && Intrinsics.b(this.list, forYouChannelResp.list) && Intrinsics.b(this.cfgId, forYouChannelResp.cfgId);
    }

    @Nullable
    public final String getCfgId() {
        return this.cfgId;
    }

    @Nullable
    public final List<ForYouChannelInfo> getList() {
        return this.list;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isCurrent) * 31;
        List<ForYouChannelInfo> list = this.list;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.cfgId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final int isCurrent() {
        return this.isCurrent;
    }

    @NotNull
    public String toString() {
        int i2 = this.isCurrent;
        List<ForYouChannelInfo> list = this.list;
        String str = this.cfgId;
        StringBuilder sb = new StringBuilder("ForYouChannelResp(isCurrent=");
        sb.append(i2);
        sb.append(", list=");
        sb.append(list);
        sb.append(", cfgId=");
        return dv9.l(sb, str, ")");
    }

    public /* synthetic */ ForYouChannelResp(int i2, List list, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, list, (i3 & 4) != 0 ? null : str);
    }
}
