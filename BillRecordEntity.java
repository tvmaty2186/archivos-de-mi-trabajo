package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/bean/BillRecordEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "filter", "", "Lcom/newleaf/app/android/victor/bean/BillFilterInfo;", "lists", "Lcom/newleaf/app/android/victor/bean/BillRecordInfo;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getFilter", "()Ljava/util/List;", "getLists", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BillRecordEntity extends BaseBean {

    @Nullable
    private final List<BillFilterInfo> filter;

    @Nullable
    private final List<BillRecordInfo> lists;

    public /* synthetic */ BillRecordEntity(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillRecordEntity copy$default(BillRecordEntity billRecordEntity, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = billRecordEntity.filter;
        }
        if ((i2 & 2) != 0) {
            list2 = billRecordEntity.lists;
        }
        return billRecordEntity.copy(list, list2);
    }

    @Nullable
    public final List<BillFilterInfo> component1() {
        return this.filter;
    }

    @Nullable
    public final List<BillRecordInfo> component2() {
        return this.lists;
    }

    @NotNull
    public final BillRecordEntity copy(@Nullable List<BillFilterInfo> filter, @Nullable List<BillRecordInfo> lists) {
        return new BillRecordEntity(filter, lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillRecordEntity)) {
            return false;
        }
        BillRecordEntity billRecordEntity = (BillRecordEntity) other;
        return Intrinsics.b(this.filter, billRecordEntity.filter) && Intrinsics.b(this.lists, billRecordEntity.lists);
    }

    @Nullable
    public final List<BillFilterInfo> getFilter() {
        return this.filter;
    }

    @Nullable
    public final List<BillRecordInfo> getLists() {
        return this.lists;
    }

    public int hashCode() {
        List<BillFilterInfo> list = this.filter;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<BillRecordInfo> list2 = this.lists;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BillRecordEntity(filter=" + this.filter + ", lists=" + this.lists + ")";
    }

    public BillRecordEntity(@Nullable List<BillFilterInfo> list, @Nullable List<BillRecordInfo> list2) {
        this.filter = list;
        this.lists = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BillRecordEntity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
