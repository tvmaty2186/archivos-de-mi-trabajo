package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "nextDay", "isChecked", "adNextDay", "isAdChecked", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask$CheckInListItem;", "<init>", "(IIIIILjava/util/List;)V", "getDay", "()I", "getNextDay", "getAdNextDay", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CheckInListItem", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckInTask extends BaseBean {

    @SerializedName("ad_next_day")
    private final int adNextDay;
    private final int day;

    @SerializedName("is_ad_checked")
    private final int isAdChecked;

    @SerializedName("is_checked")
    private final int isChecked;

    @Nullable
    private final List<CheckInListItem> list;

    @SerializedName("next_day")
    private final int nextDay;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0011¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInTask$CheckInListItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "rewardType", "rewardValue", "adRewardType", "adRewardValue", "checkInTime", "", "adCheckInTime", "date", "", "isToday", "<init>", "(IIIIIJJLjava/lang/String;I)V", "getDay", "()I", "getRewardType", "getRewardValue", "getAdRewardType", "getAdRewardValue", "getCheckInTime", "()J", "getAdCheckInTime", "getDate", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckInListItem extends BaseBean {

        @SerializedName("ad_checkin_time")
        private final long adCheckInTime;

        @SerializedName("ad_reward_type")
        private final int adRewardType;

        @SerializedName("ad_reward_value")
        private final int adRewardValue;

        @SerializedName("checkin_time")
        private final long checkInTime;

        @NotNull
        private final String date;
        private final int day;

        @SerializedName("is_today")
        private final int isToday;

        @SerializedName("reward_type")
        private final int rewardType;

        @SerializedName("reward_value")
        private final int rewardValue;

        public CheckInListItem(int i2, int i3, int i4, int i5, int i6, long j, long j2, @NotNull String str, int i7) {
            str.getClass();
            this.day = i2;
            this.rewardType = i3;
            this.rewardValue = i4;
            this.adRewardType = i5;
            this.adRewardValue = i6;
            this.checkInTime = j;
            this.adCheckInTime = j2;
            this.date = str;
            this.isToday = i7;
        }

        public static /* synthetic */ CheckInListItem copy$default(CheckInListItem checkInListItem, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i2 = checkInListItem.day;
            }
            if ((i8 & 2) != 0) {
                i3 = checkInListItem.rewardType;
            }
            if ((i8 & 4) != 0) {
                i4 = checkInListItem.rewardValue;
            }
            if ((i8 & 8) != 0) {
                i5 = checkInListItem.adRewardType;
            }
            if ((i8 & 16) != 0) {
                i6 = checkInListItem.adRewardValue;
            }
            if ((i8 & 32) != 0) {
                j = checkInListItem.checkInTime;
            }
            if ((i8 & 64) != 0) {
                j2 = checkInListItem.adCheckInTime;
            }
            if ((i8 & 128) != 0) {
                str = checkInListItem.date;
            }
            if ((i8 & 256) != 0) {
                i7 = checkInListItem.isToday;
            }
            long j3 = j2;
            long j4 = j;
            int i9 = i5;
            int i10 = i6;
            int i11 = i4;
            return checkInListItem.copy(i2, i3, i11, i9, i10, j4, j3, str, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRewardType() {
            return this.rewardType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRewardValue() {
            return this.rewardValue;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAdRewardType() {
            return this.adRewardType;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getAdRewardValue() {
            return this.adRewardValue;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getCheckInTime() {
            return this.checkInTime;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getAdCheckInTime() {
            return this.adCheckInTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getIsToday() {
            return this.isToday;
        }

        @NotNull
        public final CheckInListItem copy(int day, int rewardType, int rewardValue, int adRewardType, int adRewardValue, long checkInTime, long adCheckInTime, @NotNull String date, int isToday) {
            date.getClass();
            return new CheckInListItem(day, rewardType, rewardValue, adRewardType, adRewardValue, checkInTime, adCheckInTime, date, isToday);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInListItem)) {
                return false;
            }
            CheckInListItem checkInListItem = (CheckInListItem) other;
            return this.day == checkInListItem.day && this.rewardType == checkInListItem.rewardType && this.rewardValue == checkInListItem.rewardValue && this.adRewardType == checkInListItem.adRewardType && this.adRewardValue == checkInListItem.adRewardValue && this.checkInTime == checkInListItem.checkInTime && this.adCheckInTime == checkInListItem.adCheckInTime && Intrinsics.b(this.date, checkInListItem.date) && this.isToday == checkInListItem.isToday;
        }

        public final long getAdCheckInTime() {
            return this.adCheckInTime;
        }

        public final int getAdRewardType() {
            return this.adRewardType;
        }

        public final int getAdRewardValue() {
            return this.adRewardValue;
        }

        public final long getCheckInTime() {
            return this.checkInTime;
        }

        @NotNull
        public final String getDate() {
            return this.date;
        }

        public final int getDay() {
            return this.day;
        }

        public final int getRewardType() {
            return this.rewardType;
        }

        public final int getRewardValue() {
            return this.rewardValue;
        }

        public int hashCode() {
            return Integer.hashCode(this.isToday) + y02.d(y02.c(y02.c(ij6.d(this.adRewardValue, ij6.d(this.adRewardType, ij6.d(this.rewardValue, ij6.d(this.rewardType, Integer.hashCode(this.day) * 31, 31), 31), 31), 31), 31, this.checkInTime), 31, this.adCheckInTime), 31, this.date);
        }

        public final int isToday() {
            return this.isToday;
        }

        @NotNull
        public String toString() {
            int i2 = this.day;
            int i3 = this.rewardType;
            int i4 = this.rewardValue;
            int i5 = this.adRewardType;
            int i6 = this.adRewardValue;
            long j = this.checkInTime;
            long j2 = this.adCheckInTime;
            String str = this.date;
            int i7 = this.isToday;
            StringBuilder sbM = jl5.m(i2, i3, "CheckInListItem(day=", ", rewardType=", ", rewardValue=");
            dv9.r(i4, i5, ", adRewardType=", ", adRewardValue=", sbM);
            sbM.append(i6);
            sbM.append(", checkInTime=");
            sbM.append(j);
            ij6.y(sbM, j2, ", adCheckInTime=", ", date=");
            return qub.e(i7, str, ", isToday=", ")", sbM);
        }
    }

    public CheckInTask(int i2, int i3, int i4, int i5, int i6, @Nullable List<CheckInListItem> list) {
        this.day = i2;
        this.nextDay = i3;
        this.isChecked = i4;
        this.adNextDay = i5;
        this.isAdChecked = i6;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInTask copy$default(CheckInTask checkInTask, int i2, int i3, int i4, int i5, int i6, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = checkInTask.day;
        }
        if ((i7 & 2) != 0) {
            i3 = checkInTask.nextDay;
        }
        if ((i7 & 4) != 0) {
            i4 = checkInTask.isChecked;
        }
        if ((i7 & 8) != 0) {
            i5 = checkInTask.adNextDay;
        }
        if ((i7 & 16) != 0) {
            i6 = checkInTask.isAdChecked;
        }
        if ((i7 & 32) != 0) {
            list = checkInTask.list;
        }
        int i8 = i6;
        List list2 = list;
        return checkInTask.copy(i2, i3, i4, i5, i8, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNextDay() {
        return this.nextDay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAdNextDay() {
        return this.adNextDay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getIsAdChecked() {
        return this.isAdChecked;
    }

    @Nullable
    public final List<CheckInListItem> component6() {
        return this.list;
    }

    @NotNull
    public final CheckInTask copy(int day, int nextDay, int isChecked, int adNextDay, int isAdChecked, @Nullable List<CheckInListItem> list) {
        return new CheckInTask(day, nextDay, isChecked, adNextDay, isAdChecked, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInTask)) {
            return false;
        }
        CheckInTask checkInTask = (CheckInTask) other;
        return this.day == checkInTask.day && this.nextDay == checkInTask.nextDay && this.isChecked == checkInTask.isChecked && this.adNextDay == checkInTask.adNextDay && this.isAdChecked == checkInTask.isAdChecked && Intrinsics.b(this.list, checkInTask.list);
    }

    public final int getAdNextDay() {
        return this.adNextDay;
    }

    public final int getDay() {
        return this.day;
    }

    @Nullable
    public final List<CheckInListItem> getList() {
        return this.list;
    }

    public final int getNextDay() {
        return this.nextDay;
    }

    public int hashCode() {
        int iD = ij6.d(this.isAdChecked, ij6.d(this.adNextDay, ij6.d(this.isChecked, ij6.d(this.nextDay, Integer.hashCode(this.day) * 31, 31), 31), 31), 31);
        List<CheckInListItem> list = this.list;
        return iD + (list == null ? 0 : list.hashCode());
    }

    public final int isAdChecked() {
        return this.isAdChecked;
    }

    public final int isChecked() {
        return this.isChecked;
    }

    @NotNull
    public String toString() {
        int i2 = this.day;
        int i3 = this.nextDay;
        int i4 = this.isChecked;
        int i5 = this.adNextDay;
        int i6 = this.isAdChecked;
        List<CheckInListItem> list = this.list;
        StringBuilder sbM = jl5.m(i2, i3, "CheckInTask(day=", ", nextDay=", ", isChecked=");
        dv9.r(i4, i5, ", adNextDay=", ", isAdChecked=", sbM);
        sbM.append(i6);
        sbM.append(", list=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
