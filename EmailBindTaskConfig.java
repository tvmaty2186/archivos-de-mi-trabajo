package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003JT\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/bean/EmailBindTaskConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "enable", "", "daily_num", "", "gap_day", "max_num", "ali_ipa_sdk_init", "remindPosition", "", "<init>", "(ZIIILjava/lang/Boolean;Ljava/util/List;)V", "getEnable", "()Z", "getDaily_num", "()I", "getGap_day", "getMax_num", "getAli_ipa_sdk_init", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemindPosition", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ZIIILjava/lang/Boolean;Ljava/util/List;)Lcom/newleaf/app/android/victor/bean/EmailBindTaskConfig;", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmailBindTaskConfig extends BaseBean {

    @Nullable
    private final Boolean ali_ipa_sdk_init;
    private final int daily_num;
    private final boolean enable;
    private final int gap_day;
    private final int max_num;

    @SerializedName("remind_position")
    @Nullable
    private final List<Integer> remindPosition;

    public /* synthetic */ EmailBindTaskConfig(boolean z, int i2, int i3, int i4, Boolean bool, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i2, i3, i4, (i5 & 16) != 0 ? Boolean.FALSE : bool, (i5 & 32) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmailBindTaskConfig copy$default(EmailBindTaskConfig emailBindTaskConfig, boolean z, int i2, int i3, int i4, Boolean bool, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = emailBindTaskConfig.enable;
        }
        if ((i5 & 2) != 0) {
            i2 = emailBindTaskConfig.daily_num;
        }
        if ((i5 & 4) != 0) {
            i3 = emailBindTaskConfig.gap_day;
        }
        if ((i5 & 8) != 0) {
            i4 = emailBindTaskConfig.max_num;
        }
        if ((i5 & 16) != 0) {
            bool = emailBindTaskConfig.ali_ipa_sdk_init;
        }
        if ((i5 & 32) != 0) {
            list = emailBindTaskConfig.remindPosition;
        }
        Boolean bool2 = bool;
        List list2 = list;
        return emailBindTaskConfig.copy(z, i2, i3, i4, bool2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDaily_num() {
        return this.daily_num;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGap_day() {
        return this.gap_day;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMax_num() {
        return this.max_num;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAli_ipa_sdk_init() {
        return this.ali_ipa_sdk_init;
    }

    @Nullable
    public final List<Integer> component6() {
        return this.remindPosition;
    }

    @NotNull
    public final EmailBindTaskConfig copy(boolean enable, int daily_num, int gap_day, int max_num, @Nullable Boolean ali_ipa_sdk_init, @Nullable List<Integer> remindPosition) {
        return new EmailBindTaskConfig(enable, daily_num, gap_day, max_num, ali_ipa_sdk_init, remindPosition);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailBindTaskConfig)) {
            return false;
        }
        EmailBindTaskConfig emailBindTaskConfig = (EmailBindTaskConfig) other;
        return this.enable == emailBindTaskConfig.enable && this.daily_num == emailBindTaskConfig.daily_num && this.gap_day == emailBindTaskConfig.gap_day && this.max_num == emailBindTaskConfig.max_num && Intrinsics.b(this.ali_ipa_sdk_init, emailBindTaskConfig.ali_ipa_sdk_init) && Intrinsics.b(this.remindPosition, emailBindTaskConfig.remindPosition);
    }

    @Nullable
    public final Boolean getAli_ipa_sdk_init() {
        return this.ali_ipa_sdk_init;
    }

    public final int getDaily_num() {
        return this.daily_num;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getGap_day() {
        return this.gap_day;
    }

    public final int getMax_num() {
        return this.max_num;
    }

    @Nullable
    public final List<Integer> getRemindPosition() {
        return this.remindPosition;
    }

    public int hashCode() {
        int iD = ij6.d(this.max_num, ij6.d(this.gap_day, ij6.d(this.daily_num, Boolean.hashCode(this.enable) * 31, 31), 31), 31);
        Boolean bool = this.ali_ipa_sdk_init;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Integer> list = this.remindPosition;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        boolean z = this.enable;
        int i2 = this.daily_num;
        int i3 = this.gap_day;
        int i4 = this.max_num;
        Boolean bool = this.ali_ipa_sdk_init;
        List<Integer> list = this.remindPosition;
        StringBuilder sb = new StringBuilder("EmailBindTaskConfig(enable=");
        sb.append(z);
        sb.append(", daily_num=");
        sb.append(i2);
        sb.append(", gap_day=");
        dv9.r(i3, i4, ", max_num=", ", ali_ipa_sdk_init=", sb);
        sb.append(bool);
        sb.append(", remindPosition=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public EmailBindTaskConfig(boolean z, int i2, int i3, int i4, @Nullable Boolean bool, @Nullable List<Integer> list) {
        this.enable = z;
        this.daily_num = i2;
        this.gap_day = i3;
        this.max_num = i4;
        this.ali_ipa_sdk_init = bool;
        this.remindPosition = list;
    }
}
