package com.newleaf.app.android.victor.marketing.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.LotteryChapterProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneFrequency;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "daily_limit", "", "interval_minutes", "chapter_progress", "Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "unpaid_pay_panel_open_count", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;Ljava/lang/Integer;)V", "getDaily_limit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInterval_minutes", "getChapter_progress", "()Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "getUnpaid_pay_panel_open_count", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/marketing/bean/LotterySceneFrequency;", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotterySceneFrequency extends BaseBean {

    @Nullable
    private final LotteryChapterProgress chapter_progress;

    @Nullable
    private final Integer daily_limit;

    @Nullable
    private final Integer interval_minutes;

    @Nullable
    private final Integer unpaid_pay_panel_open_count;

    public /* synthetic */ LotterySceneFrequency(Integer num, Integer num2, LotteryChapterProgress lotteryChapterProgress, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : lotteryChapterProgress, (i2 & 8) != 0 ? null : num3);
    }

    public static /* synthetic */ LotterySceneFrequency copy$default(LotterySceneFrequency lotterySceneFrequency, Integer num, Integer num2, LotteryChapterProgress lotteryChapterProgress, Integer num3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = lotterySceneFrequency.daily_limit;
        }
        if ((i2 & 2) != 0) {
            num2 = lotterySceneFrequency.interval_minutes;
        }
        if ((i2 & 4) != 0) {
            lotteryChapterProgress = lotterySceneFrequency.chapter_progress;
        }
        if ((i2 & 8) != 0) {
            num3 = lotterySceneFrequency.unpaid_pay_panel_open_count;
        }
        return lotterySceneFrequency.copy(num, num2, lotteryChapterProgress, num3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDaily_limit() {
        return this.daily_limit;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getInterval_minutes() {
        return this.interval_minutes;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LotteryChapterProgress getChapter_progress() {
        return this.chapter_progress;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getUnpaid_pay_panel_open_count() {
        return this.unpaid_pay_panel_open_count;
    }

    @NotNull
    public final LotterySceneFrequency copy(@Nullable Integer daily_limit, @Nullable Integer interval_minutes, @Nullable LotteryChapterProgress chapter_progress, @Nullable Integer unpaid_pay_panel_open_count) {
        return new LotterySceneFrequency(daily_limit, interval_minutes, chapter_progress, unpaid_pay_panel_open_count);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotterySceneFrequency)) {
            return false;
        }
        LotterySceneFrequency lotterySceneFrequency = (LotterySceneFrequency) other;
        return Intrinsics.b(this.daily_limit, lotterySceneFrequency.daily_limit) && Intrinsics.b(this.interval_minutes, lotterySceneFrequency.interval_minutes) && Intrinsics.b(this.chapter_progress, lotterySceneFrequency.chapter_progress) && Intrinsics.b(this.unpaid_pay_panel_open_count, lotterySceneFrequency.unpaid_pay_panel_open_count);
    }

    @Nullable
    public final LotteryChapterProgress getChapter_progress() {
        return this.chapter_progress;
    }

    @Nullable
    public final Integer getDaily_limit() {
        return this.daily_limit;
    }

    @Nullable
    public final Integer getInterval_minutes() {
        return this.interval_minutes;
    }

    @Nullable
    public final Integer getUnpaid_pay_panel_open_count() {
        return this.unpaid_pay_panel_open_count;
    }

    public int hashCode() {
        Integer num = this.daily_limit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.interval_minutes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        LotteryChapterProgress lotteryChapterProgress = this.chapter_progress;
        int iHashCode3 = (iHashCode2 + (lotteryChapterProgress == null ? 0 : lotteryChapterProgress.hashCode())) * 31;
        Integer num3 = this.unpaid_pay_panel_open_count;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LotterySceneFrequency(daily_limit=" + this.daily_limit + ", interval_minutes=" + this.interval_minutes + ", chapter_progress=" + this.chapter_progress + ", unpaid_pay_panel_open_count=" + this.unpaid_pay_panel_open_count + ")";
    }

    public LotterySceneFrequency(@Nullable Integer num, @Nullable Integer num2, @Nullable LotteryChapterProgress lotteryChapterProgress, @Nullable Integer num3) {
        this.daily_limit = num;
        this.interval_minutes = num2;
        this.chapter_progress = lotteryChapterProgress;
        this.unpaid_pay_panel_open_count = num3;
    }

    public LotterySceneFrequency() {
        this(null, null, null, null, 15, null);
    }
}
