package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/RewardResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "cfgId", "", "cfgDetailedUrl", "unclaimedBonus", "", "svgaUrl", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "toRewardPageSwitch", "moduleList", "", "Lcom/newleaf/app/android/victor/rewards/bean/ModuleItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;ILjava/util/List;)V", "getCfgId", "()Ljava/lang/String;", "getCfgDetailedUrl", "getUnclaimedBonus", "()I", "getSvgaUrl", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getToRewardPageSwitch", "getModuleList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardResp extends BaseBean {

    @Nullable
    private final Account account;

    @Nullable
    private final String cfgDetailedUrl;

    @NotNull
    private final String cfgId;

    @Nullable
    private final List<ModuleItem> moduleList;

    @SerializedName("svga_url")
    @Nullable
    private final String svgaUrl;

    @SerializedName("earn_reward_second")
    private final int toRewardPageSwitch;
    private final int unclaimedBonus;

    public RewardResp(@NotNull String str, @Nullable String str2, int i2, @Nullable String str3, @Nullable Account account, int i3, @Nullable List<ModuleItem> list) {
        str.getClass();
        this.cfgId = str;
        this.cfgDetailedUrl = str2;
        this.unclaimedBonus = i2;
        this.svgaUrl = str3;
        this.account = account;
        this.toRewardPageSwitch = i3;
        this.moduleList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardResp copy$default(RewardResp rewardResp, String str, String str2, int i2, String str3, Account account, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = rewardResp.cfgId;
        }
        if ((i4 & 2) != 0) {
            str2 = rewardResp.cfgDetailedUrl;
        }
        if ((i4 & 4) != 0) {
            i2 = rewardResp.unclaimedBonus;
        }
        if ((i4 & 8) != 0) {
            str3 = rewardResp.svgaUrl;
        }
        if ((i4 & 16) != 0) {
            account = rewardResp.account;
        }
        if ((i4 & 32) != 0) {
            i3 = rewardResp.toRewardPageSwitch;
        }
        if ((i4 & 64) != 0) {
            list = rewardResp.moduleList;
        }
        int i5 = i3;
        List list2 = list;
        Account account2 = account;
        int i6 = i2;
        return rewardResp.copy(str, str2, i6, str3, account2, i5, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCfgId() {
        return this.cfgId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCfgDetailedUrl() {
        return this.cfgDetailedUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUnclaimedBonus() {
        return this.unclaimedBonus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSvgaUrl() {
        return this.svgaUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getToRewardPageSwitch() {
        return this.toRewardPageSwitch;
    }

    @Nullable
    public final List<ModuleItem> component7() {
        return this.moduleList;
    }

    @NotNull
    public final RewardResp copy(@NotNull String cfgId, @Nullable String cfgDetailedUrl, int unclaimedBonus, @Nullable String svgaUrl, @Nullable Account account, int toRewardPageSwitch, @Nullable List<ModuleItem> moduleList) {
        cfgId.getClass();
        return new RewardResp(cfgId, cfgDetailedUrl, unclaimedBonus, svgaUrl, account, toRewardPageSwitch, moduleList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardResp)) {
            return false;
        }
        RewardResp rewardResp = (RewardResp) other;
        return Intrinsics.b(this.cfgId, rewardResp.cfgId) && Intrinsics.b(this.cfgDetailedUrl, rewardResp.cfgDetailedUrl) && this.unclaimedBonus == rewardResp.unclaimedBonus && Intrinsics.b(this.svgaUrl, rewardResp.svgaUrl) && Intrinsics.b(this.account, rewardResp.account) && this.toRewardPageSwitch == rewardResp.toRewardPageSwitch && Intrinsics.b(this.moduleList, rewardResp.moduleList);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final String getCfgDetailedUrl() {
        return this.cfgDetailedUrl;
    }

    @NotNull
    public final String getCfgId() {
        return this.cfgId;
    }

    @Nullable
    public final List<ModuleItem> getModuleList() {
        return this.moduleList;
    }

    @Nullable
    public final String getSvgaUrl() {
        return this.svgaUrl;
    }

    public final int getToRewardPageSwitch() {
        return this.toRewardPageSwitch;
    }

    public final int getUnclaimedBonus() {
        return this.unclaimedBonus;
    }

    public int hashCode() {
        int iHashCode = this.cfgId.hashCode() * 31;
        String str = this.cfgDetailedUrl;
        int iD = ij6.d(this.unclaimedBonus, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.svgaUrl;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        Account account = this.account;
        int iD2 = ij6.d(this.toRewardPageSwitch, (iHashCode2 + (account == null ? 0 : account.hashCode())) * 31, 31);
        List<ModuleItem> list = this.moduleList;
        return iD2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.cfgId;
        String str2 = this.cfgDetailedUrl;
        int i2 = this.unclaimedBonus;
        String str3 = this.svgaUrl;
        Account account = this.account;
        int i3 = this.toRewardPageSwitch;
        List<ModuleItem> list = this.moduleList;
        StringBuilder sbO = dv9.o("RewardResp(cfgId=", str, ", cfgDetailedUrl=", str2, ", unclaimedBonus=");
        y02.p(i2, ", svgaUrl=", str3, ", account=", sbO);
        sbO.append(account);
        sbO.append(", toRewardPageSwitch=");
        sbO.append(i3);
        sbO.append(", moduleList=");
        return dv9.m(sbO, list, ")");
    }
}
