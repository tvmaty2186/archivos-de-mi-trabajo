package com.crazymaple.im.client;

import com.crazymaple.im.internal.protocol.Protocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/crazymaple/im/client/ClientInfo;", "", "<init>", "()V", "", "getUser", "()Ljava/lang/String;", "user", "", "setUser", "(Ljava/lang/String;)V", "getClient", "client", "setClient", "", "getConnInfo", "()[B", "connInfo", "setConnInfo", "([B)V", "getChanInfo", "chanInfo", "setChanInfo", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClientInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public String a;
    public String b;
    public byte[] c;
    public byte[] d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/crazymaple/im/client/ClientInfo$Companion;", "", "Lcom/crazymaple/im/internal/protocol/Protocol$ClientInfo;", "protoClientInfo", "Lcom/crazymaple/im/client/ClientInfo;", "fromProtocolClientInfo", "(Lcom/crazymaple/im/internal/protocol/Protocol$ClientInfo;)Lcom/crazymaple/im/client/ClientInfo;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @Nullable
        public final ClientInfo fromProtocolClientInfo(@Nullable Protocol.ClientInfo protoClientInfo) {
            if (protoClientInfo == null) {
                return null;
            }
            ClientInfo clientInfo = new ClientInfo();
            clientInfo.setUser(protoClientInfo.getUser());
            clientInfo.setClient(protoClientInfo.getClient());
            clientInfo.setConnInfo(protoClientInfo.getConnInfo().toByteArray());
            clientInfo.setChanInfo(protoClientInfo.getChanInfo().toByteArray());
            return clientInfo;
        }
    }

    @Nullable
    public static final ClientInfo fromProtocolClientInfo(@Nullable Protocol.ClientInfo clientInfo) {
        return INSTANCE.fromProtocolClientInfo(clientInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: getChanInfo, reason: from getter */
    public final byte[] getD() {
        return this.d;
    }

    @Nullable
    /* JADX INFO: renamed from: getClient, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @Nullable
    /* JADX INFO: renamed from: getConnInfo, reason: from getter */
    public final byte[] getC() {
        return this.c;
    }

    @Nullable
    /* JADX INFO: renamed from: getUser, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void setChanInfo(@Nullable byte[] chanInfo) {
        this.d = chanInfo;
    }

    public final void setClient(@Nullable String client) {
        this.b = client;
    }

    public final void setConnInfo(@Nullable byte[] connInfo) {
        this.c = connInfo;
    }

    public final void setUser(@Nullable String user) {
        this.a = user;
    }
}
