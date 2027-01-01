package com.crazymaple.im.event;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.client.ClientInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0005R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/crazymaple/im/event/ServerLeaveEvent;", "", AppsFlyerProperties.CHANNEL, "", "info", "Lcom/crazymaple/im/client/ClientInfo;", "(Ljava/lang/String;Lcom/crazymaple/im/client/ClientInfo;)V", "getChannel", "getInfo", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServerLeaveEvent {

    @Nullable
    private final String channel;

    @Nullable
    private final ClientInfo info;

    public ServerLeaveEvent(@Nullable String str, @Nullable ClientInfo clientInfo) {
        this.channel = str;
        this.info = clientInfo;
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    public final ClientInfo getInfo() {
        return this.info;
    }
}
