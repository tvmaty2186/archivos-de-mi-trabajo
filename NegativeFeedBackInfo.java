package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.js1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/bean/NegativeFeedBackInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "lottie", "", "list", "", "Lcom/newleaf/app/android/victor/bean/NegativeFeedBackPanelInfo;", "title", "picList", "bookGenre", "", "asianDrama", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)V", "getLottie", "()Ljava/lang/String;", "getList", "()Ljava/util/List;", "getTitle", "getPicList", "getBookGenre", "()Ljava/util/Map;", "getAsianDrama", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NegativeFeedBackInfo extends BaseBean {

    @SerializedName("asian_drama")
    @Nullable
    private final String asianDrama;

    @SerializedName("book_genre")
    @Nullable
    private final Map<String, String> bookGenre;

    @Nullable
    private final List<NegativeFeedBackPanelInfo> list;

    @Nullable
    private final String lottie;

    @SerializedName("pic_list")
    @Nullable
    private final List<String> picList;

    @Nullable
    private final String title;

    public NegativeFeedBackInfo(String str, List list, String str2, List list2, Map map, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.INSTANCE : list, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? EmptyList.INSTANCE : list2, (i2 & 16) != 0 ? b.d() : map, (i2 & 32) != 0 ? "" : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NegativeFeedBackInfo copy$default(NegativeFeedBackInfo negativeFeedBackInfo, String str, List list, String str2, List list2, Map map, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = negativeFeedBackInfo.lottie;
        }
        if ((i2 & 2) != 0) {
            list = negativeFeedBackInfo.list;
        }
        if ((i2 & 4) != 0) {
            str2 = negativeFeedBackInfo.title;
        }
        if ((i2 & 8) != 0) {
            list2 = negativeFeedBackInfo.picList;
        }
        if ((i2 & 16) != 0) {
            map = negativeFeedBackInfo.bookGenre;
        }
        if ((i2 & 32) != 0) {
            str3 = negativeFeedBackInfo.asianDrama;
        }
        Map map2 = map;
        String str4 = str3;
        return negativeFeedBackInfo.copy(str, list, str2, list2, map2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLottie() {
        return this.lottie;
    }

    @Nullable
    public final List<NegativeFeedBackPanelInfo> component2() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final List<String> component4() {
        return this.picList;
    }

    @Nullable
    public final Map<String, String> component5() {
        return this.bookGenre;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAsianDrama() {
        return this.asianDrama;
    }

    @NotNull
    public final NegativeFeedBackInfo copy(@Nullable String lottie, @Nullable List<NegativeFeedBackPanelInfo> list, @Nullable String title, @Nullable List<String> picList, @Nullable Map<String, String> bookGenre, @Nullable String asianDrama) {
        return new NegativeFeedBackInfo(lottie, list, title, picList, bookGenre, asianDrama);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NegativeFeedBackInfo)) {
            return false;
        }
        NegativeFeedBackInfo negativeFeedBackInfo = (NegativeFeedBackInfo) other;
        return Intrinsics.b(this.lottie, negativeFeedBackInfo.lottie) && Intrinsics.b(this.list, negativeFeedBackInfo.list) && Intrinsics.b(this.title, negativeFeedBackInfo.title) && Intrinsics.b(this.picList, negativeFeedBackInfo.picList) && Intrinsics.b(this.bookGenre, negativeFeedBackInfo.bookGenre) && Intrinsics.b(this.asianDrama, negativeFeedBackInfo.asianDrama);
    }

    @Nullable
    public final String getAsianDrama() {
        return this.asianDrama;
    }

    @Nullable
    public final Map<String, String> getBookGenre() {
        return this.bookGenre;
    }

    @Nullable
    public final List<NegativeFeedBackPanelInfo> getList() {
        return this.list;
    }

    @Nullable
    public final String getLottie() {
        return this.lottie;
    }

    @Nullable
    public final List<String> getPicList() {
        return this.picList;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.lottie;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NegativeFeedBackPanelInfo> list = this.list;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.picList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, String> map = this.bookGenre;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.asianDrama;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.lottie;
        List<NegativeFeedBackPanelInfo> list = this.list;
        String str2 = this.title;
        List<String> list2 = this.picList;
        Map<String, String> map = this.bookGenre;
        String str3 = this.asianDrama;
        StringBuilder sb = new StringBuilder("NegativeFeedBackInfo(lottie=");
        sb.append(str);
        sb.append(", list=");
        sb.append(list);
        sb.append(", title=");
        js1.t(sb, str2, ", picList=", list2, ", bookGenre=");
        sb.append(map);
        sb.append(", asianDrama=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public NegativeFeedBackInfo(@Nullable String str, @Nullable List<NegativeFeedBackPanelInfo> list, @Nullable String str2, @Nullable List<String> list2, @Nullable Map<String, String> map, @Nullable String str3) {
        this.lottie = str;
        this.list = list;
        this.title = str2;
        this.picList = list2;
        this.bookGenre = map;
        this.asianDrama = str3;
    }

    public NegativeFeedBackInfo() {
        this(null, null, null, null, null, null, 63, null);
    }
}
