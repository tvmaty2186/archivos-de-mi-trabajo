package com.facebook.react.animated;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static NativeAnimatedModule.BatchExecutionOpCodes a(int i2) {
        NativeAnimatedModule.BatchExecutionOpCodes[] batchExecutionOpCodesArrValues = NativeAnimatedModule.BatchExecutionOpCodes.a;
        if (batchExecutionOpCodesArrValues == null) {
            batchExecutionOpCodesArrValues = NativeAnimatedModule.BatchExecutionOpCodes.values();
        }
        if (NativeAnimatedModule.BatchExecutionOpCodes.a == null) {
            NativeAnimatedModule.BatchExecutionOpCodes.a = batchExecutionOpCodesArrValues;
        }
        return batchExecutionOpCodesArrValues[i2 - 1];
    }
}
