package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.JumpValue;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003Ji\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/WhatsAppTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "condition", "", "conditionValue", "rewardType", "rewardValue", "jumpPos", "jumpValue", "Lcom/newleaf/app/android/victor/bean/JumpValue;", NotificationCompat.CATEGORY_STATUS, "whatsAppPhone", "", "whatsAppMsg", "<init>", "(IIIIILcom/newleaf/app/android/victor/bean/JumpValue;ILjava/lang/String;Ljava/lang/String;)V", "getCondition", "()I", "getConditionValue", "getRewardType", "getRewardValue", "getJumpPos", "getJumpValue", "()Lcom/newleaf/app/android/victor/bean/JumpValue;", "getStatus", "getWhatsAppPhone", "()Ljava/lang/String;", "getWhatsAppMsg", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WhatsAppTask extends BaseBean {
    private final int condition;

    @SerializedName("condition_value")
    private final int conditionValue;

    @SerializedName("jump_pos")
    private final int jumpPos;

    @SerializedName("jump_value")
    @Nullable
    private final JumpValue jumpValue;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;

    @SerializedName("whatsapp_msg")
    @Nullable
    private final String whatsAppMsg;

    @SerializedName("whatsapp_phone")
    @Nullable
    private final String whatsAppPhone;

    public WhatsAppTask(int i2, int i3, int i4, int i5, int i6, @Nullable JumpValue jumpValue, int i7, @Nullable String str, @Nullable String str2) {
        this.condition = i2;
        this.conditionValue = i3;
        this.rewardType = i4;
        this.rewardValue = i5;
        this.jumpPos = i6;
        this.jumpValue = jumpValue;
        this.status = i7;
        this.whatsAppPhone = str;
        this.whatsAppMsg = str2;
    }

    public static /* synthetic */ WhatsAppTask copy$default(WhatsAppTask whatsAppTask, int i2, int i3, int i4, int i5, int i6, JumpValue jumpValue, int i7, String str, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = whatsAppTask.condition;
        }
        if ((i8 & 2) != 0) {
            i3 = whatsAppTask.conditionValue;
        }
        if ((i8 & 4) != 0) {
            i4 = whatsAppTask.rewardType;
        }
        if ((i8 & 8) != 0) {
            i5 = whatsAppTask.rewardValue;
        }
        if ((i8 & 16) != 0) {
            i6 = whatsAppTask.jumpPos;
        }
        if ((i8 & 32) != 0) {
            jumpValue = whatsAppTask.jumpValue;
        }
        if ((i8 & 64) != 0) {
            i7 = whatsAppTask.status;
        }
        if ((i8 & 128) != 0) {
            str = whatsAppTask.whatsAppPhone;
        }
        if ((i8 & 256) != 0) {
            str2 = whatsAppTask.whatsAppMsg;
        }
        String str3 = str;
        String str4 = str2;
        JumpValue jumpValue2 = jumpValue;
        int i9 = i7;
        int i10 = i6;
        int i11 = i4;
        return whatsAppTask.copy(i2, i3, i11, i5, i10, jumpValue2, i9, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getConditionValue() {
        return this.conditionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final JumpValue getJumpValue() {
        return this.jumpValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWhatsAppPhone() {
        return this.whatsAppPhone;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWhatsAppMsg() {
        return this.whatsAppMsg;
    }

    @NotNull
    public final WhatsAppTask copy(int condition, int conditionValue, int rewardType, int rewardValue, int jumpPos, @Nullable JumpValue jumpValue, int status, @Nullable String whatsAppPhone, @Nullable String whatsAppMsg) {
        return new WhatsAppTask(condition, conditionValue, rewardType, rewardValue, jumpPos, jumpValue, status, whatsAppPhone, whatsAppMsg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppTask)) {
            return false;
        }
        WhatsAppTask whatsAppTask = (WhatsAppTask) other;
        return this.condition == whatsAppTask.condition && this.conditionValue == whatsAppTask.conditionValue && this.rewardType == whatsAppTask.rewardType && this.rewardValue == whatsAppTask.rewardValue && this.jumpPos == whatsAppTask.jumpPos && Intrinsics.b(this.jumpValue, whatsAppTask.jumpValue) && this.status == whatsAppTask.status && Intrinsics.b(this.whatsAppPhone, whatsAppTask.whatsAppPhone) && Intrinsics.b(this.whatsAppMsg, whatsAppTask.whatsAppMsg);
    }

    public final int getCondition() {
        return this.condition;
    }

    public final int getConditionValue() {
        return this.conditionValue;
    }

    public final int getJumpPos() {
        return this.jumpPos;
    }

    @Nullable
    public final JumpValue getJumpValue() {
        return this.jumpValue;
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

    @Nullable
    public final String getWhatsAppMsg() {
        return this.whatsAppMsg;
    }

    @Nullable
    public final String getWhatsAppPhone() {
        return this.whatsAppPhone;
    }

    public int hashCode() {
        int iD = ij6.d(this.jumpPos, ij6.d(this.rewardValue, ij6.d(this.rewardType, ij6.d(this.conditionValue, Integer.hashCode(this.condition) * 31, 31), 31), 31), 31);
        JumpValue jumpValue = this.jumpValue;
        int iD2 = ij6.d(this.status, (iD + (jumpValue == null ? 0 : jumpValue.hashCode())) * 31, 31);
        String str = this.whatsAppPhone;
        int iHashCode = (iD2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.whatsAppMsg;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.condition;
        int i3 = this.conditionValue;
        int i4 = this.rewardType;
        int i5 = this.rewardValue;
        int i6 = this.jumpPos;
        JumpValue jumpValue = this.jumpValue;
        int i7 = this.status;
        String str = this.whatsAppPhone;
        String str2 = this.whatsAppMsg;
        StringBuilder sbM = jl5.m(i2, i3, "WhatsAppTask(condition=", ", conditionValue=", ", rewardType=");
        dv9.r(i4, i5, ", rewardValue=", ", jumpPos=", sbM);
        sbM.append(i6);
        sbM.append(", jumpValue=");
        sbM.append(jumpValue);
        sbM.append(", status=");
        y02.p(i7, ", whatsAppPhone=", str, ", whatsAppMsg=", sbM);
        return dv9.l(sbM, str2, ")");
    }
}
