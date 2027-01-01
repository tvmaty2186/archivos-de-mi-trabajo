package com.newleaf.app.android.victor.search;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.ij6;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchTagItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", Keys.WebAuth.QUERY_LANGUAGE, "", "tagType", "", "tagId", "tagName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLang", "()Ljava/lang/String;", "getTagType", "()I", "getTagId", "getTagName", RequestParameters.POSITION, "getPosition", "setPosition", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SearchTagItem extends BaseBean {

    @SerializedName(Keys.WebAuth.QUERY_LANGUAGE)
    @Nullable
    private final String lang;

    @Expose(deserialize = false, serialize = false)
    private int position = 1;

    @SerializedName("tag_id")
    @Nullable
    private final String tagId;

    @SerializedName("tag_name")
    @Nullable
    private final String tagName;

    @SerializedName("tag_type")
    private final int tagType;

    public SearchTagItem(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3) {
        this.lang = str;
        this.tagType = i2;
        this.tagId = str2;
        this.tagName = str3;
    }

    public static /* synthetic */ SearchTagItem copy$default(SearchTagItem searchTagItem, String str, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = searchTagItem.lang;
        }
        if ((i3 & 2) != 0) {
            i2 = searchTagItem.tagType;
        }
        if ((i3 & 4) != 0) {
            str2 = searchTagItem.tagId;
        }
        if ((i3 & 8) != 0) {
            str3 = searchTagItem.tagName;
        }
        return searchTagItem.copy(str, i2, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTagType() {
        return this.tagType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @NotNull
    public final SearchTagItem copy(@Nullable String lang, int tagType, @Nullable String tagId, @Nullable String tagName) {
        return new SearchTagItem(lang, tagType, tagId, tagName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchTagItem)) {
            return false;
        }
        SearchTagItem searchTagItem = (SearchTagItem) other;
        return Intrinsics.b(this.lang, searchTagItem.lang) && this.tagType == searchTagItem.tagType && Intrinsics.b(this.tagId, searchTagItem.tagId) && Intrinsics.b(this.tagName, searchTagItem.tagName);
    }

    @Nullable
    public final String getLang() {
        return this.lang;
    }

    public final int getPosition() {
        return this.position;
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public int hashCode() {
        String str = this.lang;
        int iD = ij6.d(this.tagType, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.tagId;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tagName;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setPosition(int i2) {
        this.position = i2;
    }

    @NotNull
    public String toString() {
        String str = this.lang;
        int i2 = this.tagType;
        return v10.j(v10.l(i2, "SearchTagItem(lang=", str, ", tagType=", ", tagId="), this.tagId, ", tagName=", this.tagName, ")");
    }
}
