package com.newleaf.app.android.victor.library.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/MyListBooksResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "lists", "", "Lcom/newleaf/app/android/victor/library/bean/LibraryBookBean;", "total", "", "is_finished", "<init>", "(Ljava/util/List;II)V", "getLists", "()Ljava/util/List;", "getTotal", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyListBooksResp extends BaseBean {
    private final int is_finished;

    @Nullable
    private final List<LibraryBookBean> lists;
    private final int total;

    public /* synthetic */ MyListBooksResp(List list, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : list, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 1 : i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyListBooksResp copy$default(MyListBooksResp myListBooksResp, List list, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = myListBooksResp.lists;
        }
        if ((i4 & 2) != 0) {
            i2 = myListBooksResp.total;
        }
        if ((i4 & 4) != 0) {
            i3 = myListBooksResp.is_finished;
        }
        return myListBooksResp.copy(list, i2, i3);
    }

    @Nullable
    public final List<LibraryBookBean> component1() {
        return this.lists;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIs_finished() {
        return this.is_finished;
    }

    @NotNull
    public final MyListBooksResp copy(@Nullable List<LibraryBookBean> lists, int total, int is_finished) {
        return new MyListBooksResp(lists, total, is_finished);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyListBooksResp)) {
            return false;
        }
        MyListBooksResp myListBooksResp = (MyListBooksResp) other;
        return Intrinsics.b(this.lists, myListBooksResp.lists) && this.total == myListBooksResp.total && this.is_finished == myListBooksResp.is_finished;
    }

    @Nullable
    public final List<LibraryBookBean> getLists() {
        return this.lists;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<LibraryBookBean> list = this.lists;
        return Integer.hashCode(this.is_finished) + ij6.d(this.total, (list == null ? 0 : list.hashCode()) * 31, 31);
    }

    public final int is_finished() {
        return this.is_finished;
    }

    @NotNull
    public String toString() {
        List<LibraryBookBean> list = this.lists;
        int i2 = this.total;
        int i3 = this.is_finished;
        StringBuilder sb = new StringBuilder("MyListBooksResp(lists=");
        sb.append(list);
        sb.append(", total=");
        sb.append(i2);
        sb.append(", is_finished=");
        return js1.k(sb, ")", i3);
    }

    public MyListBooksResp(@Nullable List<LibraryBookBean> list, int i2, int i3) {
        this.lists = list;
        this.total = i2;
        this.is_finished = i3;
    }

    public MyListBooksResp() {
        this(null, 0, 0, 7, null);
    }
}
