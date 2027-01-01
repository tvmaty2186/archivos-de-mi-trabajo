package com.newleaf.app.android.victor.util;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class l {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;
    public static final /* synthetic */ int[] $EnumSwitchMapping$2;

    static {
        int[] iArr = new int[ValueAnimatorSet$PlayMode.values().length];
        try {
            iArr[ValueAnimatorSet$PlayMode.TOGETHER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ValueAnimatorSet$PlayMode.SEQUENTIALLY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ValueAnimatorSet$PlayMode.BATCH_SEQUENTIALLY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ValueAnimatorSet$PlayMode.BATCH_TOGETHER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.values().length];
        try {
            iArr2[ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.TOGETHER.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ValueAnimatorSet$AnimatorsBatch$BatchPlayMode.SEQUENTIALLY.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$1 = iArr2;
        int[] iArr3 = new int[ValueAnimatorSet$State.values().length];
        try {
            iArr3[ValueAnimatorSet$State.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ValueAnimatorSet$State.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ValueAnimatorSet$State.CANCELLED.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$2 = iArr3;
    }
}
