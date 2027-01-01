package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/VoteEntrance;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vote_id", "", "vote_number", "", "<init>", "(Ljava/lang/String;I)V", "getVote_id", "()Ljava/lang/String;", "getVote_number", "()I", "setVote_number", "(I)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteEntrance extends BaseBean {

    @Nullable
    private final String vote_id;
    private int vote_number;

    public VoteEntrance(@Nullable String str, int i2) {
        this.vote_id = str;
        this.vote_number = i2;
    }

    public static /* synthetic */ VoteEntrance copy$default(VoteEntrance voteEntrance, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = voteEntrance.vote_id;
        }
        if ((i3 & 2) != 0) {
            i2 = voteEntrance.vote_number;
        }
        return voteEntrance.copy(str, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getVote_number() {
        return this.vote_number;
    }

    @NotNull
    public final VoteEntrance copy(@Nullable String vote_id, int vote_number) {
        return new VoteEntrance(vote_id, vote_number);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteEntrance)) {
            return false;
        }
        VoteEntrance voteEntrance = (VoteEntrance) other;
        return Intrinsics.b(this.vote_id, voteEntrance.vote_id) && this.vote_number == voteEntrance.vote_number;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public final int getVote_number() {
        return this.vote_number;
    }

    public int hashCode() {
        String str = this.vote_id;
        return Integer.hashCode(this.vote_number) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final void setVote_number(int i2) {
        this.vote_number = i2;
    }

    @NotNull
    public String toString() {
        return k5c.h(this.vote_number, "VoteEntrance(vote_id=", this.vote_id, ", vote_number=", ")");
    }
}
