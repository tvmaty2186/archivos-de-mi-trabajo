package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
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
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\tHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/EmailBindTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "rewardType", "", "rewardValue", NotificationCompat.CATEGORY_STATUS, "unverified", "", "email", "", "<init>", "(IIIZLjava/lang/String;)V", "getRewardType", "()I", "getRewardValue", "getStatus", "getUnverified", "()Z", "getEmail", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmailBindTask extends BaseBean {

    @Nullable
    private final String email;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;
    private final boolean unverified;

    public EmailBindTask(int i2, int i3, int i4, boolean z, @Nullable String str) {
        this.rewardType = i2;
        this.rewardValue = i3;
        this.status = i4;
        this.unverified = z;
        this.email = str;
    }

    public static /* synthetic */ EmailBindTask copy$default(EmailBindTask emailBindTask, int i2, int i3, int i4, boolean z, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = emailBindTask.rewardType;
        }
        if ((i5 & 2) != 0) {
            i3 = emailBindTask.rewardValue;
        }
        if ((i5 & 4) != 0) {
            i4 = emailBindTask.status;
        }
        if ((i5 & 8) != 0) {
            z = emailBindTask.unverified;
        }
        if ((i5 & 16) != 0) {
            str = emailBindTask.email;
        }
        String str2 = str;
        int i6 = i4;
        return emailBindTask.copy(i2, i3, i6, z, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getUnverified() {
        return this.unverified;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final EmailBindTask copy(int rewardType, int rewardValue, int status, boolean unverified, @Nullable String email) {
        return new EmailBindTask(rewardType, rewardValue, status, unverified, email);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailBindTask)) {
            return false;
        }
        EmailBindTask emailBindTask = (EmailBindTask) other;
        return this.rewardType == emailBindTask.rewardType && this.rewardValue == emailBindTask.rewardValue && this.status == emailBindTask.status && this.unverified == emailBindTask.unverified && Intrinsics.b(this.email, emailBindTask.email);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getRewardValue() {
        return this.rewardValue;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean getUnverified() {
        return this.unverified;
    }

    public int hashCode() {
        int iA = qub.a(ij6.d(this.status, ij6.d(this.rewardValue, Integer.hashCode(this.rewardType) * 31, 31), 31), 31, this.unverified);
        String str = this.email;
        return iA + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.rewardType;
        int i3 = this.rewardValue;
        int i4 = this.status;
        boolean z = this.unverified;
        String str = this.email;
        StringBuilder sbM = jl5.m(i2, i3, "EmailBindTask(rewardType=", ", rewardValue=", ", status=");
        sbM.append(i4);
        sbM.append(", unverified=");
        sbM.append(z);
        sbM.append(", email=");
        return dv9.l(sbM, str, ")");
    }
}
