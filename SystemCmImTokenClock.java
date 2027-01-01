package com.crazymaple.im.core;

import android.os.SystemClock;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/core/SystemCmImTokenClock;", "Lcom/crazymaple/im/core/CmImTokenClock;", "", "getNowUnixSeconds", "()J", "nowUnixSeconds", "getMonotonicNanos", "monotonicNanos", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class SystemCmImTokenClock implements CmImTokenClock {

    @NotNull
    public static final SystemCmImTokenClock INSTANCE = new SystemCmImTokenClock();

    @Override // com.crazymaple.im.core.CmImTokenClock
    public long getMonotonicNanos() {
        return SystemClock.elapsedRealtimeNanos();
    }

    @Override // com.crazymaple.im.core.CmImTokenClock
    public long getNowUnixSeconds() {
        return System.currentTimeMillis() / 1000;
    }
}
