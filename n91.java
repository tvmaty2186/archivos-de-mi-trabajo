package defpackage;

import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.internal.protocol.Protocol;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n91 implements v44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ Protocol.Command c;

    public /* synthetic */ n91(Client client, Protocol.Command command, int i2) {
        this.a = i2;
        this.b = client;
        this.c = command;
    }

    @Override // defpackage.v44
    public final void b(Throwable th) {
        int i2 = this.a;
        Client client = this.b;
        Protocol.Command command = this.c;
        switch (i2) {
            case 0:
                Client.Companion companion = Client.INSTANCE;
                client.p.submit(new im0(8, client, command));
                break;
            case 1:
                Client.Companion companion2 = Client.INSTANCE;
                Client client2 = this.b;
                client2.f.remove(Integer.valueOf(command.getId()));
                Client.processDisconnect$default(client2, 4, "unsubscribe error", true, null, 8, null);
                break;
            default:
                Client.Companion companion3 = Client.INSTANCE;
                th.getClass();
                client.k.onError(client, new ErrorEvent(th, null, 2, null));
                client.f.remove(Integer.valueOf(command.getId()));
                WebSocketTransport webSocketTransport = client.c;
                if (webSocketTransport != null) {
                    webSocketTransport.close(1000, "");
                }
                break;
        }
    }
}
