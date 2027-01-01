package com.crazymaple.im.model;

import com.crazymaple.im.client.ClientInfo;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/model/PresenceResult;", "", "clients", "", "", "Lcom/crazymaple/im/client/ClientInfo;", "(Ljava/util/Map;)V", "getClients", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PresenceResult {

    @Nullable
    private final Map<String, ClientInfo> clients;

    public PresenceResult(@Nullable Map<String, ClientInfo> map) {
        this.clients = map;
    }

    @Nullable
    public final Map<String, ClientInfo> getClients() {
        return this.clients;
    }
}
