package defpackage;

import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.exception.TokenError;
import com.crazymaple.im.exception.UnauthorizedException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r91 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ WebSocketTransport c;
    public final /* synthetic */ Throwable d;

    public /* synthetic */ r91(Client client, WebSocketTransport webSocketTransport, Throwable th, int i2) {
        this.a = i2;
        this.b = client;
        this.c = webSocketTransport;
        this.d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Throwable th = this.d;
        WebSocketTransport webSocketTransport = this.c;
        Client client = this.b;
        switch (i2) {
            case 0:
                th.getClass();
                if (client.c == webSocketTransport && client.getJ() == ClientState.CONNECTING) {
                    if (!(th instanceof UnauthorizedException)) {
                        client.k.onError(client, new ErrorEvent(new TokenError(th), null, 2, null));
                        WebSocketTransport webSocketTransport2 = client.c;
                        if (webSocketTransport2 != null) {
                            webSocketTransport2.close(1000, "");
                        }
                    } else {
                        Client.access$failUnauthorized(client);
                    }
                    break;
                }
                break;
            default:
                th.getClass();
                if (client.c == webSocketTransport && client.getJ() == ClientState.CONNECTED) {
                    if (!(th instanceof UnauthorizedException)) {
                        client.k.onError(client, new ErrorEvent(new TokenError(th), null, 2, null));
                        ScheduledExecutorService scheduledExecutorService = client.q;
                        i91 i91Var = new i91(client, 8);
                        client.o.getClass();
                        client.u = scheduledExecutorService.schedule(i91Var, wb0.a(0, 10000, 20000), TimeUnit.MILLISECONDS);
                    } else {
                        Client.access$failUnauthorized(client);
                    }
                    break;
                }
                break;
        }
    }
}
