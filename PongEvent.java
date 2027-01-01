package com.crazymaple.im.event;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\b\u001a\u00020\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/crazymaple/im/event/PongEvent;", "", "sent", "", "error", "", "(ZLjava/lang/Throwable;)V", "getError", "getSent", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PongEvent {

    @Nullable
    private final Throwable error;
    private final boolean sent;

    public PongEvent(boolean z, @Nullable Throwable th) {
        this.sent = z;
        this.error = th;
    }

    @Nullable
    public final Throwable getError() {
        return this.error;
    }

    public final boolean getSent() {
        return this.sent;
    }
}
