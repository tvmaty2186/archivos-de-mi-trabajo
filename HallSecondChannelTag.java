package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallSecondChannelTag;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagId", "", "tagName", "isCurrent", "", "tabCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getTagId", "()Ljava/lang/String;", "setTagId", "(Ljava/lang/String;)V", "getTagName", "setTagName", "()I", "setCurrent", "(I)V", "getTabCategory", "setTabCategory", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallSecondChannelTag extends BaseBean {

    @SerializedName("is_current")
    private int isCurrent;

    @SerializedName("tab_category")
    private int tabCategory;

    @SerializedName("tag_id")
    @Nullable
    private String tagId;

    @SerializedName("tag_name")
    @Nullable
    private String tagName;

    public /* synthetic */ HallSecondChannelTag(String str, String str2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    public static /* synthetic */ HallSecondChannelTag copy$default(HallSecondChannelTag hallSecondChannelTag, String str, String str2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = hallSecondChannelTag.tagId;
        }
        if ((i4 & 2) != 0) {
            str2 = hallSecondChannelTag.tagName;
        }
        if ((i4 & 4) != 0) {
            i2 = hallSecondChannelTag.isCurrent;
        }
        if ((i4 & 8) != 0) {
            i3 = hallSecondChannelTag.tabCategory;
        }
        return hallSecondChannelTag.copy(str, str2, i2, i3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsCurrent() {
        return this.isCurrent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTabCategory() {
        return this.tabCategory;
    }

    @NotNull
    public final HallSecondChannelTag copy(@Nullable String tagId, @Nullable String tagName, int isCurrent, int tabCategory) {
        return new HallSecondChannelTag(tagId, tagName, isCurrent, tabCategory);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallSecondChannelTag)) {
            return false;
        }
        HallSecondChannelTag hallSecondChannelTag = (HallSecondChannelTag) other;
        return Intrinsics.b(this.tagId, hallSecondChannelTag.tagId) && Intrinsics.b(this.tagName, hallSecondChannelTag.tagName) && this.isCurrent == hallSecondChannelTag.isCurrent && this.tabCategory == hallSecondChannelTag.tabCategory;
    }

    public final int getTabCategory() {
        return this.tabCategory;
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public int hashCode() {
        String str = this.tagId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagName;
        return Integer.hashCode(this.tabCategory) + ij6.d(this.isCurrent, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final int isCurrent() {
        return this.isCurrent;
    }

    public final void setCurrent(int i2) {
        this.isCurrent = i2;
    }

    public final void setTabCategory(int i2) {
        this.tabCategory = i2;
    }

    public final void setTagId(@Nullable String str) {
        this.tagId = str;
    }

    public final void setTagName(@Nullable String str) {
        this.tagName = str;
    }

    @NotNull
    public String toString() {
        return js1.h(this.isCurrent, this.tabCategory, ", tabCategory=", ")", dv9.o("HallSecondChannelTag(tagId=", this.tagId, ", tagName=", this.tagName, ", isCurrent="));
    }

    public HallSecondChannelTag(@Nullable String str, @Nullable String str2, int i2, int i3) {
        this.tagId = str;
        this.tagName = str2;
        this.isCurrent = i2;
        this.tabCategory = i3;
    }

    public HallSecondChannelTag() {
        this(null, null, 0, 0, 15, null);
    }
}
