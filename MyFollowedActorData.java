package com.newleaf.app.android.victor.profile.actor;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/profile/actor/MyFollowedActorData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "page_no", "", "total_page", "actor_list", "", "Lcom/newleaf/app/android/victor/profile/actor/FollowedActorEntity;", "<init>", "(IILjava/util/List;)V", "getPage_no", "()I", "getTotal_page", "getActor_list", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyFollowedActorData extends BaseBean {

    @Nullable
    private final List<FollowedActorEntity> actor_list;
    private final int page_no;
    private final int total_page;

    public MyFollowedActorData(int i2, int i3, @Nullable List<FollowedActorEntity> list) {
        this.page_no = i2;
        this.total_page = i3;
        this.actor_list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyFollowedActorData copy$default(MyFollowedActorData myFollowedActorData, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = myFollowedActorData.page_no;
        }
        if ((i4 & 2) != 0) {
            i3 = myFollowedActorData.total_page;
        }
        if ((i4 & 4) != 0) {
            list = myFollowedActorData.actor_list;
        }
        return myFollowedActorData.copy(i2, i3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPage_no() {
        return this.page_no;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal_page() {
        return this.total_page;
    }

    @Nullable
    public final List<FollowedActorEntity> component3() {
        return this.actor_list;
    }

    @NotNull
    public final MyFollowedActorData copy(int page_no, int total_page, @Nullable List<FollowedActorEntity> actor_list) {
        return new MyFollowedActorData(page_no, total_page, actor_list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyFollowedActorData)) {
            return false;
        }
        MyFollowedActorData myFollowedActorData = (MyFollowedActorData) other;
        return this.page_no == myFollowedActorData.page_no && this.total_page == myFollowedActorData.total_page && Intrinsics.b(this.actor_list, myFollowedActorData.actor_list);
    }

    @Nullable
    public final List<FollowedActorEntity> getActor_list() {
        return this.actor_list;
    }

    public final int getPage_no() {
        return this.page_no;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        int iD = ij6.d(this.total_page, Integer.hashCode(this.page_no) * 31, 31);
        List<FollowedActorEntity> list = this.actor_list;
        return iD + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.page_no;
        int i3 = this.total_page;
        return dv9.m(jl5.m(i2, i3, "MyFollowedActorData(page_no=", ", total_page=", ", actor_list="), this.actor_list, ")");
    }
}
