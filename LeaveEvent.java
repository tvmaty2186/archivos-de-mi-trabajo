package com.crazymaple.im.event;

import com.crazymaple.im.client.ClientInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/event/LeaveEvent;", "", "()V", "info", "Lcom/crazymaple/im/client/ClientInfo;", "getInfo", "setInfo", "", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LeaveEvent {

    @Nullable
    private ClientInfo info;

    @Nullable
    public final ClientInfo getInfo() {
        return this.info;
    }

    public final void setInfo(@Nullable ClientInfo info) {
        this.info = info;
    }
}
