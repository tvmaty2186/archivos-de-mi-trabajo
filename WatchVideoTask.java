package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\u008b\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\fHÆ\u0001J\u0014\u00109\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0083\u0004J\n\u0010<\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u001a\u0010\u0013\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010+¨\u0006>"}, d2 = {"Lcom/newleaf/app/android/victor/bean/WatchVideoTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "condition", "", "name", "", "ruleExplain", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "watchVideo", "Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;", "hasRedPoint", "", "frequency", "totalBonus", "totalNode", "pendant", "Lcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;", "close_num", "canStatistics", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lcom/newleaf/app/android/victor/bean/Account;Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;ZIIILcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;IZ)V", "getCondition", "()I", "getName", "()Ljava/lang/String;", "getRuleExplain", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getWatchVideo", "()Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;", "setWatchVideo", "(Lcom/newleaf/app/android/victor/bean/WatchTaskConfig;)V", "getHasRedPoint", "()Z", "getFrequency", "getTotalBonus", "getTotalNode", "getPendant", "()Lcom/newleaf/app/android/victor/bean/EarnRewardFloatSwitch;", "getClose_num", "getCanStatistics", "setCanStatistics", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WatchVideoTask extends BaseBean {

    @Nullable
    private final Account account;
    private boolean canStatistics;
    private final int close_num;
    private final int condition;
    private final int frequency;
    private final boolean hasRedPoint;

    @Nullable
    private final String name;

    @Nullable
    private final EarnRewardFloatSwitch pendant;

    @SerializedName("rule_explain")
    @Nullable
    private final String ruleExplain;
    private final int totalBonus;
    private final int totalNode;

    @SerializedName("watch_video")
    @Nullable
    private WatchTaskConfig watchVideo;

    public WatchVideoTask(int i2, @Nullable String str, @Nullable String str2, @Nullable Account account, @Nullable WatchTaskConfig watchTaskConfig, boolean z, int i3, int i4, int i5, @Nullable EarnRewardFloatSwitch earnRewardFloatSwitch, int i6, boolean z2) {
        this.condition = i2;
        this.name = str;
        this.ruleExplain = str2;
        this.account = account;
        this.watchVideo = watchTaskConfig;
        this.hasRedPoint = z;
        this.frequency = i3;
        this.totalBonus = i4;
        this.totalNode = i5;
        this.pendant = earnRewardFloatSwitch;
        this.close_num = i6;
        this.canStatistics = z2;
    }

    public static /* synthetic */ WatchVideoTask copy$default(WatchVideoTask watchVideoTask, int i2, String str, String str2, Account account, WatchTaskConfig watchTaskConfig, boolean z, int i3, int i4, int i5, EarnRewardFloatSwitch earnRewardFloatSwitch, int i6, boolean z2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = watchVideoTask.condition;
        }
        if ((i7 & 2) != 0) {
            str = watchVideoTask.name;
        }
        if ((i7 & 4) != 0) {
            str2 = watchVideoTask.ruleExplain;
        }
        if ((i7 & 8) != 0) {
            account = watchVideoTask.account;
        }
        if ((i7 & 16) != 0) {
            watchTaskConfig = watchVideoTask.watchVideo;
        }
        if ((i7 & 32) != 0) {
            z = watchVideoTask.hasRedPoint;
        }
        if ((i7 & 64) != 0) {
            i3 = watchVideoTask.frequency;
        }
        if ((i7 & 128) != 0) {
            i4 = watchVideoTask.totalBonus;
        }
        if ((i7 & 256) != 0) {
            i5 = watchVideoTask.totalNode;
        }
        if ((i7 & 512) != 0) {
            earnRewardFloatSwitch = watchVideoTask.pendant;
        }
        if ((i7 & 1024) != 0) {
            i6 = watchVideoTask.close_num;
        }
        if ((i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
            z2 = watchVideoTask.canStatistics;
        }
        int i8 = i6;
        boolean z3 = z2;
        int i9 = i5;
        EarnRewardFloatSwitch earnRewardFloatSwitch2 = earnRewardFloatSwitch;
        int i10 = i3;
        int i11 = i4;
        WatchTaskConfig watchTaskConfig2 = watchTaskConfig;
        boolean z4 = z;
        return watchVideoTask.copy(i2, str, str2, account, watchTaskConfig2, z4, i10, i11, i9, earnRewardFloatSwitch2, i8, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EarnRewardFloatSwitch getPendant() {
        return this.pendant;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getClose_num() {
        return this.close_num;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getCanStatistics() {
        return this.canStatistics;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WatchTaskConfig getWatchVideo() {
        return this.watchVideo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getTotalBonus() {
        return this.totalBonus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getTotalNode() {
        return this.totalNode;
    }

    @NotNull
    public final WatchVideoTask copy(int condition, @Nullable String name, @Nullable String ruleExplain, @Nullable Account account, @Nullable WatchTaskConfig watchVideo, boolean hasRedPoint, int frequency, int totalBonus, int totalNode, @Nullable EarnRewardFloatSwitch pendant, int close_num, boolean canStatistics) {
        return new WatchVideoTask(condition, name, ruleExplain, account, watchVideo, hasRedPoint, frequency, totalBonus, totalNode, pendant, close_num, canStatistics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchVideoTask)) {
            return false;
        }
        WatchVideoTask watchVideoTask = (WatchVideoTask) other;
        return this.condition == watchVideoTask.condition && Intrinsics.b(this.name, watchVideoTask.name) && Intrinsics.b(this.ruleExplain, watchVideoTask.ruleExplain) && Intrinsics.b(this.account, watchVideoTask.account) && Intrinsics.b(this.watchVideo, watchVideoTask.watchVideo) && this.hasRedPoint == watchVideoTask.hasRedPoint && this.frequency == watchVideoTask.frequency && this.totalBonus == watchVideoTask.totalBonus && this.totalNode == watchVideoTask.totalNode && Intrinsics.b(this.pendant, watchVideoTask.pendant) && this.close_num == watchVideoTask.close_num && this.canStatistics == watchVideoTask.canStatistics;
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final boolean getCanStatistics() {
        return this.canStatistics;
    }

    public final int getClose_num() {
        return this.close_num;
    }

    public final int getCondition() {
        return this.condition;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final boolean getHasRedPoint() {
        return this.hasRedPoint;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final EarnRewardFloatSwitch getPendant() {
        return this.pendant;
    }

    @Nullable
    public final String getRuleExplain() {
        return this.ruleExplain;
    }

    public final int getTotalBonus() {
        return this.totalBonus;
    }

    public final int getTotalNode() {
        return this.totalNode;
    }

    @Nullable
    public final WatchTaskConfig getWatchVideo() {
        return this.watchVideo;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.condition) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ruleExplain;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Account account = this.account;
        int iHashCode4 = (iHashCode3 + (account == null ? 0 : account.hashCode())) * 31;
        WatchTaskConfig watchTaskConfig = this.watchVideo;
        int iD = ij6.d(this.totalNode, ij6.d(this.totalBonus, ij6.d(this.frequency, qub.a((iHashCode4 + (watchTaskConfig == null ? 0 : watchTaskConfig.hashCode())) * 31, 31, this.hasRedPoint), 31), 31), 31);
        EarnRewardFloatSwitch earnRewardFloatSwitch = this.pendant;
        return Boolean.hashCode(this.canStatistics) + ij6.d(this.close_num, (iD + (earnRewardFloatSwitch != null ? earnRewardFloatSwitch.hashCode() : 0)) * 31, 31);
    }

    public final void setCanStatistics(boolean z) {
        this.canStatistics = z;
    }

    public final void setWatchVideo(@Nullable WatchTaskConfig watchTaskConfig) {
        this.watchVideo = watchTaskConfig;
    }

    @NotNull
    public String toString() {
        int i2 = this.condition;
        String str = this.name;
        String str2 = this.ruleExplain;
        Account account = this.account;
        WatchTaskConfig watchTaskConfig = this.watchVideo;
        boolean z = this.hasRedPoint;
        int i3 = this.frequency;
        int i4 = this.totalBonus;
        int i5 = this.totalNode;
        EarnRewardFloatSwitch earnRewardFloatSwitch = this.pendant;
        int i6 = this.close_num;
        boolean z2 = this.canStatistics;
        StringBuilder sbN = dv9.n(i2, "WatchVideoTask(condition=", ", name=", str, ", ruleExplain=");
        sbN.append(str2);
        sbN.append(", account=");
        sbN.append(account);
        sbN.append(", watchVideo=");
        sbN.append(watchTaskConfig);
        sbN.append(", hasRedPoint=");
        sbN.append(z);
        sbN.append(", frequency=");
        dv9.r(i3, i4, ", totalBonus=", ", totalNode=", sbN);
        sbN.append(i5);
        sbN.append(", pendant=");
        sbN.append(earnRewardFloatSwitch);
        sbN.append(", close_num=");
        sbN.append(i6);
        sbN.append(", canStatistics=");
        sbN.append(z2);
        sbN.append(")");
        return sbN.toString();
    }
}
