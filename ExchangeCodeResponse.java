package com.newleaf.app.android.victor.profile.redeemcode;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJJ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "reward", "Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "singtel_vip", "Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;", "vip_activated", "Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "timestamp", "", "<init>", "(Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;Lcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;Ljava/lang/Long;)V", "getReward", "()Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;", "setReward", "(Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getSingtel_vip", "()Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;", "getVip_activated", "()Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeRewards;Lcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/profile/redeemcode/SingtelVipData;Lcom/newleaf/app/android/victor/bean/SubScribeSuccessPopupInfo;Ljava/lang/Long;)Lcom/newleaf/app/android/victor/profile/redeemcode/ExchangeCodeResponse;", "equals", "", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeCodeResponse extends BaseBean {

    @Nullable
    private Account account;

    @Nullable
    private ExchangeCodeRewards reward;

    @Nullable
    private final SingtelVipData singtel_vip;

    @Nullable
    private final Long timestamp;

    @Nullable
    private final SubScribeSuccessPopupInfo vip_activated;

    public /* synthetic */ ExchangeCodeResponse(ExchangeCodeRewards exchangeCodeRewards, Account account, SingtelVipData singtelVipData, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, Long l, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : exchangeCodeRewards, (i2 & 2) != 0 ? null : account, singtelVipData, (i2 & 8) != 0 ? null : subScribeSuccessPopupInfo, l);
    }

    public static /* synthetic */ ExchangeCodeResponse copy$default(ExchangeCodeResponse exchangeCodeResponse, ExchangeCodeRewards exchangeCodeRewards, Account account, SingtelVipData singtelVipData, SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            exchangeCodeRewards = exchangeCodeResponse.reward;
        }
        if ((i2 & 2) != 0) {
            account = exchangeCodeResponse.account;
        }
        if ((i2 & 4) != 0) {
            singtelVipData = exchangeCodeResponse.singtel_vip;
        }
        if ((i2 & 8) != 0) {
            subScribeSuccessPopupInfo = exchangeCodeResponse.vip_activated;
        }
        if ((i2 & 16) != 0) {
            l = exchangeCodeResponse.timestamp;
        }
        Long l2 = l;
        SingtelVipData singtelVipData2 = singtelVipData;
        return exchangeCodeResponse.copy(exchangeCodeRewards, account, singtelVipData2, subScribeSuccessPopupInfo, l2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExchangeCodeRewards getReward() {
        return this.reward;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SingtelVipData getSingtel_vip() {
        return this.singtel_vip;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubScribeSuccessPopupInfo getVip_activated() {
        return this.vip_activated;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final ExchangeCodeResponse copy(@Nullable ExchangeCodeRewards reward, @Nullable Account account, @Nullable SingtelVipData singtel_vip, @Nullable SubScribeSuccessPopupInfo vip_activated, @Nullable Long timestamp) {
        return new ExchangeCodeResponse(reward, account, singtel_vip, vip_activated, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeCodeResponse)) {
            return false;
        }
        ExchangeCodeResponse exchangeCodeResponse = (ExchangeCodeResponse) other;
        return Intrinsics.b(this.reward, exchangeCodeResponse.reward) && Intrinsics.b(this.account, exchangeCodeResponse.account) && Intrinsics.b(this.singtel_vip, exchangeCodeResponse.singtel_vip) && Intrinsics.b(this.vip_activated, exchangeCodeResponse.vip_activated) && Intrinsics.b(this.timestamp, exchangeCodeResponse.timestamp);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final ExchangeCodeRewards getReward() {
        return this.reward;
    }

    @Nullable
    public final SingtelVipData getSingtel_vip() {
        return this.singtel_vip;
    }

    @Nullable
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final SubScribeSuccessPopupInfo getVip_activated() {
        return this.vip_activated;
    }

    public int hashCode() {
        ExchangeCodeRewards exchangeCodeRewards = this.reward;
        int iHashCode = (exchangeCodeRewards == null ? 0 : exchangeCodeRewards.hashCode()) * 31;
        Account account = this.account;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        SingtelVipData singtelVipData = this.singtel_vip;
        int iHashCode3 = (iHashCode2 + (singtelVipData == null ? 0 : singtelVipData.hashCode())) * 31;
        SubScribeSuccessPopupInfo subScribeSuccessPopupInfo = this.vip_activated;
        int iHashCode4 = (iHashCode3 + (subScribeSuccessPopupInfo == null ? 0 : subScribeSuccessPopupInfo.hashCode())) * 31;
        Long l = this.timestamp;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setReward(@Nullable ExchangeCodeRewards exchangeCodeRewards) {
        this.reward = exchangeCodeRewards;
    }

    @NotNull
    public String toString() {
        return "ExchangeCodeResponse(reward=" + this.reward + ", account=" + this.account + ", singtel_vip=" + this.singtel_vip + ", vip_activated=" + this.vip_activated + ", timestamp=" + this.timestamp + ")";
    }

    public ExchangeCodeResponse(@Nullable ExchangeCodeRewards exchangeCodeRewards, @Nullable Account account, @Nullable SingtelVipData singtelVipData, @Nullable SubScribeSuccessPopupInfo subScribeSuccessPopupInfo, @Nullable Long l) {
        this.reward = exchangeCodeRewards;
        this.account = account;
        this.singtel_vip = singtelVipData;
        this.vip_activated = subScribeSuccessPopupInfo;
        this.timestamp = l;
    }
}
