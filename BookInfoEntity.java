package com.newleaf.app.android.victor.actor.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/actor/bean/BookInfoEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "count", "", "books", "", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getCount", "()I", "getBooks", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookInfoEntity extends BaseBean {

    @SerializedName("book_list")
    @Nullable
    private final List<HallBookBean> books;
    private final int count;

    @NotNull
    private final String title;

    public BookInfoEntity(@NotNull String str, int i2, @Nullable List<HallBookBean> list) {
        str.getClass();
        this.title = str;
        this.count = i2;
        this.books = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookInfoEntity copy$default(BookInfoEntity bookInfoEntity, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bookInfoEntity.title;
        }
        if ((i3 & 2) != 0) {
            i2 = bookInfoEntity.count;
        }
        if ((i3 & 4) != 0) {
            list = bookInfoEntity.books;
        }
        return bookInfoEntity.copy(str, i2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @Nullable
    public final List<HallBookBean> component3() {
        return this.books;
    }

    @NotNull
    public final BookInfoEntity copy(@NotNull String title, int count, @Nullable List<HallBookBean> books) {
        title.getClass();
        return new BookInfoEntity(title, count, books);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookInfoEntity)) {
            return false;
        }
        BookInfoEntity bookInfoEntity = (BookInfoEntity) other;
        return Intrinsics.b(this.title, bookInfoEntity.title) && this.count == bookInfoEntity.count && Intrinsics.b(this.books, bookInfoEntity.books);
    }

    @Nullable
    public final List<HallBookBean> getBooks() {
        return this.books;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iD = ij6.d(this.count, this.title.hashCode() * 31, 31);
        List<HallBookBean> list = this.books;
        return iD + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.title;
        int i2 = this.count;
        return dv9.m(v10.l(i2, "BookInfoEntity(title=", str, ", count=", ", books="), this.books, ")");
    }
}
