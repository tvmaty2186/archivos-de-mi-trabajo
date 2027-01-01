package com.unity3d.coherence;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class CoherenceException extends Exception {
    public static final int ERR_INTERNAL = 6;
    public static final int ERR_INVALID_ARG = 5;
    public static final int ERR_INVALID_BUNDLE = 1;
    public static final int ERR_INVALID_HANDLE = 3;
    public static final int ERR_LOAD = 2;
    public static final int ERR_TRAP = 4;
    public static final int OK = 0;
    private final int status;

    public CoherenceException(int i2, @Nullable String str) {
        super(str);
        this.status = i2;
    }

    public int getStatus() {
        return this.status;
    }
}
