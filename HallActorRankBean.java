package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallActorRankBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rank", "", "actor_id", "", "actor_name", "actor_pic", "book_num", "fans_num", "heat_value", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJ)V", "getRank", "()I", "getActor_id", "()Ljava/lang/String;", "getActor_name", "getActor_pic", "getBook_num", "getFans_num", "getHeat_value", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallActorRankBean extends BaseBean {

    @Nullable
    private final String actor_id;

    @Nullable
    private final String actor_name;

    @Nullable
    private final String actor_pic;
    private final int book_num;
    private final int fans_num;
    private final long heat_value;
    private final int rank;

    public /* synthetic */ HallActorRankBean(int i2, String str, String str2, String str3, int i3, int i4, long j, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? null : str, (i5 & 4) != 0 ? null : str2, (i5 & 8) != 0 ? null : str3, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? 0 : i4, (i5 & 64) != 0 ? 0L : j);
    }

    public static /* synthetic */ HallActorRankBean copy$default(HallActorRankBean hallActorRankBean, int i2, String str, String str2, String str3, int i3, int i4, long j, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = hallActorRankBean.rank;
        }
        if ((i5 & 2) != 0) {
            str = hallActorRankBean.actor_id;
        }
        if ((i5 & 4) != 0) {
            str2 = hallActorRankBean.actor_name;
        }
        if ((i5 & 8) != 0) {
            str3 = hallActorRankBean.actor_pic;
        }
        if ((i5 & 16) != 0) {
            i3 = hallActorRankBean.book_num;
        }
        if ((i5 & 32) != 0) {
            i4 = hallActorRankBean.fans_num;
        }
        if ((i5 & 64) != 0) {
            j = hallActorRankBean.heat_value;
        }
        long j2 = j;
        int i6 = i3;
        int i7 = i4;
        return hallActorRankBean.copy(i2, str, str2, str3, i6, i7, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActor_id() {
        return this.actor_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActor_name() {
        return this.actor_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActor_pic() {
        return this.actor_pic;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBook_num() {
        return this.book_num;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFans_num() {
        return this.fans_num;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getHeat_value() {
        return this.heat_value;
    }

    @NotNull
    public final HallActorRankBean copy(int rank, @Nullable String actor_id, @Nullable String actor_name, @Nullable String actor_pic, int book_num, int fans_num, long heat_value) {
        return new HallActorRankBean(rank, actor_id, actor_name, actor_pic, book_num, fans_num, heat_value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallActorRankBean)) {
            return false;
        }
        HallActorRankBean hallActorRankBean = (HallActorRankBean) other;
        return this.rank == hallActorRankBean.rank && Intrinsics.b(this.actor_id, hallActorRankBean.actor_id) && Intrinsics.b(this.actor_name, hallActorRankBean.actor_name) && Intrinsics.b(this.actor_pic, hallActorRankBean.actor_pic) && this.book_num == hallActorRankBean.book_num && this.fans_num == hallActorRankBean.fans_num && this.heat_value == hallActorRankBean.heat_value;
    }

    @Nullable
    public final String getActor_id() {
        return this.actor_id;
    }

    @Nullable
    public final String getActor_name() {
        return this.actor_name;
    }

    @Nullable
    public final String getActor_pic() {
        return this.actor_pic;
    }

    public final int getBook_num() {
        return this.book_num;
    }

    public final int getFans_num() {
        return this.fans_num;
    }

    public final long getHeat_value() {
        return this.heat_value;
    }

    public final int getRank() {
        return this.rank;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.rank) * 31;
        String str = this.actor_id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actor_name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actor_pic;
        return Long.hashCode(this.heat_value) + ij6.d(this.fans_num, ij6.d(this.book_num, (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.rank;
        String str = this.actor_id;
        String str2 = this.actor_name;
        String str3 = this.actor_pic;
        int i3 = this.book_num;
        int i4 = this.fans_num;
        long j = this.heat_value;
        StringBuilder sbN = dv9.n(i2, "HallActorRankBean(rank=", ", actor_id=", str, ", actor_name=");
        dv9.x(sbN, str2, ", actor_pic=", str3, ", book_num=");
        dv9.r(i3, i4, ", fans_num=", ", heat_value=", sbN);
        return jl5.g(j, ")", sbN);
    }

    public HallActorRankBean(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, int i3, int i4, long j) {
        this.rank = i2;
        this.actor_id = str;
        this.actor_name = str2;
        this.actor_pic = str3;
        this.book_num = i3;
        this.fans_num = i4;
        this.heat_value = j;
    }

    public HallActorRankBean() {
        this(0, null, null, null, 0, 0, 0L, 127, null);
    }
}
