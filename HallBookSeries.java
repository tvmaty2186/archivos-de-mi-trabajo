package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import defpackage.dv9;
import defpackage.ij6;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0085\u0001\u0010&\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0004HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallBookSeries;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "gradient_list", "", "", "list_gradient_list", "bk_color", "name", "title", "id", "count", "", "list", "Lcom/newleaf/app/android/victor/player/bean/BookDetailSeriesItem;", "sort_name", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getGradient_list", "()Ljava/util/List;", "getList_gradient_list", "getBk_color", "()Ljava/lang/String;", "getName", "getTitle", "getId", "getCount", "()I", "getList", "getSort_name", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallBookSeries extends BaseBean {

    @Nullable
    private final String bk_color;
    private final int count;

    @Nullable
    private final List<String> gradient_list;

    @Nullable
    private final String id;

    @Nullable
    private final List<BookDetailSeriesItem> list;

    @Nullable
    private final List<String> list_gradient_list;

    @Nullable
    private final String name;

    @SerializedName("book_name")
    @Nullable
    private final String sort_name;

    @Nullable
    private final String title;

    public /* synthetic */ HallBookSeries(List list, List list2, String str, String str2, String str3, String str4, int i2, List list3, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : list, (i3 & 2) != 0 ? null : list2, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? null : list3, (i3 & 256) != 0 ? null : str5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallBookSeries copy$default(HallBookSeries hallBookSeries, List list, List list2, String str, String str2, String str3, String str4, int i2, List list3, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = hallBookSeries.gradient_list;
        }
        if ((i3 & 2) != 0) {
            list2 = hallBookSeries.list_gradient_list;
        }
        if ((i3 & 4) != 0) {
            str = hallBookSeries.bk_color;
        }
        if ((i3 & 8) != 0) {
            str2 = hallBookSeries.name;
        }
        if ((i3 & 16) != 0) {
            str3 = hallBookSeries.title;
        }
        if ((i3 & 32) != 0) {
            str4 = hallBookSeries.id;
        }
        if ((i3 & 64) != 0) {
            i2 = hallBookSeries.count;
        }
        if ((i3 & 128) != 0) {
            list3 = hallBookSeries.list;
        }
        if ((i3 & 256) != 0) {
            str5 = hallBookSeries.sort_name;
        }
        List list4 = list3;
        String str6 = str5;
        String str7 = str4;
        int i4 = i2;
        String str8 = str3;
        String str9 = str;
        return hallBookSeries.copy(list, list2, str9, str2, str8, str7, i4, list4, str6);
    }

    @Nullable
    public final List<String> component1() {
        return this.gradient_list;
    }

    @Nullable
    public final List<String> component2() {
        return this.list_gradient_list;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBk_color() {
        return this.bk_color;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<BookDetailSeriesItem> component8() {
        return this.list;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSort_name() {
        return this.sort_name;
    }

    @NotNull
    public final HallBookSeries copy(@Nullable List<String> gradient_list, @Nullable List<String> list_gradient_list, @Nullable String bk_color, @Nullable String name, @Nullable String title, @Nullable String id, int count, @Nullable List<BookDetailSeriesItem> list, @Nullable String sort_name) {
        return new HallBookSeries(gradient_list, list_gradient_list, bk_color, name, title, id, count, list, sort_name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallBookSeries)) {
            return false;
        }
        HallBookSeries hallBookSeries = (HallBookSeries) other;
        return Intrinsics.b(this.gradient_list, hallBookSeries.gradient_list) && Intrinsics.b(this.list_gradient_list, hallBookSeries.list_gradient_list) && Intrinsics.b(this.bk_color, hallBookSeries.bk_color) && Intrinsics.b(this.name, hallBookSeries.name) && Intrinsics.b(this.title, hallBookSeries.title) && Intrinsics.b(this.id, hallBookSeries.id) && this.count == hallBookSeries.count && Intrinsics.b(this.list, hallBookSeries.list) && Intrinsics.b(this.sort_name, hallBookSeries.sort_name);
    }

    @Nullable
    public final String getBk_color() {
        return this.bk_color;
    }

    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<String> getGradient_list() {
        return this.gradient_list;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<BookDetailSeriesItem> getList() {
        return this.list;
    }

    @Nullable
    public final List<String> getList_gradient_list() {
        return this.list_gradient_list;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSort_name() {
        return this.sort_name;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        List<String> list = this.gradient_list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.list_gradient_list;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.bk_color;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.id;
        int iD = ij6.d(this.count, (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        List<BookDetailSeriesItem> list3 = this.list;
        int iHashCode6 = (iD + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.sort_name;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        List<String> list = this.gradient_list;
        List<String> list2 = this.list_gradient_list;
        String str = this.bk_color;
        String str2 = this.name;
        String str3 = this.title;
        String str4 = this.id;
        int i2 = this.count;
        List<BookDetailSeriesItem> list3 = this.list;
        String str5 = this.sort_name;
        StringBuilder sb = new StringBuilder("HallBookSeries(gradient_list=");
        sb.append(list);
        sb.append(", list_gradient_list=");
        sb.append(list2);
        sb.append(", bk_color=");
        dv9.x(sb, str, ", name=", str2, ", title=");
        dv9.x(sb, str3, ", id=", str4, ", count=");
        sb.append(i2);
        sb.append(", list=");
        sb.append(list3);
        sb.append(", sort_name=");
        return dv9.l(sb, str5, ")");
    }

    public HallBookSeries(@Nullable List<String> list, @Nullable List<String> list2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, @Nullable List<BookDetailSeriesItem> list3, @Nullable String str5) {
        this.gradient_list = list;
        this.list_gradient_list = list2;
        this.bk_color = str;
        this.name = str2;
        this.title = str3;
        this.id = str4;
        this.count = i2;
        this.list = list3;
        this.sort_name = str5;
    }

    public HallBookSeries() {
        this(null, null, null, null, null, null, 0, null, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
    }
}
