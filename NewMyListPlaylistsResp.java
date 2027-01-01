package com.newleaf.app.android.victor.library.bean;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/NewMyListPlaylistsResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFinished", "", "emptyText", "", "lists", "", "Lcom/newleaf/app/android/victor/library/bean/NewMyListPlaylistInfo;", "total", "<init>", "(ILjava/lang/String;Ljava/util/List;I)V", "()I", "getEmptyText", "()Ljava/lang/String;", "getLists", "()Ljava/util/List;", "getTotal", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NewMyListPlaylistsResp extends BaseBean {

    @SerializedName("empty_text")
    @Nullable
    private final String emptyText;

    @SerializedName("is_finished")
    private final int isFinished;

    @Nullable
    private final List<NewMyListPlaylistInfo> lists;
    private final int total;

    public /* synthetic */ NewMyListPlaylistsResp(int i2, String str, List list, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 1 : i2, (i4 & 2) != 0 ? null : str, (i4 & 4) != 0 ? null : list, (i4 & 8) != 0 ? 0 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewMyListPlaylistsResp copy$default(NewMyListPlaylistsResp newMyListPlaylistsResp, int i2, String str, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = newMyListPlaylistsResp.isFinished;
        }
        if ((i4 & 2) != 0) {
            str = newMyListPlaylistsResp.emptyText;
        }
        if ((i4 & 4) != 0) {
            list = newMyListPlaylistsResp.lists;
        }
        if ((i4 & 8) != 0) {
            i3 = newMyListPlaylistsResp.total;
        }
        return newMyListPlaylistsResp.copy(i2, str, list, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyText() {
        return this.emptyText;
    }

    @Nullable
    public final List<NewMyListPlaylistInfo> component3() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final NewMyListPlaylistsResp copy(int isFinished, @Nullable String emptyText, @Nullable List<NewMyListPlaylistInfo> lists, int total) {
        return new NewMyListPlaylistsResp(isFinished, emptyText, lists, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMyListPlaylistsResp)) {
            return false;
        }
        NewMyListPlaylistsResp newMyListPlaylistsResp = (NewMyListPlaylistsResp) other;
        return this.isFinished == newMyListPlaylistsResp.isFinished && Intrinsics.b(this.emptyText, newMyListPlaylistsResp.emptyText) && Intrinsics.b(this.lists, newMyListPlaylistsResp.lists) && this.total == newMyListPlaylistsResp.total;
    }

    @Nullable
    public final String getEmptyText() {
        return this.emptyText;
    }

    @Nullable
    public final List<NewMyListPlaylistInfo> getLists() {
        return this.lists;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isFinished) * 31;
        String str = this.emptyText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<NewMyListPlaylistInfo> list = this.lists;
        return Integer.hashCode(this.total) + ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public String toString() {
        int i2 = this.isFinished;
        String str = this.emptyText;
        List<NewMyListPlaylistInfo> list = this.lists;
        int i3 = this.total;
        StringBuilder sbN = dv9.n(i2, "NewMyListPlaylistsResp(isFinished=", ", emptyText=", str, ", lists=");
        sbN.append(list);
        sbN.append(", total=");
        sbN.append(i3);
        sbN.append(")");
        return sbN.toString();
    }

    public NewMyListPlaylistsResp(int i2, @Nullable String str, @Nullable List<NewMyListPlaylistInfo> list, int i3) {
        this.isFinished = i2;
        this.emptyText = str;
        this.lists = list;
        this.total = i3;
    }

    public NewMyListPlaylistsResp() {
        this(0, null, null, 0, 15, null);
    }
}
