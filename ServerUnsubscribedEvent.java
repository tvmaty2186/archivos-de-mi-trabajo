package com.crazymaple.im.event;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/im/event/ServerUnsubscribedEvent;", "", AppsFlyerProperties.CHANNEL, "", "(Ljava/lang/String;)V", "getChannel", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServerUnsubscribedEvent {

    @Nullable
    private final String channel;

    public ServerUnsubscribedEvent(@Nullable String str) {
        this.channel = str;
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }
}
