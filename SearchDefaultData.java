package com.newleaf.app.android.victor.search;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/search/SearchDefaultData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagName", "", "bankName", "tagData", "", "Lcom/newleaf/app/android/victor/search/SearchTagItem;", "bookRankData", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTagName", "()Ljava/lang/String;", "getBankName", "getTagData", "()Ljava/util/List;", "getBookRankData", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SearchDefaultData extends BaseBean {

    @SerializedName("bank_name")
    @Nullable
    private final String bankName;

    @SerializedName("book_rank_data")
    @Nullable
    private final List<HallBookBean> bookRankData;

    @SerializedName("tag_data")
    @Nullable
    private final List<SearchTagItem> tagData;

    @SerializedName("tag_name")
    @Nullable
    private final String tagName;

    public SearchDefaultData(@Nullable String str, @Nullable String str2, @Nullable List<SearchTagItem> list, @Nullable List<HallBookBean> list2) {
        this.tagName = str;
        this.bankName = str2;
        this.tagData = list;
        this.bookRankData = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchDefaultData copy$default(SearchDefaultData searchDefaultData, String str, String str2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = searchDefaultData.tagName;
        }
        if ((i2 & 2) != 0) {
            str2 = searchDefaultData.bankName;
        }
        if ((i2 & 4) != 0) {
            list = searchDefaultData.tagData;
        }
        if ((i2 & 8) != 0) {
            list2 = searchDefaultData.bookRankData;
        }
        return searchDefaultData.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagName() {
        return this.tagName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    @Nullable
    public final List<SearchTagItem> component3() {
        return this.tagData;
    }

    @Nullable
    public final List<HallBookBean> component4() {
        return this.bookRankData;
    }

    @NotNull
    public final SearchDefaultData copy(@Nullable String tagName, @Nullable String bankName, @Nullable List<SearchTagItem> tagData, @Nullable List<HallBookBean> bookRankData) {
        return new SearchDefaultData(tagName, bankName, tagData, bookRankData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchDefaultData)) {
            return false;
        }
        SearchDefaultData searchDefaultData = (SearchDefaultData) other;
        return Intrinsics.b(this.tagName, searchDefaultData.tagName) && Intrinsics.b(this.bankName, searchDefaultData.bankName) && Intrinsics.b(this.tagData, searchDefaultData.tagData) && Intrinsics.b(this.bookRankData, searchDefaultData.bookRankData);
    }

    @Nullable
    public final String getBankName() {
        return this.bankName;
    }

    @Nullable
    public final List<HallBookBean> getBookRankData() {
        return this.bookRankData;
    }

    @Nullable
    public final List<SearchTagItem> getTagData() {
        return this.tagData;
    }

    @Nullable
    public final String getTagName() {
        return this.tagName;
    }

    public int hashCode() {
        String str = this.tagName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bankName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SearchTagItem> list = this.tagData;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<HallBookBean> list2 = this.bookRankData;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.tagName;
        String str2 = this.bankName;
        List<SearchTagItem> list = this.tagData;
        List<HallBookBean> list2 = this.bookRankData;
        StringBuilder sbO = dv9.o("SearchDefaultData(tagName=", str, ", bankName=", str2, ", tagData=");
        sbO.append(list);
        sbO.append(", bookRankData=");
        sbO.append(list2);
        sbO.append(")");
        return sbO.toString();
    }
}
