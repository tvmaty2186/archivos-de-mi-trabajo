package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "op", "", "percent", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getOp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPercent", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/newleaf/app/android/victor/bean/LotteryChapterProgress;", "equals", "", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryChapterProgress extends BaseBean {

    @Nullable
    private final Integer op;

    @Nullable
    private final Integer percent;

    public /* synthetic */ LotteryChapterProgress(Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2);
    }

    public static /* synthetic */ LotteryChapterProgress copy$default(LotteryChapterProgress lotteryChapterProgress, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = lotteryChapterProgress.op;
        }
        if ((i2 & 2) != 0) {
            num2 = lotteryChapterProgress.percent;
        }
        return lotteryChapterProgress.copy(num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getOp() {
        return this.op;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPercent() {
        return this.percent;
    }

    @NotNull
    public final LotteryChapterProgress copy(@Nullable Integer op, @Nullable Integer percent) {
        return new LotteryChapterProgress(op, percent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryChapterProgress)) {
            return false;
        }
        LotteryChapterProgress lotteryChapterProgress = (LotteryChapterProgress) other;
        return Intrinsics.b(this.op, lotteryChapterProgress.op) && Intrinsics.b(this.percent, lotteryChapterProgress.percent);
    }

    @Nullable
    public final Integer getOp() {
        return this.op;
    }

    @Nullable
    public final Integer getPercent() {
        return this.percent;
    }

    public int hashCode() {
        Integer num = this.op;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.percent;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LotteryChapterProgress(op=" + this.op + ", percent=" + this.percent + ")";
    }

    public LotteryChapterProgress(@Nullable Integer num, @Nullable Integer num2) {
        this.op = num;
        this.percent = num2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LotteryChapterProgress() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
