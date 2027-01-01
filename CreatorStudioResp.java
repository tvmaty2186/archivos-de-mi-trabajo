package com.newleaf.app.android.victor.profile.ugcPlayList.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/CreatorStudioResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isFinished", "", "total", "lists", "", "Lcom/newleaf/app/android/victor/hall/bean/SeriesCombineInfo;", "<init>", "(IILjava/util/List;)V", "()I", "getTotal", "getLists", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreatorStudioResp extends BaseBean {

    @SerializedName("is_finished")
    private final int isFinished;

    @Nullable
    private final List<SeriesCombineInfo> lists;
    private final int total;

    public /* synthetic */ CreatorStudioResp(int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 1 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreatorStudioResp copy$default(CreatorStudioResp creatorStudioResp, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = creatorStudioResp.isFinished;
        }
        if ((i4 & 2) != 0) {
            i3 = creatorStudioResp.total;
        }
        if ((i4 & 4) != 0) {
            list = creatorStudioResp.lists;
        }
        return creatorStudioResp.copy(i2, i3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @Nullable
    public final List<SeriesCombineInfo> component3() {
        return this.lists;
    }

    @NotNull
    public final CreatorStudioResp copy(int isFinished, int total, @Nullable List<SeriesCombineInfo> lists) {
        return new CreatorStudioResp(isFinished, total, lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreatorStudioResp)) {
            return false;
        }
        CreatorStudioResp creatorStudioResp = (CreatorStudioResp) other;
        return this.isFinished == creatorStudioResp.isFinished && this.total == creatorStudioResp.total && Intrinsics.b(this.lists, creatorStudioResp.lists);
    }

    @Nullable
    public final List<SeriesCombineInfo> getLists() {
        return this.lists;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iD = ij6.d(this.total, Integer.hashCode(this.isFinished) * 31, 31);
        List<SeriesCombineInfo> list = this.lists;
        return iD + (list == null ? 0 : list.hashCode());
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public String toString() {
        int i2 = this.isFinished;
        int i3 = this.total;
        return dv9.m(jl5.m(i2, i3, "CreatorStudioResp(isFinished=", ", total=", ", lists="), this.lists, ")");
    }

    public CreatorStudioResp(int i2, int i3, @Nullable List<SeriesCombineInfo> list) {
        this.isFinished = i2;
        this.total = i3;
        this.lists = list;
    }

    public CreatorStudioResp() {
        this(0, 0, null, 7, null);
    }
}
