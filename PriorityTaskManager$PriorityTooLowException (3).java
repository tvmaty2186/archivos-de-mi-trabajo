package com.google.android.exoplayer2.util;

import defpackage.ij6;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class PriorityTaskManager$PriorityTooLowException extends IOException {
    public PriorityTaskManager$PriorityTooLowException(int i2, int i3) {
        super(ij6.j(i2, i3, "Priority too low [priority=", ", highest=", "]"));
    }
}
