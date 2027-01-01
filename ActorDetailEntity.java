package com.newleaf.app.android.victor.actor.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/actor/bean/ActorDetailEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookInfoEntity", "Lcom/newleaf/app/android/victor/actor/bean/BookInfoEntity;", "actorInfo", "Lcom/newleaf/app/android/victor/actor/bean/ActorInfoEntity;", "<init>", "(Lcom/newleaf/app/android/victor/actor/bean/BookInfoEntity;Lcom/newleaf/app/android/victor/actor/bean/ActorInfoEntity;)V", "getBookInfoEntity", "()Lcom/newleaf/app/android/victor/actor/bean/BookInfoEntity;", "getActorInfo", "()Lcom/newleaf/app/android/victor/actor/bean/ActorInfoEntity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ActorDetailEntity extends BaseBean {

    @SerializedName("actor_info")
    @NotNull
    private final ActorInfoEntity actorInfo;

    @SerializedName(ModuleConfig.BOOK_INFO)
    @Nullable
    private final BookInfoEntity bookInfoEntity;

    public ActorDetailEntity(@Nullable BookInfoEntity bookInfoEntity, @NotNull ActorInfoEntity actorInfoEntity) {
        actorInfoEntity.getClass();
        this.bookInfoEntity = bookInfoEntity;
        this.actorInfo = actorInfoEntity;
    }

    public static /* synthetic */ ActorDetailEntity copy$default(ActorDetailEntity actorDetailEntity, BookInfoEntity bookInfoEntity, ActorInfoEntity actorInfoEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bookInfoEntity = actorDetailEntity.bookInfoEntity;
        }
        if ((i2 & 2) != 0) {
            actorInfoEntity = actorDetailEntity.actorInfo;
        }
        return actorDetailEntity.copy(bookInfoEntity, actorInfoEntity);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BookInfoEntity getBookInfoEntity() {
        return this.bookInfoEntity;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ActorInfoEntity getActorInfo() {
        return this.actorInfo;
    }

    @NotNull
    public final ActorDetailEntity copy(@Nullable BookInfoEntity bookInfoEntity, @NotNull ActorInfoEntity actorInfo) {
        actorInfo.getClass();
        return new ActorDetailEntity(bookInfoEntity, actorInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActorDetailEntity)) {
            return false;
        }
        ActorDetailEntity actorDetailEntity = (ActorDetailEntity) other;
        return Intrinsics.b(this.bookInfoEntity, actorDetailEntity.bookInfoEntity) && Intrinsics.b(this.actorInfo, actorDetailEntity.actorInfo);
    }

    @NotNull
    public final ActorInfoEntity getActorInfo() {
        return this.actorInfo;
    }

    @Nullable
    public final BookInfoEntity getBookInfoEntity() {
        return this.bookInfoEntity;
    }

    public int hashCode() {
        BookInfoEntity bookInfoEntity = this.bookInfoEntity;
        return this.actorInfo.hashCode() + ((bookInfoEntity == null ? 0 : bookInfoEntity.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "ActorDetailEntity(bookInfoEntity=" + this.bookInfoEntity + ", actorInfo=" + this.actorInfo + ")";
    }
}
