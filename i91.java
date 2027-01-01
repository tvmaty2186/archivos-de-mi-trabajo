package defpackage;

import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.core.AndroidNetworkAvailability;
import com.crazymaple.im.token.ConnectionTokenGetter;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i91 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;

    public /* synthetic */ i91(Client client, int i2) {
        this.a = i2;
        this.b = client;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScheduledFuture scheduledFuture;
        int i2 = this.a;
        Client client = this.b;
        switch (i2) {
            case 0:
                Client client2 = this.b;
                Client.processDisconnect$default(client2, 0, "client closed", false, null, 8, null);
                client2.setState(ClientState.CLOSED);
                WebSocketTransport webSocketTransport = client2.c;
                if (webSocketTransport != null) {
                    webSocketTransport.cancel();
                }
                WebSocketTransport webSocketTransport2 = client2.c;
                if (webSocketTransport2 != null) {
                    webSocketTransport2.shutdown();
                }
                client2.q.shutdownNow();
                client2.p.shutdown();
                break;
            case 1:
                client.p.submit(new i91(client, 6));
                break;
            case 2:
                Client.Companion companion = Client.INSTANCE;
                if (client.getJ() == ClientState.CONNECTING && AndroidNetworkAvailability.INSTANCE.isAvailable() && (scheduledFuture = client.v) != null && scheduledFuture.cancel(false)) {
                    client.v = null;
                    client.x = 0;
                    client.w++;
                    client.b("reconnect");
                    break;
                }
                break;
            case 3:
                client.p.submit(new i91(client, 5));
                break;
            case 4:
                Client.Companion companion2 = Client.INSTANCE;
                ConnectionTokenGetter b = client.b.getB();
                if (b != null) {
                    client.p.submit(new im0(7, client, b));
                    break;
                }
                break;
            case 5:
                Client.Companion companion3 = Client.INSTANCE;
                Client client3 = this.b;
                if (client3.getJ() == ClientState.CONNECTED) {
                    Client.processDisconnect$default(client3, 2, "no ping", true, null, 8, null);
                    break;
                }
                break;
            case 6:
                Client.Companion companion4 = Client.INSTANCE;
                client.v = null;
                if (client.getJ() == ClientState.CONNECTING) {
                    if (!AndroidNetworkAvailability.INSTANCE.isAvailable()) {
                        Client.f("reconnect skipped because active internet network is unavailable");
                        client.m(client.x);
                        client.x++;
                    } else {
                        client.x = 0;
                        client.w++;
                        client.b("reconnect");
                    }
                    break;
                }
                break;
            case 7:
                Client.processDisconnect$default(this.b, 0, "disconnect called", false, null, 8, null);
                break;
            default:
                Client.access$sendRefresh(client);
                break;
        }
    }
}
