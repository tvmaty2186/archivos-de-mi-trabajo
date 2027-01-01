package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AutoUnlockResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "episode", "", "novel", "comic", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getEpisode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNovel", "getComic", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/AutoUnlockResp;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoUnlockResp extends BaseBean {

    @Nullable
    private final Integer comic;

    @Nullable
    private final Integer episode;

    @Nullable
    private final Integer novel;

    public /* synthetic */ AutoUnlockResp(Integer num, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3);
    }

    public static /* synthetic */ AutoUnlockResp copy$default(AutoUnlockResp autoUnlockResp, Integer num, Integer num2, Integer num3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = autoUnlockResp.episode;
        }
        if ((i2 & 2) != 0) {
            num2 = autoUnlockResp.novel;
        }
        if ((i2 & 4) != 0) {
            num3 = autoUnlockResp.comic;
        }
        return autoUnlockResp.copy(num, num2, num3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEpisode() {
        return this.episode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getNovel() {
        return this.novel;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getComic() {
        return this.comic;
    }

    @NotNull
    public final AutoUnlockResp copy(@Nullable Integer episode, @Nullable Integer novel, @Nullable Integer comic) {
        return new AutoUnlockResp(episode, novel, comic);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoUnlockResp)) {
            return false;
        }
        AutoUnlockResp autoUnlockResp = (AutoUnlockResp) other;
        return Intrinsics.b(this.episode, autoUnlockResp.episode) && Intrinsics.b(this.novel, autoUnlockResp.novel) && Intrinsics.b(this.comic, autoUnlockResp.comic);
    }

    @Nullable
    public final Integer getComic() {
        return this.comic;
    }

    @Nullable
    public final Integer getEpisode() {
        return this.episode;
    }

    @Nullable
    public final Integer getNovel() {
        return this.novel;
    }

    public int hashCode() {
        Integer num = this.episode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.novel;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.comic;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AutoUnlockResp(episode=" + this.episode + ", novel=" + this.novel + ", comic=" + this.comic + ")";
    }

    public AutoUnlockResp(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3) {
        this.episode = num;
        this.novel = num2;
        this.comic = num3;
    }

    public AutoUnlockResp() {
        this(null, null, null, 7, null);
    }
}
