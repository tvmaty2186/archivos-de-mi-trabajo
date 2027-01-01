package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.iq4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J>\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010,R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0010\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010!\u001a\u0004\b7\u0010\u000e\"\u0004\b8\u0010$R\"\u00109\u001a\u00020\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b9\u00103\"\u0004\b:\u00105R\u0011\u0010;\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b;\u0010\u000eR\u0011\u0010=\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b<\u0010\u000eR$\u0010A\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010\u0010\"\u0004\b@\u00100R(\u0010D\u001a\u0004\u0018\u00010\t2\b\u0010>\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0010\"\u0004\bC\u00100R(\u0010G\u001a\u0004\u0018\u00010\t2\b\u0010>\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010\u0010\"\u0004\bF\u00100R$\u0010H\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u00103\"\u0004\bI\u00105R(\u0010L\u001a\u0004\u0018\u00010\t2\b\u0010>\u001a\u0004\u0018\u00010\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bJ\u0010\u0010\"\u0004\bK\u00100¨\u0006M"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Liq4;", "", "type", "Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;", "tab", "Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;", "tag", "", "redPointTabMark", "<init>", "(ILcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;Ljava/lang/String;)V", "getTabId", "()I", "getTagId", "()Ljava/lang/String;", "getSecondChannelId", "component1", "component2", "()Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;", "component3", "()Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;", "component4", "copy", "(ILcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;Ljava/lang/String;)Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelDetail;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getType", "setType", "(I)V", "Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;", "getTab", "setTab", "(Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTab;)V", "Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;", "getTag", "setTag", "(Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;)V", "Ljava/lang/String;", "getRedPointTabMark", "setRedPointTabMark", "(Ljava/lang/String;)V", "isFilterResultPage", "Z", "()Z", "setFilterResultPage", "(Z)V", "defaultTabCategory", "getDefaultTabCategory", "setDefaultTabCategory", "isItemSelect", "setItemSelect", "isCurrent", "getTabCategory", "tabCategory", "value", "getId", "setId", "id", "getItemName", "setItemName", "itemName", "getItemPicture", "setItemPicture", "itemPicture", "isDisplayRedPoint", "setDisplayRedPoint", "getDisplayRedPointTabMark", "setDisplayRedPointTabMark", "displayRedPointTabMark", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallSecondChannelDetail extends BaseBean implements iq4 {
    private int defaultTabCategory;
    private boolean isFilterResultPage;
    private boolean isItemSelect;

    @Nullable
    private String redPointTabMark;

    @Nullable
    private HallSecondChannelTab tab;

    @Nullable
    private HallSecondChannelTag tag;
    private int type;

    public /* synthetic */ HallSecondChannelDetail(int i2, HallSecondChannelTab hallSecondChannelTab, HallSecondChannelTag hallSecondChannelTag, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : hallSecondChannelTab, (i3 & 4) != 0 ? null : hallSecondChannelTag, (i3 & 8) != 0 ? null : str);
    }

    public static /* synthetic */ HallSecondChannelDetail copy$default(HallSecondChannelDetail hallSecondChannelDetail, int i2, HallSecondChannelTab hallSecondChannelTab, HallSecondChannelTag hallSecondChannelTag, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = hallSecondChannelDetail.type;
        }
        if ((i3 & 2) != 0) {
            hallSecondChannelTab = hallSecondChannelDetail.tab;
        }
        if ((i3 & 4) != 0) {
            hallSecondChannelTag = hallSecondChannelDetail.tag;
        }
        if ((i3 & 8) != 0) {
            str = hallSecondChannelDetail.redPointTabMark;
        }
        return hallSecondChannelDetail.copy(i2, hallSecondChannelTab, hallSecondChannelTag, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HallSecondChannelTab getTab() {
        return this.tab;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final HallSecondChannelTag getTag() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedPointTabMark() {
        return this.redPointTabMark;
    }

    @NotNull
    public final HallSecondChannelDetail copy(int type, @Nullable HallSecondChannelTab tab, @Nullable HallSecondChannelTag tag, @Nullable String redPointTabMark) {
        return new HallSecondChannelDetail(type, tab, tag, redPointTabMark);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallSecondChannelDetail)) {
            return false;
        }
        HallSecondChannelDetail hallSecondChannelDetail = (HallSecondChannelDetail) other;
        return this.type == hallSecondChannelDetail.type && Intrinsics.b(this.tab, hallSecondChannelDetail.tab) && Intrinsics.b(this.tag, hallSecondChannelDetail.tag) && Intrinsics.b(this.redPointTabMark, hallSecondChannelDetail.redPointTabMark);
    }

    public final int getDefaultTabCategory() {
        return this.defaultTabCategory;
    }

    @Override // defpackage.iq4
    @Nullable
    public String getDisplayRedPointTabMark() {
        return this.redPointTabMark;
    }

    @Override // defpackage.iq4
    @NotNull
    public String getId() {
        if (this.type == 1) {
            HallSecondChannelTag hallSecondChannelTag = this.tag;
            return String.valueOf(hallSecondChannelTag != null ? hallSecondChannelTag.getTagId() : null);
        }
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        return String.valueOf(hallSecondChannelTab != null ? Integer.valueOf(hallSecondChannelTab.getTabId()) : null);
    }

    @Override // defpackage.iq4
    @Nullable
    public String getItemName() {
        String tabName;
        String tagName;
        if (this.type == 1) {
            HallSecondChannelTag hallSecondChannelTag = this.tag;
            return (hallSecondChannelTag == null || (tagName = hallSecondChannelTag.getTagName()) == null) ? "" : tagName;
        }
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        return (hallSecondChannelTab == null || (tabName = hallSecondChannelTab.getTabName()) == null) ? "" : tabName;
    }

    @Override // defpackage.iq4
    @Nullable
    public String getItemPicture() {
        HallSecondChannelTab hallSecondChannelTab;
        String tabPic;
        return (this.type == 1 || (hallSecondChannelTab = this.tab) == null || (tabPic = hallSecondChannelTab.getTabPic()) == null) ? "" : tabPic;
    }

    @Nullable
    public final String getRedPointTabMark() {
        return this.redPointTabMark;
    }

    @NotNull
    public final String getSecondChannelId() {
        String tagId;
        if (this.type == 1) {
            HallSecondChannelTag hallSecondChannelTag = this.tag;
            return (hallSecondChannelTag == null || (tagId = hallSecondChannelTag.getTagId()) == null) ? "" : tagId;
        }
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        return String.valueOf(hallSecondChannelTab != null ? Integer.valueOf(hallSecondChannelTab.getTabId()) : null);
    }

    @Nullable
    public final HallSecondChannelTab getTab() {
        return this.tab;
    }

    public final int getTabCategory() {
        int i2 = this.type;
        if (i2 == -1) {
            return this.defaultTabCategory;
        }
        if (i2 != 1) {
            HallSecondChannelTab hallSecondChannelTab = this.tab;
            if (hallSecondChannelTab != null) {
                return hallSecondChannelTab.getTabCategory();
            }
            return 0;
        }
        HallSecondChannelTag hallSecondChannelTag = this.tag;
        if (hallSecondChannelTag != null) {
            return hallSecondChannelTag.getTabCategory();
        }
        return 0;
    }

    public final int getTabId() {
        HallSecondChannelTab hallSecondChannelTab;
        if (this.type == 1 || (hallSecondChannelTab = this.tab) == null) {
            return 0;
        }
        return hallSecondChannelTab.getTabId();
    }

    @Nullable
    public final HallSecondChannelTag getTag() {
        return this.tag;
    }

    @NotNull
    public final String getTagId() {
        if (this.type != 1) {
            return "";
        }
        HallSecondChannelTag hallSecondChannelTag = this.tag;
        return String.valueOf(hallSecondChannelTag != null ? hallSecondChannelTag.getTagId() : null);
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.type) * 31;
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        int iHashCode2 = (iHashCode + (hallSecondChannelTab == null ? 0 : hallSecondChannelTab.hashCode())) * 31;
        HallSecondChannelTag hallSecondChannelTag = this.tag;
        int iHashCode3 = (iHashCode2 + (hallSecondChannelTag == null ? 0 : hallSecondChannelTag.hashCode())) * 31;
        String str = this.redPointTabMark;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final int isCurrent() {
        if (this.type == 1) {
            HallSecondChannelTag hallSecondChannelTag = this.tag;
            if (hallSecondChannelTag != null) {
                return hallSecondChannelTag.isCurrent();
            }
            return 0;
        }
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        if (hallSecondChannelTab != null) {
            return hallSecondChannelTab.isCurrent();
        }
        return 0;
    }

    @Override // defpackage.iq4
    public boolean isDisplayRedPoint() {
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        if (hallSecondChannelTab != null) {
            return hallSecondChannelTab.isShowRedPoint();
        }
        return false;
    }

    /* JADX INFO: renamed from: isFilterResultPage, reason: from getter */
    public final boolean getIsFilterResultPage() {
        return this.isFilterResultPage;
    }

    @Override // defpackage.iq4
    /* JADX INFO: renamed from: isItemSelect, reason: from getter */
    public boolean getIsItemSelect() {
        return this.isItemSelect;
    }

    public final void setDefaultTabCategory(int i2) {
        this.defaultTabCategory = i2;
    }

    @Override // defpackage.iq4
    public void setDisplayRedPoint(boolean z) {
        HallSecondChannelTab hallSecondChannelTab = this.tab;
        if (hallSecondChannelTab != null) {
            hallSecondChannelTab.setShowRedPoint(z);
        }
    }

    public void setDisplayRedPointTabMark(@Nullable String str) {
        this.redPointTabMark = str;
    }

    public final void setFilterResultPage(boolean z) {
        this.isFilterResultPage = z;
    }

    public void setId(@NotNull String str) {
        str.getClass();
    }

    @Override // defpackage.iq4
    public void setItemSelect(boolean z) {
        this.isItemSelect = z;
    }

    public final void setRedPointTabMark(@Nullable String str) {
        this.redPointTabMark = str;
    }

    public final void setTab(@Nullable HallSecondChannelTab hallSecondChannelTab) {
        this.tab = hallSecondChannelTab;
    }

    public final void setTag(@Nullable HallSecondChannelTag hallSecondChannelTag) {
        this.tag = hallSecondChannelTag;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    @NotNull
    public String toString() {
        return "HallSecondChannelDetail(type=" + this.type + ", tab=" + this.tab + ", tag=" + this.tag + ", redPointTabMark=" + this.redPointTabMark + ")";
    }

    public HallSecondChannelDetail(int i2, @Nullable HallSecondChannelTab hallSecondChannelTab, @Nullable HallSecondChannelTag hallSecondChannelTag, @Nullable String str) {
        this.type = i2;
        this.tab = hallSecondChannelTab;
        this.tag = hallSecondChannelTag;
        this.redPointTabMark = str;
    }

    public HallSecondChannelDetail() {
        this(0, null, null, null, 15, null);
    }

    public void setItemName(@Nullable String str) {
    }

    public void setItemPicture(@Nullable String str) {
    }
}
