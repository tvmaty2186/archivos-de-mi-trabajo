package com.alibaba.sdk.android.oss;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class TaskCancelException extends Exception {
    public TaskCancelException(String str) {
        super(jl5.h("[ErrorMessage]: ", str));
    }

    public TaskCancelException() {
    }

    public TaskCancelException(Throwable th) {
        super(th);
    }
}
