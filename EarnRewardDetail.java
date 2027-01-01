package com.newleaf.app.android.victor.rewards;

import com.google.gson.annotations.Expose;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002By\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0010\u0010\u001e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0010\u0010$\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u0016J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b)\u0010(J\u009e\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b,\u0010 J\u0010\u0010-\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b-\u0010\u0016J\u001a\u0010/\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00101\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u00105R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b6\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u00105R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b9\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010 R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b<\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b=\u0010\u0016R\"\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00101\u001a\u0004\b>\u0010\u0016\"\u0004\b?\u00105R\u0017\u0010\u000e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b@\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\bA\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\bB\u0010 R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010C\u001a\u0004\b\u0012\u0010(R\"\u0010\u0013\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u0010(\"\u0004\bE\u0010FR\"\u0010G\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010C\u001a\u0004\bH\u0010(\"\u0004\bI\u0010F¨\u0006J"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/EarnRewardDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "", "day", "bonus", "bonus_extra", "next_day_extra", "times", "", "event_id", "bonus_expire_day", "bonus_expire_day_extra", "end_time", "start_time", "interval", "date", "", "is_today", "loadAd", "<init>", "(IIIIILjava/lang/String;IIIIILjava/lang/String;ZZ)V", "()I", "expireDay", "bonusExtra", "extraExpireDay", "component1", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Z", "component14", "copy", "(IIIIILjava/lang/String;IIIIILjava/lang/String;ZZ)Lcom/newleaf/app/android/victor/rewards/EarnRewardDetail;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getDay", "getBonus", "setBonus", "(I)V", "getBonus_extra", "getNext_day_extra", "setNext_day_extra", "getTimes", "Ljava/lang/String;", "getEvent_id", "getBonus_expire_day", "getBonus_expire_day_extra", "getEnd_time", "setEnd_time", "getStart_time", "getInterval", "getDate", "Z", "getLoadAd", "setLoadAd", "(Z)V", "enable", "getEnable", "setEnable", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EarnRewardDetail extends BaseBean {
    private int bonus;
    private final int bonus_expire_day;
    private final int bonus_expire_day_extra;
    private final int bonus_extra;

    @NotNull
    private final String date;
    private final int day;

    @Expose(deserialize = false, serialize = false)
    private boolean enable;
    private int end_time;

    @Nullable
    private final String event_id;
    private final int interval;
    private final boolean is_today;
    private boolean loadAd;
    private int next_day_extra;
    private final int start_time;
    private final int times;

    public EarnRewardDetail(int i2, int i3, int i4, int i5, int i6, @Nullable String str, int i7, int i8, int i9, int i10, int i11, @NotNull String str2, boolean z, boolean z2) {
        str2.getClass();
        this.day = i2;
        this.bonus = i3;
        this.bonus_extra = i4;
        this.next_day_extra = i5;
        this.times = i6;
        this.event_id = str;
        this.bonus_expire_day = i7;
        this.bonus_expire_day_extra = i8;
        this.end_time = i9;
        this.start_time = i10;
        this.interval = i11;
        this.date = str2;
        this.is_today = z;
        this.loadAd = z2;
    }

    /* JADX INFO: renamed from: bonus, reason: from getter */
    public int getBonus() {
        return this.bonus;
    }

    /* JADX INFO: renamed from: bonusExtra, reason: from getter */
    public int getBonus_extra() {
        return this.bonus_extra;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getStart_time() {
        return this.start_time;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getInterval() {
        return this.interval;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIs_today() {
        return this.is_today;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getLoadAd() {
        return this.loadAd;
    }

    public final int component2() {
        return this.bonus;
    }

    public final int component3() {
        return this.bonus_extra;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTimes() {
        return this.times;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEvent_id() {
        return this.event_id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBonus_expire_day() {
        return this.bonus_expire_day;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBonus_expire_day_extra() {
        return this.bonus_expire_day_extra;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getEnd_time() {
        return this.end_time;
    }

    @NotNull
    public final EarnRewardDetail copy(int day, int bonus, int bonus_extra, int next_day_extra, int times, @Nullable String event_id, int bonus_expire_day, int bonus_expire_day_extra, int end_time, int start_time, int interval, @NotNull String date, boolean is_today, boolean loadAd) {
        date.getClass();
        return new EarnRewardDetail(day, bonus, bonus_extra, next_day_extra, times, event_id, bonus_expire_day, bonus_expire_day_extra, end_time, start_time, interval, date, is_today, loadAd);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EarnRewardDetail)) {
            return false;
        }
        EarnRewardDetail earnRewardDetail = (EarnRewardDetail) other;
        return this.day == earnRewardDetail.day && this.bonus == earnRewardDetail.bonus && this.bonus_extra == earnRewardDetail.bonus_extra && this.next_day_extra == earnRewardDetail.next_day_extra && this.times == earnRewardDetail.times && Intrinsics.b(this.event_id, earnRewardDetail.event_id) && this.bonus_expire_day == earnRewardDetail.bonus_expire_day && this.bonus_expire_day_extra == earnRewardDetail.bonus_expire_day_extra && this.end_time == earnRewardDetail.end_time && this.start_time == earnRewardDetail.start_time && this.interval == earnRewardDetail.interval && Intrinsics.b(this.date, earnRewardDetail.date) && this.is_today == earnRewardDetail.is_today && this.loadAd == earnRewardDetail.loadAd;
    }

    public int expireDay() {
        return this.bonus_expire_day;
    }

    public int extraExpireDay() {
        return this.bonus_expire_day_extra;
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

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getEnd_time() {
        return this.end_time;
    }

    @Nullable
    public final String getEvent_id() {
        return this.event_id;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final boolean getLoadAd() {
        return this.loadAd;
    }

    public final int getNext_day_extra() {
        return this.next_day_extra;
    }

    public final int getStart_time() {
        return this.start_time;
    }

    public final int getTimes() {
        return this.times;
    }

    public int hashCode() {
        int iD = ij6.d(this.times, ij6.d(this.next_day_extra, ij6.d(this.bonus_extra, ij6.d(this.bonus, Integer.hashCode(this.day) * 31, 31), 31), 31), 31);
        String str = this.event_id;
        return Boolean.hashCode(this.loadAd) + qub.a(y02.d(ij6.d(this.interval, ij6.d(this.start_time, ij6.d(this.end_time, ij6.d(this.bonus_expire_day_extra, ij6.d(this.bonus_expire_day, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31, this.date), 31, this.is_today);
    }

    public final boolean is_today() {
        return this.is_today;
    }

    public final void setBonus(int i2) {
        this.bonus = i2;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnd_time(int i2) {
        this.end_time = i2;
    }

    public final void setLoadAd(boolean z) {
        this.loadAd = z;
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
        int i6 = this.times;
        String str = this.event_id;
        int i7 = this.bonus_expire_day;
        int i8 = this.bonus_expire_day_extra;
        int i9 = this.end_time;
        int i10 = this.start_time;
        int i11 = this.interval;
        String str2 = this.date;
        boolean z = this.is_today;
        boolean z2 = this.loadAd;
        StringBuilder sbM = jl5.m(i2, i3, "EarnRewardDetail(day=", ", bonus=", ", bonus_extra=");
        dv9.r(i4, i5, ", next_day_extra=", ", times=", sbM);
        y02.p(i6, ", event_id=", str, ", bonus_expire_day=", sbM);
        dv9.r(i7, i8, ", bonus_expire_day_extra=", ", end_time=", sbM);
        dv9.r(i9, i10, ", start_time=", ", interval=", sbM);
        y02.p(i11, ", date=", str2, ", is_today=", sbM);
        sbM.append(z);
        sbM.append(", loadAd=");
        sbM.append(z2);
        sbM.append(")");
        return sbM.toString();
    }
}
