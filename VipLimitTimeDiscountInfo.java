package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "cfgId", "", "responseTime", "", "countDown", "", "popConfig", "Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "susConfig", "Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountFloatInfo;", "abtKey", "<init>", "(Ljava/lang/String;JILcom/newleaf/app/android/victor/bean/VipDialogBean;Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountFloatInfo;Ljava/lang/String;)V", "getCfgId", "()Ljava/lang/String;", "getResponseTime", "()J", "setResponseTime", "(J)V", "getCountDown", "()I", "setCountDown", "(I)V", "getPopConfig", "()Lcom/newleaf/app/android/victor/bean/VipDialogBean;", "getSusConfig", "()Lcom/newleaf/app/android/victor/hall/bean/VipLimitTimeDiscountFloatInfo;", "getAbtKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VipLimitTimeDiscountInfo extends BaseBean {

    @SerializedName("abt_key")
    @Nullable
    private final String abtKey;

    @Nullable
    private final String cfgId;

    @SerializedName("count_down")
    private int countDown;

    @SerializedName("pop_config")
    @Nullable
    private final VipDialogBean popConfig;
    private long responseTime;

    @SerializedName("sus_config")
    @Nullable
    private final VipLimitTimeDiscountFloatInfo susConfig;

    public /* synthetic */ VipLimitTimeDiscountInfo(String str, long j, int i2, VipDialogBean vipDialogBean, VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? 0 : i2, vipDialogBean, vipLimitTimeDiscountFloatInfo, str2);
    }

    public static /* synthetic */ VipLimitTimeDiscountInfo copy$default(VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, String str, long j, int i2, VipDialogBean vipDialogBean, VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = vipLimitTimeDiscountInfo.cfgId;
        }
        if ((i3 & 2) != 0) {
            j = vipLimitTimeDiscountInfo.responseTime;
        }
        if ((i3 & 4) != 0) {
            i2 = vipLimitTimeDiscountInfo.countDown;
        }
        if ((i3 & 8) != 0) {
            vipDialogBean = vipLimitTimeDiscountInfo.popConfig;
        }
        if ((i3 & 16) != 0) {
            vipLimitTimeDiscountFloatInfo = vipLimitTimeDiscountInfo.susConfig;
        }
        if ((i3 & 32) != 0) {
            str2 = vipLimitTimeDiscountInfo.abtKey;
        }
        return vipLimitTimeDiscountInfo.copy(str, j, i2, vipDialogBean, vipLimitTimeDiscountFloatInfo, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCfgId() {
        return this.cfgId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCountDown() {
        return this.countDown;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VipDialogBean getPopConfig() {
        return this.popConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VipLimitTimeDiscountFloatInfo getSusConfig() {
        return this.susConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAbtKey() {
        return this.abtKey;
    }

    @NotNull
    public final VipLimitTimeDiscountInfo copy(@Nullable String cfgId, long responseTime, int countDown, @Nullable VipDialogBean popConfig, @Nullable VipLimitTimeDiscountFloatInfo susConfig, @Nullable String abtKey) {
        return new VipLimitTimeDiscountInfo(cfgId, responseTime, countDown, popConfig, susConfig, abtKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipLimitTimeDiscountInfo)) {
            return false;
        }
        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = (VipLimitTimeDiscountInfo) other;
        return Intrinsics.b(this.cfgId, vipLimitTimeDiscountInfo.cfgId) && this.responseTime == vipLimitTimeDiscountInfo.responseTime && this.countDown == vipLimitTimeDiscountInfo.countDown && Intrinsics.b(this.popConfig, vipLimitTimeDiscountInfo.popConfig) && Intrinsics.b(this.susConfig, vipLimitTimeDiscountInfo.susConfig) && Intrinsics.b(this.abtKey, vipLimitTimeDiscountInfo.abtKey);
    }

    @Nullable
    public final String getAbtKey() {
        return this.abtKey;
    }

    @Nullable
    public final String getCfgId() {
        return this.cfgId;
    }

    public final int getCountDown() {
        return this.countDown;
    }

    @Nullable
    public final VipDialogBean getPopConfig() {
        return this.popConfig;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    @Nullable
    public final VipLimitTimeDiscountFloatInfo getSusConfig() {
        return this.susConfig;
    }

    public int hashCode() {
        String str = this.cfgId;
        int iD = ij6.d(this.countDown, y02.c((str == null ? 0 : str.hashCode()) * 31, 31, this.responseTime), 31);
        VipDialogBean vipDialogBean = this.popConfig;
        int iHashCode = (iD + (vipDialogBean == null ? 0 : vipDialogBean.hashCode())) * 31;
        VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo = this.susConfig;
        int iHashCode2 = (iHashCode + (vipLimitTimeDiscountFloatInfo == null ? 0 : vipLimitTimeDiscountFloatInfo.hashCode())) * 31;
        String str2 = this.abtKey;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCountDown(int i2) {
        this.countDown = i2;
    }

    public final void setResponseTime(long j) {
        this.responseTime = j;
    }

    @NotNull
    public String toString() {
        return "VipLimitTimeDiscountInfo(cfgId=" + this.cfgId + ", responseTime=" + this.responseTime + ", countDown=" + this.countDown + ", popConfig=" + this.popConfig + ", susConfig=" + this.susConfig + ", abtKey=" + this.abtKey + ")";
    }

    public VipLimitTimeDiscountInfo(@Nullable String str, long j, int i2, @Nullable VipDialogBean vipDialogBean, @Nullable VipLimitTimeDiscountFloatInfo vipLimitTimeDiscountFloatInfo, @Nullable String str2) {
        this.cfgId = str;
        this.responseTime = j;
        this.countDown = i2;
        this.popConfig = vipDialogBean;
        this.susConfig = vipLimitTimeDiscountFloatInfo;
        this.abtKey = str2;
    }
}
