package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\t¨\u0006("}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/WaitFreeEntity;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "wait_hours", "", "getWait_hours", "()I", "setWait_hours", "(I)V", "wait_minutes", "getWait_minutes", "setWait_minutes", "unlock_chapters", "getUnlock_chapters", "setUnlock_chapters", "count_down", "getCount_down", "setCount_down", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "adv_used_times", "getAdv_used_times", "setAdv_used_times", "adv_limit_times", "getAdv_limit_times", "setAdv_limit_times", "adv_count_down", "getAdv_count_down", "setAdv_count_down", "advId", "", "getAdvId", "()Ljava/lang/String;", "setAdvId", "(Ljava/lang/String;)V", "todayFirstVipFreeReduce", "getTodayFirstVipFreeReduce", "setTodayFirstVipFreeReduce", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaitFreeEntity extends BaseBean {

    @NotNull
    private String advId = "";
    private int adv_count_down;
    private int adv_limit_times;
    private int adv_used_times;
    private int count_down;
    private int status;
    private int todayFirstVipFreeReduce;
    private int unlock_chapters;
    private int wait_hours;
    private int wait_minutes;

    @NotNull
    public final String getAdvId() {
        return this.advId;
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

    public final int getStatus() {
        return this.status;
    }

    public final int getTodayFirstVipFreeReduce() {
        return this.todayFirstVipFreeReduce;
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

    public final void setAdvId(@NotNull String str) {
        str.getClass();
        this.advId = str;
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

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setTodayFirstVipFreeReduce(int i2) {
        this.todayFirstVipFreeReduce = i2;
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
}
