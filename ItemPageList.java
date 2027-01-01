package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ItemPageList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "tagId", "", "isFinished", "", "show_session_id", "books", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "actor_rank_list", "Lcom/newleaf/app/android/victor/hall/bean/HallActorRankBean;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTagId", "()Ljava/lang/String;", "()I", "getShow_session_id", "setShow_session_id", "(Ljava/lang/String;)V", "getBooks", "()Ljava/util/List;", "getActor_rank_list", "rankingItems", "", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemPageList extends BaseBean {

    @Nullable
    private final List<HallActorRankBean> actor_rank_list;

    @Nullable
    private final List<HallBookBean> books;

    @SerializedName("is_finished")
    private final int isFinished;

    @Nullable
    private String show_session_id;

    @SerializedName("tag_id")
    @Nullable
    private final String tagId;

    public /* synthetic */ ItemPageList(String str, int i2, String str2, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemPageList copy$default(ItemPageList itemPageList, String str, int i2, String str2, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = itemPageList.tagId;
        }
        if ((i3 & 2) != 0) {
            i2 = itemPageList.isFinished;
        }
        if ((i3 & 4) != 0) {
            str2 = itemPageList.show_session_id;
        }
        if ((i3 & 8) != 0) {
            list = itemPageList.books;
        }
        if ((i3 & 16) != 0) {
            list2 = itemPageList.actor_rank_list;
        }
        List list3 = list2;
        String str3 = str2;
        return itemPageList.copy(str, i2, str3, list, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTagId() {
        return this.tagId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @Nullable
    public final List<HallBookBean> component4() {
        return this.books;
    }

    @Nullable
    public final List<HallActorRankBean> component5() {
        return this.actor_rank_list;
    }

    @NotNull
    public final ItemPageList copy(@Nullable String tagId, int isFinished, @Nullable String show_session_id, @Nullable List<HallBookBean> books, @Nullable List<HallActorRankBean> actor_rank_list) {
        return new ItemPageList(tagId, isFinished, show_session_id, books, actor_rank_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemPageList)) {
            return false;
        }
        ItemPageList itemPageList = (ItemPageList) other;
        return Intrinsics.b(this.tagId, itemPageList.tagId) && this.isFinished == itemPageList.isFinished && Intrinsics.b(this.show_session_id, itemPageList.show_session_id) && Intrinsics.b(this.books, itemPageList.books) && Intrinsics.b(this.actor_rank_list, itemPageList.actor_rank_list);
    }

    @Nullable
    public final List<HallActorRankBean> getActor_rank_list() {
        return this.actor_rank_list;
    }

    @Nullable
    public final List<HallBookBean> getBooks() {
        return this.books;
    }

    @Nullable
    public final String getShow_session_id() {
        return this.show_session_id;
    }

    @Nullable
    public final String getTagId() {
        return this.tagId;
    }

    public int hashCode() {
        String str = this.tagId;
        int iD = ij6.d(this.isFinished, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.show_session_id;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<HallBookBean> list = this.books;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<HallActorRankBean> list2 = this.actor_rank_list;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public final List<Object> rankingItems() {
        List<HallActorRankBean> list = this.actor_rank_list;
        if (list != null) {
            return list;
        }
        List<HallBookBean> list2 = this.books;
        return list2 == null ? EmptyList.INSTANCE : list2;
    }

    public final void setShow_session_id(@Nullable String str) {
        this.show_session_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.tagId;
        int i2 = this.isFinished;
        String str2 = this.show_session_id;
        List<HallBookBean> list = this.books;
        List<HallActorRankBean> list2 = this.actor_rank_list;
        StringBuilder sbL = v10.l(i2, "ItemPageList(tagId=", str, ", isFinished=", ", show_session_id=");
        js1.t(sbL, str2, ", books=", list, ", actor_rank_list=");
        return dv9.m(sbL, list2, ")");
    }

    public ItemPageList(@Nullable String str, int i2, @Nullable String str2, @Nullable List<HallBookBean> list, @Nullable List<HallActorRankBean> list2) {
        this.tagId = str;
        this.isFinished = i2;
        this.show_session_id = str2;
        this.books = list;
        this.actor_rank_list = list2;
    }
}
