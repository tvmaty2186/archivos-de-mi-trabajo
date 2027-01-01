package defpackage;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.exception.RefreshError;
import com.crazymaple.im.exception.ReplyError;
import com.crazymaple.im.internal.protocol.Protocol;
import defpackage.i91;
import defpackage.wb0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q91 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ WebSocketTransport c;
    public final /* synthetic */ String d;

    public /* synthetic */ q91(Client client, WebSocketTransport webSocketTransport, String str, int i2) {
        this.a = i2;
        this.b = client;
        this.c = webSocketTransport;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.d;
        final WebSocketTransport webSocketTransport = this.c;
        switch (i2) {
            case 0:
                str.getClass();
                Client client = this.b;
                if (client.c == webSocketTransport && client.getJ() == ClientState.CONNECTING) {
                    if (str.length() != 0) {
                        client.d = str;
                        client.y = false;
                        client.o();
                    } else {
                        Client.processDisconnect$default(client, 2, "bad protocol (token)", false, null, 8, null);
                    }
                    break;
                }
                break;
            default:
                str.getClass();
                final Client client2 = this.b;
                if (client2.c == webSocketTransport && client2.getJ() == ClientState.CONNECTED) {
                    if (str.length() != 0) {
                        client2.d = str;
                        client2.i(str, new ResultCallback<Protocol.RefreshResult>() { // from class: com.crazymaple.im.client.Client$sendRefresh$1$1$onSuccess$1$1
                            @Override // com.crazymaple.im.callback.ResultCallback
                            public void onFail(@NotNull Throwable error) {
                                error.getClass();
                                Client client3 = client2;
                                if (client3.c == webSocketTransport && client3.getJ() == ClientState.CONNECTED) {
                                    client3.k.onError(client3, new ErrorEvent(new RefreshError(error), null, 2, null));
                                    boolean z = error instanceof ReplyError;
                                    int i3 = 8;
                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                    if (!z) {
                                        ScheduledExecutorService scheduledExecutorService = client3.q;
                                        i91 i91Var = new i91(client3, i3);
                                        client3.o.getClass();
                                        client3.u = scheduledExecutorService.schedule(i91Var, wb0.a(0, 10000, 20000), timeUnit);
                                        return;
                                    }
                                    ReplyError replyError = (ReplyError) error;
                                    if (!replyError.getTemporary()) {
                                        Client.processDisconnect$default(client3, replyError.getCode(), error.getMessage(), false, null, 8, null);
                                        return;
                                    }
                                    ScheduledExecutorService scheduledExecutorService2 = client3.q;
                                    i91 i91Var2 = new i91(client3, i3);
                                    client3.o.getClass();
                                    client3.u = scheduledExecutorService2.schedule(i91Var2, wb0.a(0, 10000, 20000), timeUnit);
                                }
                            }

                            @Override // com.crazymaple.im.callback.ResultCallback
                            public void onSuccess(@NotNull Protocol.RefreshResult result) {
                                result.getClass();
                                Client client3 = client2;
                                if (client3.c == webSocketTransport && client3.getJ() == ClientState.CONNECTED && result.getExpires()) {
                                    client3.u = client3.q.schedule(new i91(client3, 8), result.getTtl(), TimeUnit.SECONDS);
                                }
                            }
                        });
                    } else {
                        Client.access$failUnauthorized(client2);
                    }
                    break;
                }
                break;
        }
    }
}
