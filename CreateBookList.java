package com.newleaf.app.android.victor.upload;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/upload/CreateBookList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "lists", "", "Lcom/newleaf/app/android/victor/upload/CreateBookListBean;", "<init>", "(Ljava/util/List;)V", "getLists", "()Ljava/util/List;", "setLists", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateBookList extends BaseBean {

    @NotNull
    private List<CreateBookListBean> lists;

    public CreateBookList(@NotNull List<CreateBookListBean> list) {
        list.getClass();
        this.lists = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateBookList copy$default(CreateBookList createBookList, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = createBookList.lists;
        }
        return createBookList.copy(list);
    }

    @NotNull
    public final List<CreateBookListBean> component1() {
        return this.lists;
    }

    @NotNull
    public final CreateBookList copy(@NotNull List<CreateBookListBean> lists) {
        lists.getClass();
        return new CreateBookList(lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreateBookList) && Intrinsics.b(this.lists, ((CreateBookList) other).lists);
    }

    @NotNull
    public final List<CreateBookListBean> getLists() {
        return this.lists;
    }

    public int hashCode() {
        return this.lists.hashCode();
    }

    public final void setLists(@NotNull List<CreateBookListBean> list) {
        list.getClass();
        this.lists = list;
    }

    @NotNull
    public String toString() {
        return qub.g("CreateBookList(lists=", ")", this.lists);
    }
}
