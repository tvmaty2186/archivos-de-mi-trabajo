package io.adjoe.foundation;

import io.adjoe.internal.lifecycle.AppState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class V0 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AppState.values().length];
        try {
            iArr[AppState.FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AppState.BACKGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
