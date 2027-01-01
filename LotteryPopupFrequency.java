package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/LotteryPopupFrequency;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "daily_limit", "", "interval_minutes", "chapter_progress", "Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;)V", "getDaily_limit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInterval_minutes", "getChapter_progress", "()Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;)Lcom/newleaf/app/android/victor/bean/LotteryPopupFrequency;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryPopupFrequency extends BaseBean {

    @Nullable
    private final LotteryChapterProgress chapter_progress;

    @Nullable
    private final Integer daily_limit;

    @Nullable
    private final Integer interval_minutes;

    public /* synthetic */ LotteryPopupFrequency(Integer num, Integer num2, LotteryChapterProgress lotteryChapterProgress, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : lotteryChapterProgress);
    }

    public static /* synthetic */ LotteryPopupFrequency copy$default(LotteryPopupFrequency lotteryPopupFrequency, Integer num, Integer num2, LotteryChapterProgress lotteryChapterProgress, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = lotteryPopupFrequency.daily_limit;
        }
        if ((i2 & 2) != 0) {
            num2 = lotteryPopupFrequency.interval_minutes;
        }
        if ((i2 & 4) != 0) {
            lotteryChapterProgress = lotteryPopupFrequency.chapter_progress;
        }
        return lotteryPopupFrequency.copy(num, num2, lotteryChapterProgress);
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

    @NotNull
    public final LotteryPopupFrequency copy(@Nullable Integer daily_limit, @Nullable Integer interval_minutes, @Nullable LotteryChapterProgress chapter_progress) {
        return new LotteryPopupFrequency(daily_limit, interval_minutes, chapter_progress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryPopupFrequency)) {
            return false;
        }
        LotteryPopupFrequency lotteryPopupFrequency = (LotteryPopupFrequency) other;
        return Intrinsics.b(this.daily_limit, lotteryPopupFrequency.daily_limit) && Intrinsics.b(this.interval_minutes, lotteryPopupFrequency.interval_minutes) && Intrinsics.b(this.chapter_progress, lotteryPopupFrequency.chapter_progress);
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

    public int hashCode() {
        Integer num = this.daily_limit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.interval_minutes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        LotteryChapterProgress lotteryChapterProgress = this.chapter_progress;
        return iHashCode2 + (lotteryChapterProgress != null ? lotteryChapterProgress.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LotteryPopupFrequency(daily_limit=" + this.daily_limit + ", interval_minutes=" + this.interval_minutes + ", chapter_progress=" + this.chapter_progress + ")";
    }

    public LotteryPopupFrequency(@Nullable Integer num, @Nullable Integer num2, @Nullable LotteryChapterProgress lotteryChapterProgress) {
        this.daily_limit = num;
        this.interval_minutes = num2;
        this.chapter_progress = lotteryChapterProgress;
    }

    public LotteryPopupFrequency() {
        this(null, null, null, 7, null);
    }
}
