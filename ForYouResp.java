package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0019\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0089\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u00102\u001a\u00020\u000f2\b\u00103\u001a\u0004\u0018\u000104HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00106\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00067"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ForYouResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "page", "", "limit", "count", "total_page", "preload_pos", "lists", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "jump_text_enum", "", "", "hasRemindCoupons", "", "show_session_id", "watchContinueInfo", "Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchCardInfo;", "<init>", "(IIIIILjava/util/List;Ljava/util/Map;ZLjava/lang/String;Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchCardInfo;)V", "getPage", "()I", "getLimit", "getCount", "getTotal_page", "getPreload_pos", "getLists", "()Ljava/util/List;", "getJump_text_enum", "()Ljava/util/Map;", "getHasRemindCoupons", "()Z", "getShow_session_id", "()Ljava/lang/String;", "setShow_session_id", "(Ljava/lang/String;)V", "getWatchContinueInfo", "()Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchCardInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ForYouResp extends BaseBean {
    private final int count;
    private final boolean hasRemindCoupons;

    @Nullable
    private final Map<String, String> jump_text_enum;
    private final int limit;

    @Nullable
    private final List<HallBookBean> lists;
    private final int page;
    private final int preload_pos;

    @Nullable
    private String show_session_id;
    private final int total_page;

    @SerializedName("watch_continue_info")
    @Nullable
    private final ContinueWatchCardInfo watchContinueInfo;

    public /* synthetic */ ForYouResp(int i2, int i3, int i4, int i5, int i6, List list, Map map, boolean z, String str, ContinueWatchCardInfo continueWatchCardInfo, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, i5, i6, list, map, z, (i7 & 256) != 0 ? "" : str, (i7 & 512) != 0 ? null : continueWatchCardInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ForYouResp copy$default(ForYouResp forYouResp, int i2, int i3, int i4, int i5, int i6, List list, Map map, boolean z, String str, ContinueWatchCardInfo continueWatchCardInfo, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = forYouResp.page;
        }
        if ((i7 & 2) != 0) {
            i3 = forYouResp.limit;
        }
        if ((i7 & 4) != 0) {
            i4 = forYouResp.count;
        }
        if ((i7 & 8) != 0) {
            i5 = forYouResp.total_page;
        }
        if ((i7 & 16) != 0) {
            i6 = forYouResp.preload_pos;
        }
        if ((i7 & 32) != 0) {
            list = forYouResp.lists;
        }
        if ((i7 & 64) != 0) {
            map = forYouResp.jump_text_enum;
        }
        if ((i7 & 128) != 0) {
            z = forYouResp.hasRemindCoupons;
        }
        if ((i7 & 256) != 0) {
            str = forYouResp.show_session_id;
        }
        if ((i7 & 512) != 0) {
            continueWatchCardInfo = forYouResp.watchContinueInfo;
        }
        String str2 = str;
        ContinueWatchCardInfo continueWatchCardInfo2 = continueWatchCardInfo;
        Map map2 = map;
        boolean z2 = z;
        int i8 = i6;
        List list2 = list;
        return forYouResp.copy(i2, i3, i4, i5, i8, list2, map2, z2, str2, continueWatchCardInfo2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage() {
        return this.page;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContinueWatchCardInfo getWatchContinueInfo() {
        return this.watchContinueInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotal_page() {
        return this.total_page;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPreload_pos() {
        return this.preload_pos;
    }

    @Nullable
    public final List<HallBookBean> component6() {
        return this.lists;
    }

    @Nullable
    public final Map<String, String> component7() {
        return this.jump_text_enum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasRemindCoupons() {
        return this.hasRemindCoupons;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @NotNull
    public final ForYouResp copy(int page, int limit, int count, int total_page, int preload_pos, @Nullable List<HallBookBean> lists, @Nullable Map<String, String> jump_text_enum, boolean hasRemindCoupons, @Nullable String show_session_id, @Nullable ContinueWatchCardInfo watchContinueInfo) {
        return new ForYouResp(page, limit, count, total_page, preload_pos, lists, jump_text_enum, hasRemindCoupons, show_session_id, watchContinueInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForYouResp)) {
            return false;
        }
        ForYouResp forYouResp = (ForYouResp) other;
        return this.page == forYouResp.page && this.limit == forYouResp.limit && this.count == forYouResp.count && this.total_page == forYouResp.total_page && this.preload_pos == forYouResp.preload_pos && Intrinsics.b(this.lists, forYouResp.lists) && Intrinsics.b(this.jump_text_enum, forYouResp.jump_text_enum) && this.hasRemindCoupons == forYouResp.hasRemindCoupons && Intrinsics.b(this.show_session_id, forYouResp.show_session_id) && Intrinsics.b(this.watchContinueInfo, forYouResp.watchContinueInfo);
    }

    public final int getCount() {
        return this.count;
    }

    public final boolean getHasRemindCoupons() {
        return this.hasRemindCoupons;
    }

    @Nullable
    public final Map<String, String> getJump_text_enum() {
        return this.jump_text_enum;
    }

    public final int getLimit() {
        return this.limit;
    }

    @Nullable
    public final List<HallBookBean> getLists() {
        return this.lists;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPreload_pos() {
        return this.preload_pos;
    }

    @Nullable
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    @Nullable
    public final ContinueWatchCardInfo getWatchContinueInfo() {
        return this.watchContinueInfo;
    }

    public int hashCode() {
        int iD = ij6.d(this.preload_pos, ij6.d(this.total_page, ij6.d(this.count, ij6.d(this.limit, Integer.hashCode(this.page) * 31, 31), 31), 31), 31);
        List<HallBookBean> list = this.lists;
        int iHashCode = (iD + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.jump_text_enum;
        int iA = qub.a((iHashCode + (map == null ? 0 : map.hashCode())) * 31, 31, this.hasRemindCoupons);
        String str = this.show_session_id;
        int iHashCode2 = (iA + (str == null ? 0 : str.hashCode())) * 31;
        ContinueWatchCardInfo continueWatchCardInfo = this.watchContinueInfo;
        return iHashCode2 + (continueWatchCardInfo != null ? continueWatchCardInfo.hashCode() : 0);
    }

    public final void setShow_session_id(@Nullable String str) {
        this.show_session_id = str;
    }

    @NotNull
    public String toString() {
        int i2 = this.page;
        int i3 = this.limit;
        int i4 = this.count;
        int i5 = this.total_page;
        int i6 = this.preload_pos;
        List<HallBookBean> list = this.lists;
        Map<String, String> map = this.jump_text_enum;
        boolean z = this.hasRemindCoupons;
        String str = this.show_session_id;
        ContinueWatchCardInfo continueWatchCardInfo = this.watchContinueInfo;
        StringBuilder sbM = jl5.m(i2, i3, "ForYouResp(page=", ", limit=", ", count=");
        dv9.r(i4, i5, ", total_page=", ", preload_pos=", sbM);
        sbM.append(i6);
        sbM.append(", lists=");
        sbM.append(list);
        sbM.append(", jump_text_enum=");
        sbM.append(map);
        sbM.append(", hasRemindCoupons=");
        sbM.append(z);
        sbM.append(", show_session_id=");
        sbM.append(str);
        sbM.append(", watchContinueInfo=");
        sbM.append(continueWatchCardInfo);
        sbM.append(")");
        return sbM.toString();
    }

    public ForYouResp(int i2, int i3, int i4, int i5, int i6, @Nullable List<HallBookBean> list, @Nullable Map<String, String> map, boolean z, @Nullable String str, @Nullable ContinueWatchCardInfo continueWatchCardInfo) {
        this.page = i2;
        this.limit = i3;
        this.count = i4;
        this.total_page = i5;
        this.preload_pos = i6;
        this.lists = list;
        this.jump_text_enum = map;
        this.hasRemindCoupons = z;
        this.show_session_id = str;
        this.watchContinueInfo = continueWatchCardInfo;
    }
}
