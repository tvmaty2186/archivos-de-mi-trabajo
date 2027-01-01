package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "error", "", "daily", "exchange", "total", "expired", "", "expired_popup", "Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "<init>", "(IIIIZLcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;)V", "getError", "()I", "getDaily", "getExchange", "getTotal", "getExpired", "()Z", "getExpired_popup", "()Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteBean extends BaseBean {
    private final int daily;
    private final int error;
    private final int exchange;
    private final boolean expired;

    @Nullable
    private final VoteExpiredPopup expired_popup;
    private final int total;

    public VoteBean(int i2, int i3, int i4, int i5, boolean z, @Nullable VoteExpiredPopup voteExpiredPopup) {
        this.error = i2;
        this.daily = i3;
        this.exchange = i4;
        this.total = i5;
        this.expired = z;
        this.expired_popup = voteExpiredPopup;
    }

    public static /* synthetic */ VoteBean copy$default(VoteBean voteBean, int i2, int i3, int i4, int i5, boolean z, VoteExpiredPopup voteExpiredPopup, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = voteBean.error;
        }
        if ((i6 & 2) != 0) {
            i3 = voteBean.daily;
        }
        if ((i6 & 4) != 0) {
            i4 = voteBean.exchange;
        }
        if ((i6 & 8) != 0) {
            i5 = voteBean.total;
        }
        if ((i6 & 16) != 0) {
            z = voteBean.expired;
        }
        if ((i6 & 32) != 0) {
            voteExpiredPopup = voteBean.expired_popup;
        }
        boolean z2 = z;
        VoteExpiredPopup voteExpiredPopup2 = voteExpiredPopup;
        return voteBean.copy(i2, i3, i4, i5, z2, voteExpiredPopup2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDaily() {
        return this.daily;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getExchange() {
        return this.exchange;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    @NotNull
    public final VoteBean copy(int error, int daily, int exchange, int total, boolean expired, @Nullable VoteExpiredPopup expired_popup) {
        return new VoteBean(error, daily, exchange, total, expired, expired_popup);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteBean)) {
            return false;
        }
        VoteBean voteBean = (VoteBean) other;
        return this.error == voteBean.error && this.daily == voteBean.daily && this.exchange == voteBean.exchange && this.total == voteBean.total && this.expired == voteBean.expired && Intrinsics.b(this.expired_popup, voteBean.expired_popup);
    }

    public final int getDaily() {
        return this.daily;
    }

    public final int getError() {
        return this.error;
    }

    public final int getExchange() {
        return this.exchange;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    @Nullable
    public final VoteExpiredPopup getExpired_popup() {
        return this.expired_popup;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.total, ij6.d(this.exchange, ij6.d(this.daily, Integer.hashCode(this.error) * 31, 31), 31), 31), 31, this.expired);
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        return iA + (voteExpiredPopup == null ? 0 : voteExpiredPopup.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.error;
        int i3 = this.daily;
        int i4 = this.exchange;
        int i5 = this.total;
        boolean z = this.expired;
        VoteExpiredPopup voteExpiredPopup = this.expired_popup;
        StringBuilder sbM = jl5.m(i2, i3, "VoteBean(error=", ", daily=", ", exchange=");
        dv9.r(i4, i5, ", total=", ", expired=", sbM);
        sbM.append(z);
        sbM.append(", expired_popup=");
        sbM.append(voteExpiredPopup);
        sbM.append(")");
        return sbM.toString();
    }
}
