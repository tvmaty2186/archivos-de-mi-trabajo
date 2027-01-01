package com.newleaf.app.android.victor.actor.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/actor/bean/ActorInfoEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "actor_name", "", "actor_id", "actor_pic", "intro", "fans_num", "", "is_follow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getActor_name", "()Ljava/lang/String;", "getActor_id", "getActor_pic", "getIntro", "getFans_num", "()I", "setFans_num", "(I)V", "set_follow", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActorInfoEntity extends BaseBean {

    @NotNull
    private final String actor_id;

    @NotNull
    private final String actor_name;

    @Nullable
    private final String actor_pic;
    private int fans_num;

    @Nullable
    private final String intro;
    private int is_follow;

    public ActorInfoEntity(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, int i2, int i3) {
        str.getClass();
        str2.getClass();
        this.actor_name = str;
        this.actor_id = str2;
        this.actor_pic = str3;
        this.intro = str4;
        this.fans_num = i2;
        this.is_follow = i3;
    }

    public static /* synthetic */ ActorInfoEntity copy$default(ActorInfoEntity actorInfoEntity, String str, String str2, String str3, String str4, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = actorInfoEntity.actor_name;
        }
        if ((i4 & 2) != 0) {
            str2 = actorInfoEntity.actor_id;
        }
        if ((i4 & 4) != 0) {
            str3 = actorInfoEntity.actor_pic;
        }
        if ((i4 & 8) != 0) {
            str4 = actorInfoEntity.intro;
        }
        if ((i4 & 16) != 0) {
            i2 = actorInfoEntity.fans_num;
        }
        if ((i4 & 32) != 0) {
            i3 = actorInfoEntity.is_follow;
        }
        int i5 = i2;
        int i6 = i3;
        return actorInfoEntity.copy(str, str2, str3, str4, i5, i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActor_name() {
        return this.actor_name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActor_id() {
        return this.actor_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActor_pic() {
        return this.actor_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIntro() {
        return this.intro;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFans_num() {
        return this.fans_num;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIs_follow() {
        return this.is_follow;
    }

    @NotNull
    public final ActorInfoEntity copy(@NotNull String actor_name, @NotNull String actor_id, @Nullable String actor_pic, @Nullable String intro, int fans_num, int is_follow) {
        actor_name.getClass();
        actor_id.getClass();
        return new ActorInfoEntity(actor_name, actor_id, actor_pic, intro, fans_num, is_follow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActorInfoEntity)) {
            return false;
        }
        ActorInfoEntity actorInfoEntity = (ActorInfoEntity) other;
        return Intrinsics.b(this.actor_name, actorInfoEntity.actor_name) && Intrinsics.b(this.actor_id, actorInfoEntity.actor_id) && Intrinsics.b(this.actor_pic, actorInfoEntity.actor_pic) && Intrinsics.b(this.intro, actorInfoEntity.intro) && this.fans_num == actorInfoEntity.fans_num && this.is_follow == actorInfoEntity.is_follow;
    }

    @NotNull
    public final String getActor_id() {
        return this.actor_id;
    }

    @NotNull
    public final String getActor_name() {
        return this.actor_name;
    }

    @Nullable
    public final String getActor_pic() {
        return this.actor_pic;
    }

    public final int getFans_num() {
        return this.fans_num;
    }

    @Nullable
    public final String getIntro() {
        return this.intro;
    }

    public int hashCode() {
        int iD = y02.d(this.actor_name.hashCode() * 31, 31, this.actor_id);
        String str = this.actor_pic;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.intro;
        return Integer.hashCode(this.is_follow) + ij6.d(this.fans_num, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final int is_follow() {
        return this.is_follow;
    }

    public final void setFans_num(int i2) {
        this.fans_num = i2;
    }

    public final void set_follow(int i2) {
        this.is_follow = i2;
    }

    @NotNull
    public String toString() {
        String str = this.actor_name;
        String str2 = this.actor_id;
        String str3 = this.actor_pic;
        String str4 = this.intro;
        int i2 = this.fans_num;
        int i3 = this.is_follow;
        StringBuilder sbO = dv9.o("ActorInfoEntity(actor_name=", str, ", actor_id=", str2, ", actor_pic=");
        dv9.x(sbO, str3, ", intro=", str4, ", fans_num=");
        return js1.h(i2, i3, ", is_follow=", ")", sbO);
    }

    public /* synthetic */ ActorInfoEntity(String str, String str2, String str3, String str4, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i4 & 8) != 0 ? null : str4, i2, i3);
    }
}
