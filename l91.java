package defpackage;

import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.event.ConnectingEvent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l91 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ String c;

    public /* synthetic */ l91(Client client, int i2, String str) {
        this.a = i2;
        this.b = client;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        Client client = this.b;
        switch (i2) {
            case 0:
                Client.Companion companion = Client.INSTANCE;
                if (str == null) {
                    str = "";
                }
                client.d = str;
                break;
            case 1:
                Client.Companion companion2 = Client.INSTANCE;
                client.processDisconnect(0, str == null ? "client closed" : str, false, str);
                client.setState(ClientState.CLOSED);
                client.q.shutdownNow();
                client.p.shutdown();
                break;
            default:
                Client.Companion companion3 = Client.INSTANCE;
                str.getClass();
                if (client.getJ() != ClientState.CONNECTED) {
                    ClientState j = client.getJ();
                    ClientState clientState = ClientState.CONNECTING;
                    if (j != clientState) {
                        client.w = 0;
                        client.x = 0;
                        client.setState(clientState);
                        client.k.onConnecting(client, new ConnectingEvent(0, "connect called"));
                        client.b(str);
                        break;
                    }
                }
                break;
        }
    }
}
