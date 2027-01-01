package com.newleaf.app.android.victor.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/newleaf/app/android/victor/util/ValueAnimatorSet$State", "", "Lcom/newleaf/app/android/victor/util/ValueAnimatorSet$State;", "IDLE", "RUNNING", "CANCELLED", "COMPLETED", "ERROR", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ValueAnimatorSet$State {
    public static final ValueAnimatorSet$State CANCELLED;
    public static final ValueAnimatorSet$State COMPLETED;
    public static final ValueAnimatorSet$State ERROR;
    public static final ValueAnimatorSet$State IDLE;
    public static final ValueAnimatorSet$State RUNNING;
    public static final /* synthetic */ ValueAnimatorSet$State[] a;
    public static final /* synthetic */ EnumEntries b;

    static {
        ValueAnimatorSet$State valueAnimatorSet$State = new ValueAnimatorSet$State("IDLE", 0);
        IDLE = valueAnimatorSet$State;
        ValueAnimatorSet$State valueAnimatorSet$State2 = new ValueAnimatorSet$State("RUNNING", 1);
        RUNNING = valueAnimatorSet$State2;
        ValueAnimatorSet$State valueAnimatorSet$State3 = new ValueAnimatorSet$State("CANCELLED", 2);
        CANCELLED = valueAnimatorSet$State3;
        ValueAnimatorSet$State valueAnimatorSet$State4 = new ValueAnimatorSet$State("COMPLETED", 3);
        COMPLETED = valueAnimatorSet$State4;
        ValueAnimatorSet$State valueAnimatorSet$State5 = new ValueAnimatorSet$State("ERROR", 4);
        ERROR = valueAnimatorSet$State5;
        ValueAnimatorSet$State[] valueAnimatorSet$StateArr = {valueAnimatorSet$State, valueAnimatorSet$State2, valueAnimatorSet$State3, valueAnimatorSet$State4, valueAnimatorSet$State5};
        a = valueAnimatorSet$StateArr;
        b = kotlin.enums.a.a(valueAnimatorSet$StateArr);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return b;
    }

    public static ValueAnimatorSet$State valueOf(String str) {
        return (ValueAnimatorSet$State) Enum.valueOf(ValueAnimatorSet$State.class, str);
    }

    public static ValueAnimatorSet$State[] values() {
        return (ValueAnimatorSet$State[]) a.clone();
    }
}
