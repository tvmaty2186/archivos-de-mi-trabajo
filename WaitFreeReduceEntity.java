package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00063"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/WaitFreeReduceEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "adv_count_down", "", "adv_limit_times", "adv_used_times", "count_down", "min_wait_seconds", NotificationCompat.CATEGORY_STATUS, "unlock_chapters", "wait_hours", "wait_minutes", "<init>", "(IIIIIIIII)V", "getAdv_count_down", "()I", "setAdv_count_down", "(I)V", "getAdv_limit_times", "setAdv_limit_times", "getAdv_used_times", "setAdv_used_times", "getCount_down", "setCount_down", "getMin_wait_seconds", "setMin_wait_seconds", "getStatus", "setStatus", "getUnlock_chapters", "setUnlock_chapters", "getWait_hours", "setWait_hours", "getWait_minutes", "setWait_minutes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitFreeReduceEntity extends BaseBean {
    private int adv_count_down;
    private int adv_limit_times;
    private int adv_used_times;
    private int count_down;
    private int min_wait_seconds;
    private int status;
    private int unlock_chapters;
    private int wait_hours;
    private int wait_minutes;

    public WaitFreeReduceEntity(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.adv_count_down = i2;
        this.adv_limit_times = i3;
        this.adv_used_times = i4;
        this.count_down = i5;
        this.min_wait_seconds = i6;
        this.status = i7;
        this.unlock_chapters = i8;
        this.wait_hours = i9;
        this.wait_minutes = i10;
    }

    public static /* synthetic */ WaitFreeReduceEntity copy$default(WaitFreeReduceEntity waitFreeReduceEntity, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i2 = waitFreeReduceEntity.adv_count_down;
        }
        if ((i11 & 2) != 0) {
            i3 = waitFreeReduceEntity.adv_limit_times;
        }
        if ((i11 & 4) != 0) {
            i4 = waitFreeReduceEntity.adv_used_times;
        }
        if ((i11 & 8) != 0) {
            i5 = waitFreeReduceEntity.count_down;
        }
        if ((i11 & 16) != 0) {
            i6 = waitFreeReduceEntity.min_wait_seconds;
        }
        if ((i11 & 32) != 0) {
            i7 = waitFreeReduceEntity.status;
        }
        if ((i11 & 64) != 0) {
            i8 = waitFreeReduceEntity.unlock_chapters;
        }
        if ((i11 & 128) != 0) {
            i9 = waitFreeReduceEntity.wait_hours;
        }
        if ((i11 & 256) != 0) {
            i10 = waitFreeReduceEntity.wait_minutes;
        }
        int i12 = i9;
        int i13 = i10;
        int i14 = i7;
        int i15 = i8;
        int i16 = i6;
        int i17 = i4;
        return waitFreeReduceEntity.copy(i2, i3, i17, i5, i16, i14, i15, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAdv_count_down() {
        return this.adv_count_down;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAdv_limit_times() {
        return this.adv_limit_times;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdv_used_times() {
        return this.adv_used_times;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMin_wait_seconds() {
        return this.min_wait_seconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnlock_chapters() {
        return this.unlock_chapters;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getWait_hours() {
        return this.wait_hours;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getWait_minutes() {
        return this.wait_minutes;
    }

    @NotNull
    public final WaitFreeReduceEntity copy(int adv_count_down, int adv_limit_times, int adv_used_times, int count_down, int min_wait_seconds, int status, int unlock_chapters, int wait_hours, int wait_minutes) {
        return new WaitFreeReduceEntity(adv_count_down, adv_limit_times, adv_used_times, count_down, min_wait_seconds, status, unlock_chapters, wait_hours, wait_minutes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitFreeReduceEntity)) {
            return false;
        }
        WaitFreeReduceEntity waitFreeReduceEntity = (WaitFreeReduceEntity) other;
        return this.adv_count_down == waitFreeReduceEntity.adv_count_down && this.adv_limit_times == waitFreeReduceEntity.adv_limit_times && this.adv_used_times == waitFreeReduceEntity.adv_used_times && this.count_down == waitFreeReduceEntity.count_down && this.min_wait_seconds == waitFreeReduceEntity.min_wait_seconds && this.status == waitFreeReduceEntity.status && this.unlock_chapters == waitFreeReduceEntity.unlock_chapters && this.wait_hours == waitFreeReduceEntity.wait_hours && this.wait_minutes == waitFreeReduceEntity.wait_minutes;
    }

    public final int getAdv_count_down() {
        return this.adv_count_down;
    }

    public final int getAdv_limit_times() {
        return this.adv_limit_times;
    }

    public final int getAdv_used_times() {
        return this.adv_used_times;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    public final int getMin_wait_seconds() {
        return this.min_wait_seconds;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getUnlock_chapters() {
        return this.unlock_chapters;
    }

    public final int getWait_hours() {
        return this.wait_hours;
    }

    public final int getWait_minutes() {
        return this.wait_minutes;
    }

    public int hashCode() {
        return Integer.hashCode(this.wait_minutes) + ij6.d(this.wait_hours, ij6.d(this.unlock_chapters, ij6.d(this.status, ij6.d(this.min_wait_seconds, ij6.d(this.count_down, ij6.d(this.adv_used_times, ij6.d(this.adv_limit_times, Integer.hashCode(this.adv_count_down) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAdv_count_down(int i2) {
        this.adv_count_down = i2;
    }

    public final void setAdv_limit_times(int i2) {
        this.adv_limit_times = i2;
    }

    public final void setAdv_used_times(int i2) {
        this.adv_used_times = i2;
    }

    public final void setCount_down(int i2) {
        this.count_down = i2;
    }

    public final void setMin_wait_seconds(int i2) {
        this.min_wait_seconds = i2;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setUnlock_chapters(int i2) {
        this.unlock_chapters = i2;
    }

    public final void setWait_hours(int i2) {
        this.wait_hours = i2;
    }

    public final void setWait_minutes(int i2) {
        this.wait_minutes = i2;
    }

    @NotNull
    public String toString() {
        int i2 = this.adv_count_down;
        int i3 = this.adv_limit_times;
        int i4 = this.adv_used_times;
        int i5 = this.count_down;
        int i6 = this.min_wait_seconds;
        int i7 = this.status;
        int i8 = this.unlock_chapters;
        int i9 = this.wait_hours;
        int i10 = this.wait_minutes;
        StringBuilder sbM = jl5.m(i2, i3, "WaitFreeReduceEntity(adv_count_down=", ", adv_limit_times=", ", adv_used_times=");
        dv9.r(i4, i5, ", count_down=", ", min_wait_seconds=", sbM);
        dv9.r(i6, i7, ", status=", ", unlock_chapters=", sbM);
        dv9.r(i8, i9, ", wait_hours=", ", wait_minutes=", sbM);
        return js1.k(sbM, ")", i10);
    }
}
