package com.newleaf.app.android.victor.bean;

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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/LotteryTriggerBook;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "select_type", "", "book_sources", "", "book_ids", "", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "getSelect_type", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBook_sources", "()Ljava/util/List;", "getBook_ids", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/newleaf/app/android/victor/bean/LotteryTriggerBook;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryTriggerBook extends BaseBean {

    @Nullable
    private final List<String> book_ids;

    @Nullable
    private final List<Integer> book_sources;

    @Nullable
    private final Integer select_type;

    public /* synthetic */ LotteryTriggerBook(Integer num, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : list, (i2 & 4) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LotteryTriggerBook copy$default(LotteryTriggerBook lotteryTriggerBook, Integer num, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = lotteryTriggerBook.select_type;
        }
        if ((i2 & 2) != 0) {
            list = lotteryTriggerBook.book_sources;
        }
        if ((i2 & 4) != 0) {
            list2 = lotteryTriggerBook.book_ids;
        }
        return lotteryTriggerBook.copy(num, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSelect_type() {
        return this.select_type;
    }

    @Nullable
    public final List<Integer> component2() {
        return this.book_sources;
    }

    @Nullable
    public final List<String> component3() {
        return this.book_ids;
    }

    @NotNull
    public final LotteryTriggerBook copy(@Nullable Integer select_type, @Nullable List<Integer> book_sources, @Nullable List<String> book_ids) {
        return new LotteryTriggerBook(select_type, book_sources, book_ids);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryTriggerBook)) {
            return false;
        }
        LotteryTriggerBook lotteryTriggerBook = (LotteryTriggerBook) other;
        return Intrinsics.b(this.select_type, lotteryTriggerBook.select_type) && Intrinsics.b(this.book_sources, lotteryTriggerBook.book_sources) && Intrinsics.b(this.book_ids, lotteryTriggerBook.book_ids);
    }

    @Nullable
    public final List<String> getBook_ids() {
        return this.book_ids;
    }

    @Nullable
    public final List<Integer> getBook_sources() {
        return this.book_sources;
    }

    @Nullable
    public final Integer getSelect_type() {
        return this.select_type;
    }

    public int hashCode() {
        Integer num = this.select_type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.book_sources;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.book_ids;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.select_type;
        List<Integer> list = this.book_sources;
        List<String> list2 = this.book_ids;
        StringBuilder sb = new StringBuilder("LotteryTriggerBook(select_type=");
        sb.append(num);
        sb.append(", book_sources=");
        sb.append(list);
        sb.append(", book_ids=");
        return dv9.m(sb, list2, ")");
    }

    public LotteryTriggerBook(@Nullable Integer num, @Nullable List<Integer> list, @Nullable List<String> list2) {
        this.select_type = num;
        this.book_sources = list;
        this.book_ids = list2;
    }

    public LotteryTriggerBook() {
        this(null, null, null, 7, null);
    }
}
