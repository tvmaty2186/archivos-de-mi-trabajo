package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J)\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/bean/ThirdPayDiscount;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "discount", "", "count_down", "", "thirdDiscount_count_show", "", "<init>", "(Ljava/lang/String;JZ)V", "getDiscount", "()Ljava/lang/String;", "setDiscount", "(Ljava/lang/String;)V", "getCount_down", "()J", "setCount_down", "(J)V", "getThirdDiscount_count_show", "()Z", "setThirdDiscount_count_show", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThirdPayDiscount extends BaseBean {
    private long count_down;

    @Nullable
    private String discount;
    private boolean thirdDiscount_count_show;

    public /* synthetic */ ThirdPayDiscount(String str, long j, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j, (i2 & 4) != 0 ? false : z);
    }

    public static /* synthetic */ ThirdPayDiscount copy$default(ThirdPayDiscount thirdPayDiscount, String str, long j, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = thirdPayDiscount.discount;
        }
        if ((i2 & 2) != 0) {
            j = thirdPayDiscount.count_down;
        }
        if ((i2 & 4) != 0) {
            z = thirdPayDiscount.thirdDiscount_count_show;
        }
        return thirdPayDiscount.copy(str, j, z);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDiscount() {
        return this.discount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCount_down() {
        return this.count_down;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getThirdDiscount_count_show() {
        return this.thirdDiscount_count_show;
    }

    @NotNull
    public final ThirdPayDiscount copy(@Nullable String discount, long count_down, boolean thirdDiscount_count_show) {
        return new ThirdPayDiscount(discount, count_down, thirdDiscount_count_show);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdPayDiscount)) {
            return false;
        }
        ThirdPayDiscount thirdPayDiscount = (ThirdPayDiscount) other;
        return Intrinsics.b(this.discount, thirdPayDiscount.discount) && this.count_down == thirdPayDiscount.count_down && this.thirdDiscount_count_show == thirdPayDiscount.thirdDiscount_count_show;
    }

    public final long getCount_down() {
        return this.count_down;
    }

    @Nullable
    public final String getDiscount() {
        return this.discount;
    }

    public final boolean getThirdDiscount_count_show() {
        return this.thirdDiscount_count_show;
    }

    public int hashCode() {
        String str = this.discount;
        return Boolean.hashCode(this.thirdDiscount_count_show) + y02.c((str == null ? 0 : str.hashCode()) * 31, 31, this.count_down);
    }

    public final void setCount_down(long j) {
        this.count_down = j;
    }

    public final void setDiscount(@Nullable String str) {
        this.discount = str;
    }

    public final void setThirdDiscount_count_show(boolean z) {
        this.thirdDiscount_count_show = z;
    }

    @NotNull
    public String toString() {
        return "ThirdPayDiscount(discount=" + this.discount + ", count_down=" + this.count_down + ", thirdDiscount_count_show=" + this.thirdDiscount_count_show + ")";
    }

    public ThirdPayDiscount(@Nullable String str, long j, boolean z) {
        this.discount = str;
        this.count_down = j;
        this.thirdDiscount_count_show = z;
    }

    public ThirdPayDiscount() {
        this(null, 0L, false, 7, null);
    }
}
