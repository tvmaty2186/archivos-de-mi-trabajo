package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/DrainageBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "chapter_ids", "", "", "drainage_books", "Lcom/newleaf/app/android/victor/player/bean/DrainageBook;", "start_seconds", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getChapter_ids", "()Ljava/util/List;", "setChapter_ids", "(Ljava/util/List;)V", "getDrainage_books", "setDrainage_books", "getStart_seconds", "()I", "setStart_seconds", "(I)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DrainageBean extends BaseBean {

    @NotNull
    private List<Integer> chapter_ids;

    @NotNull
    private List<DrainageBook> drainage_books;
    private int start_seconds;

    public DrainageBean(@NotNull List<Integer> list, @NotNull List<DrainageBook> list2, int i2) {
        list.getClass();
        list2.getClass();
        this.chapter_ids = list;
        this.drainage_books = list2;
        this.start_seconds = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrainageBean copy$default(DrainageBean drainageBean, List list, List list2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = drainageBean.chapter_ids;
        }
        if ((i3 & 2) != 0) {
            list2 = drainageBean.drainage_books;
        }
        if ((i3 & 4) != 0) {
            i2 = drainageBean.start_seconds;
        }
        return drainageBean.copy(list, list2, i2);
    }

    @NotNull
    public final List<Integer> component1() {
        return this.chapter_ids;
    }

    @NotNull
    public final List<DrainageBook> component2() {
        return this.drainage_books;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStart_seconds() {
        return this.start_seconds;
    }

    @NotNull
    public final DrainageBean copy(@NotNull List<Integer> chapter_ids, @NotNull List<DrainageBook> drainage_books, int start_seconds) {
        chapter_ids.getClass();
        drainage_books.getClass();
        return new DrainageBean(chapter_ids, drainage_books, start_seconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrainageBean)) {
            return false;
        }
        DrainageBean drainageBean = (DrainageBean) other;
        return Intrinsics.b(this.chapter_ids, drainageBean.chapter_ids) && Intrinsics.b(this.drainage_books, drainageBean.drainage_books) && this.start_seconds == drainageBean.start_seconds;
    }

    @NotNull
    public final List<Integer> getChapter_ids() {
        return this.chapter_ids;
    }

    @NotNull
    public final List<DrainageBook> getDrainage_books() {
        return this.drainage_books;
    }

    public final int getStart_seconds() {
        return this.start_seconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.start_seconds) + dv9.a(this.chapter_ids.hashCode() * 31, 31, this.drainage_books);
    }

    public final void setChapter_ids(@NotNull List<Integer> list) {
        list.getClass();
        this.chapter_ids = list;
    }

    public final void setDrainage_books(@NotNull List<DrainageBook> list) {
        list.getClass();
        this.drainage_books = list;
    }

    public final void setStart_seconds(int i2) {
        this.start_seconds = i2;
    }

    @NotNull
    public String toString() {
        List<Integer> list = this.chapter_ids;
        List<DrainageBook> list2 = this.drainage_books;
        int i2 = this.start_seconds;
        StringBuilder sb = new StringBuilder("DrainageBean(chapter_ids=");
        sb.append(list);
        sb.append(", drainage_books=");
        sb.append(list2);
        sb.append(", start_seconds=");
        return js1.k(sb, ")", i2);
    }
}
