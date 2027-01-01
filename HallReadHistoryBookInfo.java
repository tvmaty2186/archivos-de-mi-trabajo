package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J'\u0010\f\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R.\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallReadHistoryBookInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "books", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/hall/bean/HallBookBean;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getBooks", "()Ljava/util/ArrayList;", "setBooks", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallReadHistoryBookInfo extends BaseBean {

    @Nullable
    private ArrayList<HallBookBean> books;

    public /* synthetic */ HallReadHistoryBookInfo(ArrayList arrayList, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HallReadHistoryBookInfo copy$default(HallReadHistoryBookInfo hallReadHistoryBookInfo, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = hallReadHistoryBookInfo.books;
        }
        return hallReadHistoryBookInfo.copy(arrayList);
    }

    @Nullable
    public final ArrayList<HallBookBean> component1() {
        return this.books;
    }

    @NotNull
    public final HallReadHistoryBookInfo copy(@Nullable ArrayList<HallBookBean> books) {
        return new HallReadHistoryBookInfo(books);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HallReadHistoryBookInfo) && Intrinsics.b(this.books, ((HallReadHistoryBookInfo) other).books);
    }

    @Nullable
    public final ArrayList<HallBookBean> getBooks() {
        return this.books;
    }

    public int hashCode() {
        ArrayList<HallBookBean> arrayList = this.books;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public final void setBooks(@Nullable ArrayList<HallBookBean> arrayList) {
        this.books = arrayList;
    }

    @NotNull
    public String toString() {
        return "HallReadHistoryBookInfo(books=" + this.books + ")";
    }

    public HallReadHistoryBookInfo(@Nullable ArrayList<HallBookBean> arrayList) {
        this.books = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HallReadHistoryBookInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
