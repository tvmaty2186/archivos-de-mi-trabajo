package com.newleaf.app.android.victor.profile.actor;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003JU\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/profile/actor/FollowedActorEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "actor_id", "", "is_follow", "", "actor_name", "actor_pic", "fans_num", "", "book_num", "new_num", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJJ)V", "getActor_id", "()Ljava/lang/String;", "()I", "getActor_name", "getActor_pic", "getFans_num", "()J", "getBook_num", "getNew_num", "setNew_num", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FollowedActorEntity extends BaseBean {

    @Nullable
    private final String actor_id;

    @Nullable
    private final String actor_name;

    @Nullable
    private final String actor_pic;
    private final long book_num;
    private final long fans_num;
    private final int is_follow;
    private long new_num;

    public FollowedActorEntity(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3, long j, long j2, long j3) {
        this.actor_id = str;
        this.is_follow = i2;
        this.actor_name = str2;
        this.actor_pic = str3;
        this.fans_num = j;
        this.book_num = j2;
        this.new_num = j3;
    }

    public static /* synthetic */ FollowedActorEntity copy$default(FollowedActorEntity followedActorEntity, String str, int i2, String str2, String str3, long j, long j2, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = followedActorEntity.actor_id;
        }
        if ((i3 & 2) != 0) {
            i2 = followedActorEntity.is_follow;
        }
        if ((i3 & 4) != 0) {
            str2 = followedActorEntity.actor_name;
        }
        if ((i3 & 8) != 0) {
            str3 = followedActorEntity.actor_pic;
        }
        if ((i3 & 16) != 0) {
            j = followedActorEntity.fans_num;
        }
        if ((i3 & 32) != 0) {
            j2 = followedActorEntity.book_num;
        }
        if ((i3 & 64) != 0) {
            j3 = followedActorEntity.new_num;
        }
        long j4 = j3;
        long j5 = j2;
        long j6 = j;
        return followedActorEntity.copy(str, i2, str2, str3, j6, j5, j4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActor_id() {
        return this.actor_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIs_follow() {
        return this.is_follow;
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
    public final long getFans_num() {
        return this.fans_num;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getBook_num() {
        return this.book_num;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getNew_num() {
        return this.new_num;
    }

    @NotNull
    public final FollowedActorEntity copy(@Nullable String actor_id, int is_follow, @Nullable String actor_name, @Nullable String actor_pic, long fans_num, long book_num, long new_num) {
        return new FollowedActorEntity(actor_id, is_follow, actor_name, actor_pic, fans_num, book_num, new_num);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FollowedActorEntity)) {
            return false;
        }
        FollowedActorEntity followedActorEntity = (FollowedActorEntity) other;
        return Intrinsics.b(this.actor_id, followedActorEntity.actor_id) && this.is_follow == followedActorEntity.is_follow && Intrinsics.b(this.actor_name, followedActorEntity.actor_name) && Intrinsics.b(this.actor_pic, followedActorEntity.actor_pic) && this.fans_num == followedActorEntity.fans_num && this.book_num == followedActorEntity.book_num && this.new_num == followedActorEntity.new_num;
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

    public final long getBook_num() {
        return this.book_num;
    }

    public final long getFans_num() {
        return this.fans_num;
    }

    public final long getNew_num() {
        return this.new_num;
    }

    public int hashCode() {
        String str = this.actor_id;
        int iD = ij6.d(this.is_follow, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.actor_name;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actor_pic;
        return Long.hashCode(this.new_num) + y02.c(y02.c((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.fans_num), 31, this.book_num);
    }

    public final int is_follow() {
        return this.is_follow;
    }

    public final void setNew_num(long j) {
        this.new_num = j;
    }

    @NotNull
    public String toString() {
        String str = this.actor_id;
        int i2 = this.is_follow;
        String str2 = this.actor_name;
        String str3 = this.actor_pic;
        long j = this.fans_num;
        long j2 = this.book_num;
        long j3 = this.new_num;
        StringBuilder sbL = v10.l(i2, "FollowedActorEntity(actor_id=", str, ", is_follow=", ", actor_name=");
        dv9.x(sbL, str2, ", actor_pic=", str3, ", fans_num=");
        sbL.append(j);
        ij6.y(sbL, j2, ", book_num=", ", new_num=");
        return jl5.g(j3, ")", sbL);
    }
}
