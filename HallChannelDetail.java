package com.newleaf.app.android.victor.hall.bean;

import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.iq4;
import defpackage.jl5;
import defpackage.qub;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0089\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\u0017J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J$\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u009a\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b(\u0010\u001cJ\u0010\u0010)\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b)\u0010\u0019J\u001a\u0010,\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u00101R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010.\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u00101R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00104\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u00107R\"\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010.\u001a\u0004\b\t\u0010\u0019\"\u0004\b:\u00101R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u00107R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010=\u001a\u0004\b\f\u0010\u0017\"\u0004\b>\u0010?R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010=\u001a\u0004\b\r\u0010\u0017\"\u0004\b@\u0010?R\"\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010.\u001a\u0004\bA\u0010\u0019\"\u0004\bB\u00101R6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\n\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010C\u001a\u0004\bD\u0010$\"\u0004\bE\u0010FR$\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00104\u001a\u0004\bG\u0010\u001c\"\u0004\bH\u00107R$\u0010L\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u001c\"\u0004\bK\u00107R(\u0010O\u001a\u0004\u0018\u00010\u00062\b\u0010I\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001c\"\u0004\bN\u00107R(\u0010R\u001a\u0004\u0018\u00010\u00062\b\u0010I\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010\u001c\"\u0004\bQ\u00107R$\u0010S\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010\u0017\"\u0004\bT\u0010?R$\u0010U\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010\u0017\"\u0004\bV\u0010?R(\u0010Y\u001a\u0004\u0018\u00010\u00062\b\u0010I\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u00107¨\u0006Z"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallChannelDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Liq4;", "", "type", "tab_id", "", "tab_name", "tabPic", "is_current", "tab_md5", "", "isShowFilter", "isShowRedPoint", "tabCategory", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelDetail;", "Lkotlin/collections/ArrayList;", "sonList", "redPointTabMark", "<init>", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZILjava/util/ArrayList;Ljava/lang/String;)V", "isShowChildTabRedPoint", "()Z", "component1", "()I", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Ljava/util/ArrayList;", "component11", "copy", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZILjava/util/ArrayList;Ljava/lang/String;)Lcom/newleaf/app/android/victor/hall/bean/HallChannelDetail;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "setType", "(I)V", "getTab_id", "setTab_id", "Ljava/lang/String;", "getTab_name", "setTab_name", "(Ljava/lang/String;)V", "getTabPic", "setTabPic", "set_current", "getTab_md5", "setTab_md5", "Z", "setShowFilter", "(Z)V", "setShowRedPoint", "getTabCategory", "setTabCategory", "Ljava/util/ArrayList;", "getSonList", "setSonList", "(Ljava/util/ArrayList;)V", "getRedPointTabMark", "setRedPointTabMark", "value", "getId", "setId", "id", "getItemName", "setItemName", "itemName", "getItemPicture", "setItemPicture", "itemPicture", "isItemSelect", "setItemSelect", "isDisplayRedPoint", "setDisplayRedPoint", "getDisplayRedPointTabMark", "setDisplayRedPointTabMark", "displayRedPointTabMark", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallChannelDetail extends BaseBean implements iq4 {

    @SerializedName("is_show_filter")
    private boolean isShowFilter;

    @SerializedName("is_show_red_point")
    private boolean isShowRedPoint;
    private int is_current;

    @Nullable
    private String redPointTabMark;

    @SerializedName("son_list")
    @Nullable
    private ArrayList<HallSecondChannelDetail> sonList;

    @SerializedName("tab_category")
    private int tabCategory;

    @SerializedName("tab_pic")
    @Nullable
    private String tabPic;
    private int tab_id;

    @Nullable
    private String tab_md5;

    @Nullable
    private String tab_name;
    private int type;

    public /* synthetic */ HallChannelDetail(int i2, int i3, String str, String str2, int i4, String str3, boolean z, boolean z2, int i5, ArrayList arrayList, String str4, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i6 & 4) != 0 ? "-1" : str, (i6 & 8) != 0 ? null : str2, i4, str3, (i6 & 64) != 0 ? false : z, (i6 & 128) != 0 ? false : z2, (i6 & 256) != 0 ? 0 : i5, (i6 & 512) != 0 ? null : arrayList, (i6 & 1024) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallChannelDetail copy$default(HallChannelDetail hallChannelDetail, int i2, int i3, String str, String str2, int i4, String str3, boolean z, boolean z2, int i5, ArrayList arrayList, String str4, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = hallChannelDetail.type;
        }
        if ((i6 & 2) != 0) {
            i3 = hallChannelDetail.tab_id;
        }
        if ((i6 & 4) != 0) {
            str = hallChannelDetail.tab_name;
        }
        if ((i6 & 8) != 0) {
            str2 = hallChannelDetail.tabPic;
        }
        if ((i6 & 16) != 0) {
            i4 = hallChannelDetail.is_current;
        }
        if ((i6 & 32) != 0) {
            str3 = hallChannelDetail.tab_md5;
        }
        if ((i6 & 64) != 0) {
            z = hallChannelDetail.isShowFilter;
        }
        if ((i6 & 128) != 0) {
            z2 = hallChannelDetail.isShowRedPoint;
        }
        if ((i6 & 256) != 0) {
            i5 = hallChannelDetail.tabCategory;
        }
        if ((i6 & 512) != 0) {
            arrayList = hallChannelDetail.sonList;
        }
        if ((i6 & 1024) != 0) {
            str4 = hallChannelDetail.redPointTabMark;
        }
        ArrayList arrayList2 = arrayList;
        String str5 = str4;
        boolean z3 = z2;
        int i7 = i5;
        String str6 = str3;
        boolean z4 = z;
        int i8 = i4;
        String str7 = str;
        return hallChannelDetail.copy(i2, i3, str7, str2, i8, str6, z4, z3, i7, arrayList2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    public final ArrayList<HallSecondChannelDetail> component10() {
        return this.sonList;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRedPointTabMark() {
        return this.redPointTabMark;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTab_id() {
        return this.tab_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTab_name() {
        return this.tab_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTabPic() {
        return this.tabPic;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIs_current() {
        return this.is_current;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTab_md5() {
        return this.tab_md5;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsShowFilter() {
        return this.isShowFilter;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsShowRedPoint() {
        return this.isShowRedPoint;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTabCategory() {
        return this.tabCategory;
    }

    @NotNull
    public final HallChannelDetail copy(int type, int tab_id, @Nullable String tab_name, @Nullable String tabPic, int is_current, @Nullable String tab_md5, boolean isShowFilter, boolean isShowRedPoint, int tabCategory, @Nullable ArrayList<HallSecondChannelDetail> sonList, @Nullable String redPointTabMark) {
        return new HallChannelDetail(type, tab_id, tab_name, tabPic, is_current, tab_md5, isShowFilter, isShowRedPoint, tabCategory, sonList, redPointTabMark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallChannelDetail)) {
            return false;
        }
        HallChannelDetail hallChannelDetail = (HallChannelDetail) other;
        return this.type == hallChannelDetail.type && this.tab_id == hallChannelDetail.tab_id && Intrinsics.b(this.tab_name, hallChannelDetail.tab_name) && Intrinsics.b(this.tabPic, hallChannelDetail.tabPic) && this.is_current == hallChannelDetail.is_current && Intrinsics.b(this.tab_md5, hallChannelDetail.tab_md5) && this.isShowFilter == hallChannelDetail.isShowFilter && this.isShowRedPoint == hallChannelDetail.isShowRedPoint && this.tabCategory == hallChannelDetail.tabCategory && Intrinsics.b(this.sonList, hallChannelDetail.sonList) && Intrinsics.b(this.redPointTabMark, hallChannelDetail.redPointTabMark);
    }

    @Override // defpackage.iq4
    @Nullable
    public String getDisplayRedPointTabMark() {
        return this.redPointTabMark;
    }

    @Override // defpackage.iq4
    @NotNull
    public String getId() {
        return String.valueOf(this.tab_id);
    }

    @Override // defpackage.iq4
    @Nullable
    public String getItemName() {
        return this.tab_name;
    }

    @Override // defpackage.iq4
    @Nullable
    public String getItemPicture() {
        return this.tabPic;
    }

    @Nullable
    public final String getRedPointTabMark() {
        return this.redPointTabMark;
    }

    @Nullable
    public final ArrayList<HallSecondChannelDetail> getSonList() {
        return this.sonList;
    }

    public final int getTabCategory() {
        return this.tabCategory;
    }

    @Nullable
    public final String getTabPic() {
        return this.tabPic;
    }

    public final int getTab_id() {
        return this.tab_id;
    }

    @Nullable
    public final String getTab_md5() {
        return this.tab_md5;
    }

    @Nullable
    public final String getTab_name() {
        return this.tab_name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = ij6.d(this.tab_id, Integer.hashCode(this.type) * 31, 31);
        String str = this.tab_name;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tabPic;
        int iD2 = ij6.d(this.is_current, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.tab_md5;
        int iD3 = ij6.d(this.tabCategory, qub.a(qub.a((iD2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.isShowFilter), 31, this.isShowRedPoint), 31);
        ArrayList<HallSecondChannelDetail> arrayList = this.sonList;
        int iHashCode2 = (iD3 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str4 = this.redPointTabMark;
        return iHashCode2 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // defpackage.iq4
    public boolean isDisplayRedPoint() {
        return this.isShowRedPoint;
    }

    @Override // defpackage.iq4
    /* JADX INFO: renamed from: isItemSelect */
    public boolean getIsItemSelect() {
        return this.is_current == 1;
    }

    public final boolean isShowChildTabRedPoint() {
        List listSplit$default;
        try {
            String str = this.redPointTabMark;
            return ((str == null || (listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null)) == null) ? 0 : listSplit$default.size()) > 1;
        } catch (Exception unused) {
        }
    }

    public final boolean isShowFilter() {
        return this.isShowFilter;
    }

    public final boolean isShowRedPoint() {
        return this.isShowRedPoint;
    }

    public final int is_current() {
        return this.is_current;
    }

    @Override // defpackage.iq4
    public void setDisplayRedPoint(boolean z) {
        this.isShowRedPoint = z;
    }

    public void setDisplayRedPointTabMark(@Nullable String str) {
        this.redPointTabMark = str;
    }

    public void setId(@NotNull String str) {
        str.getClass();
    }

    public final void setRedPointTabMark(@Nullable String str) {
        this.redPointTabMark = str;
    }

    public final void setShowFilter(boolean z) {
        this.isShowFilter = z;
    }

    public final void setShowRedPoint(boolean z) {
        this.isShowRedPoint = z;
    }

    public final void setSonList(@Nullable ArrayList<HallSecondChannelDetail> arrayList) {
        this.sonList = arrayList;
    }

    public final void setTabCategory(int i2) {
        this.tabCategory = i2;
    }

    public final void setTabPic(@Nullable String str) {
        this.tabPic = str;
    }

    public final void setTab_id(int i2) {
        this.tab_id = i2;
    }

    public final void setTab_md5(@Nullable String str) {
        this.tab_md5 = str;
    }

    public final void setTab_name(@Nullable String str) {
        this.tab_name = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void set_current(int i2) {
        this.is_current = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.type;
        int i3 = this.tab_id;
        String str = this.tab_name;
        String str2 = this.tabPic;
        int i4 = this.is_current;
        String str3 = this.tab_md5;
        boolean z = this.isShowFilter;
        boolean z2 = this.isShowRedPoint;
        int i5 = this.tabCategory;
        ArrayList<HallSecondChannelDetail> arrayList = this.sonList;
        String str4 = this.redPointTabMark;
        StringBuilder sbM = jl5.m(i2, i3, "HallChannelDetail(type=", ", tab_id=", ", tab_name=");
        dv9.x(sbM, str, ", tabPic=", str2, ", is_current=");
        y02.p(i4, ", tab_md5=", str3, ", isShowFilter=", sbM);
        sbM.append(z);
        sbM.append(", isShowRedPoint=");
        sbM.append(z2);
        sbM.append(", tabCategory=");
        sbM.append(i5);
        sbM.append(", sonList=");
        sbM.append(arrayList);
        sbM.append(", redPointTabMark=");
        return dv9.l(sbM, str4, ")");
    }

    public void setItemName(@Nullable String str) {
    }

    public void setItemPicture(@Nullable String str) {
    }

    @Override // defpackage.iq4
    public void setItemSelect(boolean z) {
    }

    public HallChannelDetail(int i2, int i3, @Nullable String str, @Nullable String str2, int i4, @Nullable String str3, boolean z, boolean z2, int i5, @Nullable ArrayList<HallSecondChannelDetail> arrayList, @Nullable String str4) {
        this.type = i2;
        this.tab_id = i3;
        this.tab_name = str;
        this.tabPic = str2;
        this.is_current = i4;
        this.tab_md5 = str3;
        this.isShowFilter = z;
        this.isShowRedPoint = z2;
        this.tabCategory = i5;
        this.sonList = arrayList;
        this.redPointTabMark = str4;
    }
}
