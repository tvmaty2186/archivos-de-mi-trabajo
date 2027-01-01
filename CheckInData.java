package com.newleaf.app.android.victor.rewards.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.Account;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003123Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jw\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010/\u001a\u000200HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00064"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "next_day", "next_day_extra", "checked", "checked_extra", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "list", "", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInDataDetail;", "streakList", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$StreakCheckInData;", "rewards", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData;", "<init>", "(IIIIILcom/newleaf/app/android/victor/bean/Account;Ljava/util/List;Ljava/util/List;Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData;)V", "getDay", "()I", "getNext_day", "getNext_day_extra", "getChecked", "getChecked_extra", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "getList", "()Ljava/util/List;", "getStreakList", "getRewards", "()Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CheckInDataDetail", "StreakCheckInData", "CheckInRewardData", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckInData extends BaseBean {

    @Nullable
    private final Account account;
    private final int checked;
    private final int checked_extra;
    private final int day;

    @Nullable
    private final List<CheckInDataDetail> list;
    private final int next_day;
    private final int next_day_extra;

    @Nullable
    private final CheckInRewardData rewards;

    @SerializedName("extra_list")
    @Nullable
    private final List<StreakCheckInData> streakList;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001a¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInDataDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "bonus", "bonus_extra", "next_day_extra", "bonus_expire_day", "bonus_expire_day_extra", "date", "", "is_today", "", "<init>", "(IIIIIILjava/lang/String;Z)V", "getDay", "()I", "getBonus", "getBonus_extra", "getNext_day_extra", "setNext_day_extra", "(I)V", "getBonus_expire_day", "getBonus_expire_day_extra", "getDate", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckInDataDetail extends BaseBean {
        private final int bonus;
        private final int bonus_expire_day;
        private final int bonus_expire_day_extra;
        private final int bonus_extra;

        @NotNull
        private final String date;
        private final int day;
        private final boolean is_today;
        private int next_day_extra;

        public CheckInDataDetail(int i2, int i3, int i4, int i5, int i6, int i7, @NotNull String str, boolean z) {
            str.getClass();
            this.day = i2;
            this.bonus = i3;
            this.bonus_extra = i4;
            this.next_day_extra = i5;
            this.bonus_expire_day = i6;
            this.bonus_expire_day_extra = i7;
            this.date = str;
            this.is_today = z;
        }

        public static /* synthetic */ CheckInDataDetail copy$default(CheckInDataDetail checkInDataDetail, int i2, int i3, int i4, int i5, int i6, int i7, String str, boolean z, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i2 = checkInDataDetail.day;
            }
            if ((i8 & 2) != 0) {
                i3 = checkInDataDetail.bonus;
            }
            if ((i8 & 4) != 0) {
                i4 = checkInDataDetail.bonus_extra;
            }
            if ((i8 & 8) != 0) {
                i5 = checkInDataDetail.next_day_extra;
            }
            if ((i8 & 16) != 0) {
                i6 = checkInDataDetail.bonus_expire_day;
            }
            if ((i8 & 32) != 0) {
                i7 = checkInDataDetail.bonus_expire_day_extra;
            }
            if ((i8 & 64) != 0) {
                str = checkInDataDetail.date;
            }
            if ((i8 & 128) != 0) {
                z = checkInDataDetail.is_today;
            }
            String str2 = str;
            boolean z2 = z;
            int i9 = i6;
            int i10 = i7;
            return checkInDataDetail.copy(i2, i3, i4, i5, i9, i10, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBonus_extra() {
            return this.bonus_extra;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getNext_day_extra() {
            return this.next_day_extra;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBonus_expire_day() {
            return this.bonus_expire_day;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getBonus_expire_day_extra() {
            return this.bonus_expire_day_extra;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIs_today() {
            return this.is_today;
        }

        @NotNull
        public final CheckInDataDetail copy(int day, int bonus, int bonus_extra, int next_day_extra, int bonus_expire_day, int bonus_expire_day_extra, @NotNull String date, boolean is_today) {
            date.getClass();
            return new CheckInDataDetail(day, bonus, bonus_extra, next_day_extra, bonus_expire_day, bonus_expire_day_extra, date, is_today);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInDataDetail)) {
                return false;
            }
            CheckInDataDetail checkInDataDetail = (CheckInDataDetail) other;
            return this.day == checkInDataDetail.day && this.bonus == checkInDataDetail.bonus && this.bonus_extra == checkInDataDetail.bonus_extra && this.next_day_extra == checkInDataDetail.next_day_extra && this.bonus_expire_day == checkInDataDetail.bonus_expire_day && this.bonus_expire_day_extra == checkInDataDetail.bonus_expire_day_extra && Intrinsics.b(this.date, checkInDataDetail.date) && this.is_today == checkInDataDetail.is_today;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getBonus_expire_day() {
            return this.bonus_expire_day;
        }

        public final int getBonus_expire_day_extra() {
            return this.bonus_expire_day_extra;
        }

        public final int getBonus_extra() {
            return this.bonus_extra;
        }

        @NotNull
        public final String getDate() {
            return this.date;
        }

        public final int getDay() {
            return this.day;
        }

        public final int getNext_day_extra() {
            return this.next_day_extra;
        }

        public int hashCode() {
            return Boolean.hashCode(this.is_today) + y02.d(ij6.d(this.bonus_expire_day_extra, ij6.d(this.bonus_expire_day, ij6.d(this.next_day_extra, ij6.d(this.bonus_extra, ij6.d(this.bonus, Integer.hashCode(this.day) * 31, 31), 31), 31), 31), 31), 31, this.date);
        }

        public final boolean is_today() {
            return this.is_today;
        }

        public final void setNext_day_extra(int i2) {
            this.next_day_extra = i2;
        }

        @NotNull
        public String toString() {
            int i2 = this.day;
            int i3 = this.bonus;
            int i4 = this.bonus_extra;
            int i5 = this.next_day_extra;
            int i6 = this.bonus_expire_day;
            int i7 = this.bonus_expire_day_extra;
            String str = this.date;
            boolean z = this.is_today;
            StringBuilder sbM = jl5.m(i2, i3, "CheckInDataDetail(day=", ", bonus=", ", bonus_extra=");
            dv9.r(i4, i5, ", next_day_extra=", ", bonus_expire_day=", sbM);
            dv9.r(i6, i7, ", bonus_expire_day_extra=", ", date=", sbM);
            sbM.append(str);
            sbM.append(", is_today=");
            sbM.append(z);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JW\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bonus", "", "bonusExpireDay", "bonusExtra", "bonusExpireDayExtra", "bonusMulti", "bonusExpireDayMulti", "bonusMultiList", "", "Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData$BonusMultiData;", "<init>", "(IIIIIILjava/util/List;)V", "getBonus", "()I", "getBonusExpireDay", "getBonusExtra", "getBonusExpireDayExtra", "getBonusMulti", "getBonusExpireDayMulti", "getBonusMultiList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "", "BonusMultiData", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckInRewardData extends BaseBean {
        private final int bonus;

        @SerializedName("bonus_expire_day")
        private final int bonusExpireDay;

        @SerializedName("bonus_expire_day_extra")
        private final int bonusExpireDayExtra;

        @SerializedName("bonus_expire_day_multi")
        private final int bonusExpireDayMulti;

        @SerializedName("bonus_extra")
        private final int bonusExtra;

        @SerializedName("bonus_multi")
        private final int bonusMulti;

        @SerializedName("bonus_multi_list")
        @Nullable
        private final List<BonusMultiData> bonusMultiList;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$CheckInRewardData$BonusMultiData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "bonus", "bonus_expire_day", "<init>", "(III)V", "getDay", "()I", "getBonus", "getBonus_expire_day", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class BonusMultiData extends BaseBean {
            private final int bonus;
            private final int bonus_expire_day;
            private final int day;

            public BonusMultiData(int i2, int i3, int i4) {
                this.day = i2;
                this.bonus = i3;
                this.bonus_expire_day = i4;
            }

            public static /* synthetic */ BonusMultiData copy$default(BonusMultiData bonusMultiData, int i2, int i3, int i4, int i5, Object obj) {
                if ((i5 & 1) != 0) {
                    i2 = bonusMultiData.day;
                }
                if ((i5 & 2) != 0) {
                    i3 = bonusMultiData.bonus;
                }
                if ((i5 & 4) != 0) {
                    i4 = bonusMultiData.bonus_expire_day;
                }
                return bonusMultiData.copy(i2, i3, i4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getDay() {
                return this.day;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getBonus() {
                return this.bonus;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getBonus_expire_day() {
                return this.bonus_expire_day;
            }

            @NotNull
            public final BonusMultiData copy(int day, int bonus, int bonus_expire_day) {
                return new BonusMultiData(day, bonus, bonus_expire_day);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BonusMultiData)) {
                    return false;
                }
                BonusMultiData bonusMultiData = (BonusMultiData) other;
                return this.day == bonusMultiData.day && this.bonus == bonusMultiData.bonus && this.bonus_expire_day == bonusMultiData.bonus_expire_day;
            }

            public final int getBonus() {
                return this.bonus;
            }

            public final int getBonus_expire_day() {
                return this.bonus_expire_day;
            }

            public final int getDay() {
                return this.day;
            }

            public int hashCode() {
                return Integer.hashCode(this.bonus_expire_day) + ij6.d(this.bonus, Integer.hashCode(this.day) * 31, 31);
            }

            @NotNull
            public String toString() {
                int i2 = this.day;
                int i3 = this.bonus;
                return js1.k(jl5.m(i2, i3, "BonusMultiData(day=", ", bonus=", ", bonus_expire_day="), ")", this.bonus_expire_day);
            }
        }

        public CheckInRewardData(int i2, int i3, int i4, int i5, int i6, int i7, @Nullable List<BonusMultiData> list) {
            this.bonus = i2;
            this.bonusExpireDay = i3;
            this.bonusExtra = i4;
            this.bonusExpireDayExtra = i5;
            this.bonusMulti = i6;
            this.bonusExpireDayMulti = i7;
            this.bonusMultiList = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CheckInRewardData copy$default(CheckInRewardData checkInRewardData, int i2, int i3, int i4, int i5, int i6, int i7, List list, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i2 = checkInRewardData.bonus;
            }
            if ((i8 & 2) != 0) {
                i3 = checkInRewardData.bonusExpireDay;
            }
            if ((i8 & 4) != 0) {
                i4 = checkInRewardData.bonusExtra;
            }
            if ((i8 & 8) != 0) {
                i5 = checkInRewardData.bonusExpireDayExtra;
            }
            if ((i8 & 16) != 0) {
                i6 = checkInRewardData.bonusMulti;
            }
            if ((i8 & 32) != 0) {
                i7 = checkInRewardData.bonusExpireDayMulti;
            }
            if ((i8 & 64) != 0) {
                list = checkInRewardData.bonusMultiList;
            }
            int i9 = i7;
            List list2 = list;
            int i10 = i6;
            int i11 = i4;
            return checkInRewardData.copy(i2, i3, i11, i5, i10, i9, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBonusExpireDay() {
            return this.bonusExpireDay;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBonusExtra() {
            return this.bonusExtra;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBonusExpireDayExtra() {
            return this.bonusExpireDayExtra;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBonusMulti() {
            return this.bonusMulti;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getBonusExpireDayMulti() {
            return this.bonusExpireDayMulti;
        }

        @Nullable
        public final List<BonusMultiData> component7() {
            return this.bonusMultiList;
        }

        @NotNull
        public final CheckInRewardData copy(int bonus, int bonusExpireDay, int bonusExtra, int bonusExpireDayExtra, int bonusMulti, int bonusExpireDayMulti, @Nullable List<BonusMultiData> bonusMultiList) {
            return new CheckInRewardData(bonus, bonusExpireDay, bonusExtra, bonusExpireDayExtra, bonusMulti, bonusExpireDayMulti, bonusMultiList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInRewardData)) {
                return false;
            }
            CheckInRewardData checkInRewardData = (CheckInRewardData) other;
            return this.bonus == checkInRewardData.bonus && this.bonusExpireDay == checkInRewardData.bonusExpireDay && this.bonusExtra == checkInRewardData.bonusExtra && this.bonusExpireDayExtra == checkInRewardData.bonusExpireDayExtra && this.bonusMulti == checkInRewardData.bonusMulti && this.bonusExpireDayMulti == checkInRewardData.bonusExpireDayMulti && Intrinsics.b(this.bonusMultiList, checkInRewardData.bonusMultiList);
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getBonusExpireDay() {
            return this.bonusExpireDay;
        }

        public final int getBonusExpireDayExtra() {
            return this.bonusExpireDayExtra;
        }

        public final int getBonusExpireDayMulti() {
            return this.bonusExpireDayMulti;
        }

        public final int getBonusExtra() {
            return this.bonusExtra;
        }

        public final int getBonusMulti() {
            return this.bonusMulti;
        }

        @Nullable
        public final List<BonusMultiData> getBonusMultiList() {
            return this.bonusMultiList;
        }

        public int hashCode() {
            int iD = ij6.d(this.bonusExpireDayMulti, ij6.d(this.bonusMulti, ij6.d(this.bonusExpireDayExtra, ij6.d(this.bonusExtra, ij6.d(this.bonusExpireDay, Integer.hashCode(this.bonus) * 31, 31), 31), 31), 31), 31);
            List<BonusMultiData> list = this.bonusMultiList;
            return iD + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            int i2 = this.bonus;
            int i3 = this.bonusExpireDay;
            int i4 = this.bonusExtra;
            int i5 = this.bonusExpireDayExtra;
            int i6 = this.bonusMulti;
            int i7 = this.bonusExpireDayMulti;
            List<BonusMultiData> list = this.bonusMultiList;
            StringBuilder sbM = jl5.m(i2, i3, "CheckInRewardData(bonus=", ", bonusExpireDay=", ", bonusExtra=");
            dv9.r(i4, i5, ", bonusExpireDayExtra=", ", bonusMulti=", sbM);
            dv9.r(i6, i7, ", bonusExpireDayMulti=", ", bonusMultiList=", sbM);
            return dv9.m(sbM, list, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/CheckInData$StreakCheckInData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "day", "", "bonus", "isReceived", "bonusExpireDay", "<init>", "(IIII)V", "getDay", "()I", "getBonus", "getBonusExpireDay", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StreakCheckInData extends BaseBean {
        private final int bonus;

        @SerializedName("bonus_expire_day")
        private final int bonusExpireDay;
        private final int day;

        @SerializedName("is_received")
        private final int isReceived;

        public StreakCheckInData(int i2, int i3, int i4, int i5) {
            this.day = i2;
            this.bonus = i3;
            this.isReceived = i4;
            this.bonusExpireDay = i5;
        }

        public static /* synthetic */ StreakCheckInData copy$default(StreakCheckInData streakCheckInData, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = streakCheckInData.day;
            }
            if ((i6 & 2) != 0) {
                i3 = streakCheckInData.bonus;
            }
            if ((i6 & 4) != 0) {
                i4 = streakCheckInData.isReceived;
            }
            if ((i6 & 8) != 0) {
                i5 = streakCheckInData.bonusExpireDay;
            }
            return streakCheckInData.copy(i2, i3, i4, i5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBonus() {
            return this.bonus;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIsReceived() {
            return this.isReceived;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBonusExpireDay() {
            return this.bonusExpireDay;
        }

        @NotNull
        public final StreakCheckInData copy(int day, int bonus, int isReceived, int bonusExpireDay) {
            return new StreakCheckInData(day, bonus, isReceived, bonusExpireDay);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StreakCheckInData)) {
                return false;
            }
            StreakCheckInData streakCheckInData = (StreakCheckInData) other;
            return this.day == streakCheckInData.day && this.bonus == streakCheckInData.bonus && this.isReceived == streakCheckInData.isReceived && this.bonusExpireDay == streakCheckInData.bonusExpireDay;
        }

        public final int getBonus() {
            return this.bonus;
        }

        public final int getBonusExpireDay() {
            return this.bonusExpireDay;
        }

        public final int getDay() {
            return this.day;
        }

        public int hashCode() {
            return Integer.hashCode(this.bonusExpireDay) + ij6.d(this.isReceived, ij6.d(this.bonus, Integer.hashCode(this.day) * 31, 31), 31);
        }

        public final int isReceived() {
            return this.isReceived;
        }

        @NotNull
        public String toString() {
            return js1.h(this.isReceived, this.bonusExpireDay, ", bonusExpireDay=", ")", jl5.m(this.day, this.bonus, "StreakCheckInData(day=", ", bonus=", ", isReceived="));
        }
    }

    public CheckInData(int i2, int i3, int i4, int i5, int i6, @Nullable Account account, @Nullable List<CheckInDataDetail> list, @Nullable List<StreakCheckInData> list2, @Nullable CheckInRewardData checkInRewardData) {
        this.day = i2;
        this.next_day = i3;
        this.next_day_extra = i4;
        this.checked = i5;
        this.checked_extra = i6;
        this.account = account;
        this.list = list;
        this.streakList = list2;
        this.rewards = checkInRewardData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInData copy$default(CheckInData checkInData, int i2, int i3, int i4, int i5, int i6, Account account, List list, List list2, CheckInRewardData checkInRewardData, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = checkInData.day;
        }
        if ((i7 & 2) != 0) {
            i3 = checkInData.next_day;
        }
        if ((i7 & 4) != 0) {
            i4 = checkInData.next_day_extra;
        }
        if ((i7 & 8) != 0) {
            i5 = checkInData.checked;
        }
        if ((i7 & 16) != 0) {
            i6 = checkInData.checked_extra;
        }
        if ((i7 & 32) != 0) {
            account = checkInData.account;
        }
        if ((i7 & 64) != 0) {
            list = checkInData.list;
        }
        if ((i7 & 128) != 0) {
            list2 = checkInData.streakList;
        }
        if ((i7 & 256) != 0) {
            checkInRewardData = checkInData.rewards;
        }
        List list3 = list2;
        CheckInRewardData checkInRewardData2 = checkInRewardData;
        Account account2 = account;
        List list4 = list;
        int i8 = i6;
        int i9 = i4;
        return checkInData.copy(i2, i3, i9, i5, i8, account2, list4, list3, checkInRewardData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNext_day() {
        return this.next_day;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getChecked_extra() {
        return this.checked_extra;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final List<CheckInDataDetail> component7() {
        return this.list;
    }

    @Nullable
    public final List<StreakCheckInData> component8() {
        return this.streakList;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CheckInRewardData getRewards() {
        return this.rewards;
    }

    @NotNull
    public final CheckInData copy(int day, int next_day, int next_day_extra, int checked, int checked_extra, @Nullable Account account, @Nullable List<CheckInDataDetail> list, @Nullable List<StreakCheckInData> streakList, @Nullable CheckInRewardData rewards) {
        return new CheckInData(day, next_day, next_day_extra, checked, checked_extra, account, list, streakList, rewards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInData)) {
            return false;
        }
        CheckInData checkInData = (CheckInData) other;
        return this.day == checkInData.day && this.next_day == checkInData.next_day && this.next_day_extra == checkInData.next_day_extra && this.checked == checkInData.checked && this.checked_extra == checkInData.checked_extra && Intrinsics.b(this.account, checkInData.account) && Intrinsics.b(this.list, checkInData.list) && Intrinsics.b(this.streakList, checkInData.streakList) && Intrinsics.b(this.rewards, checkInData.rewards);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    public final int getChecked() {
        return this.checked;
    }

    public final int getChecked_extra() {
        return this.checked_extra;
    }

    public final int getDay() {
        return this.day;
    }

    @Nullable
    public final List<CheckInDataDetail> getList() {
        return this.list;
    }

    public final int getNext_day() {
        return this.next_day;
    }

    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    @Nullable
    public final CheckInRewardData getRewards() {
        return this.rewards;
    }

    @Nullable
    public final List<StreakCheckInData> getStreakList() {
        return this.streakList;
    }

    public int hashCode() {
        int iD = ij6.d(this.checked_extra, ij6.d(this.checked, ij6.d(this.next_day_extra, ij6.d(this.next_day, Integer.hashCode(this.day) * 31, 31), 31), 31), 31);
        Account account = this.account;
        int iHashCode = (iD + (account == null ? 0 : account.hashCode())) * 31;
        List<CheckInDataDetail> list = this.list;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<StreakCheckInData> list2 = this.streakList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CheckInRewardData checkInRewardData = this.rewards;
        return iHashCode3 + (checkInRewardData != null ? checkInRewardData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.day;
        int i3 = this.next_day;
        int i4 = this.next_day_extra;
        int i5 = this.checked;
        int i6 = this.checked_extra;
        Account account = this.account;
        List<CheckInDataDetail> list = this.list;
        List<StreakCheckInData> list2 = this.streakList;
        CheckInRewardData checkInRewardData = this.rewards;
        StringBuilder sbM = jl5.m(i2, i3, "CheckInData(day=", ", next_day=", ", next_day_extra=");
        dv9.r(i4, i5, ", checked=", ", checked_extra=", sbM);
        sbM.append(i6);
        sbM.append(", account=");
        sbM.append(account);
        sbM.append(", list=");
        sbM.append(list);
        sbM.append(", streakList=");
        sbM.append(list2);
        sbM.append(", rewards=");
        sbM.append(checkInRewardData);
        sbM.append(")");
        return sbM.toString();
    }
}
