package com.liulishuo.okdownload.core.exception;

import defpackage.ij6;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class PreAllocateException extends IOException {
    private final long freeSpace;
    private final long requireSpace;

    /* JADX WARN: Illegal instructions before constructor call */
    public PreAllocateException(long j, long j2) {
        StringBuilder sbR = ij6.r(j2, "There is Free space less than Require space: ", " < ");
        sbR.append(j);
        super(sbR.toString());
        this.requireSpace = j;
        this.freeSpace = j2;
    }

    public long getFreeSpace() {
        return this.freeSpace;
    }

    public long getRequireSpace() {
        return this.requireSpace;
    }
}
