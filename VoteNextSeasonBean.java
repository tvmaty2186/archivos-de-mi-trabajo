package com.newleaf.app.android.victor.library.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u0010\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003JK\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\tHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/library/bean/VoteNextSeasonBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vote_id", "", "title", "subtitle", "countdown", "", "vote", "", "expired", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZ)V", "getVote_id", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCountdown", "()J", "getVote", "()I", "setVote", "(I)V", "getExpired", "()Z", "countdownEndTimeMillis", "initCountdownEndTime", "", "nowMillis", "getRemainCountdown", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteNextSeasonBean extends BaseBean {
    private final long countdown;
    private transient long countdownEndTimeMillis;
    private final boolean expired;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;
    private int vote;

    @Nullable
    private final String vote_id;

    public VoteNextSeasonBean(@Nullable String str, @Nullable String str2, @Nullable String str3, long j, int i2, boolean z) {
        this.vote_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.countdown = j;
        this.vote = i2;
        this.expired = z;
    }

    public static /* synthetic */ VoteNextSeasonBean copy$default(VoteNextSeasonBean voteNextSeasonBean, String str, String str2, String str3, long j, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = voteNextSeasonBean.vote_id;
        }
        if ((i3 & 2) != 0) {
            str2 = voteNextSeasonBean.title;
        }
        if ((i3 & 4) != 0) {
            str3 = voteNextSeasonBean.subtitle;
        }
        if ((i3 & 8) != 0) {
            j = voteNextSeasonBean.countdown;
        }
        if ((i3 & 16) != 0) {
            i2 = voteNextSeasonBean.vote;
        }
        if ((i3 & 32) != 0) {
            z = voteNextSeasonBean.expired;
        }
        long j2 = j;
        String str4 = str3;
        return voteNextSeasonBean.copy(str, str2, str4, j2, i2, z);
    }

    public static /* synthetic */ long getRemainCountdown$default(VoteNextSeasonBean voteNextSeasonBean, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = System.currentTimeMillis();
        }
        return voteNextSeasonBean.getRemainCountdown(j);
    }

    public static /* synthetic */ void initCountdownEndTime$default(VoteNextSeasonBean voteNextSeasonBean, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = System.currentTimeMillis();
        }
        voteNextSeasonBean.initCountdownEndTime(j);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCountdown() {
        return this.countdown;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVote() {
        return this.vote;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @NotNull
    public final VoteNextSeasonBean copy(@Nullable String vote_id, @Nullable String title, @Nullable String subtitle, long countdown, int vote, boolean expired) {
        return new VoteNextSeasonBean(vote_id, title, subtitle, countdown, vote, expired);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteNextSeasonBean)) {
            return false;
        }
        VoteNextSeasonBean voteNextSeasonBean = (VoteNextSeasonBean) other;
        return Intrinsics.b(this.vote_id, voteNextSeasonBean.vote_id) && Intrinsics.b(this.title, voteNextSeasonBean.title) && Intrinsics.b(this.subtitle, voteNextSeasonBean.subtitle) && this.countdown == voteNextSeasonBean.countdown && this.vote == voteNextSeasonBean.vote && this.expired == voteNextSeasonBean.expired;
    }

    public final long getCountdown() {
        return this.countdown;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final long getRemainCountdown(long nowMillis) {
        initCountdownEndTime(nowMillis);
        long j = (this.countdownEndTimeMillis - nowMillis) / 1000;
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getVote() {
        return this.vote;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        String str = this.vote_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        return Boolean.hashCode(this.expired) + ij6.d(this.vote, y02.c((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.countdown), 31);
    }

    public final void initCountdownEndTime(long nowMillis) {
        if (this.countdownEndTimeMillis <= 0) {
            long j = this.countdown;
            this.countdownEndTimeMillis = ((j >= 0 ? j : 0L) * 1000) + nowMillis;
        }
    }

    public final void setVote(int i2) {
        this.vote = i2;
    }

    @NotNull
    public String toString() {
        String str = this.vote_id;
        String str2 = this.title;
        String str3 = this.subtitle;
        long j = this.countdown;
        int i2 = this.vote;
        boolean z = this.expired;
        StringBuilder sbO = dv9.o("VoteNextSeasonBean(vote_id=", str, ", title=", str2, ", subtitle=");
        qub.y(sbO, str3, ", countdown=", j);
        sbO.append(", vote=");
        sbO.append(i2);
        sbO.append(", expired=");
        sbO.append(z);
        sbO.append(")");
        return sbO.toString();
    }
}
