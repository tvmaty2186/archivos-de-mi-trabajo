package defpackage;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.internal.protocol.Protocol;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k91 implements v44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Client b;
    public final /* synthetic */ Protocol.Command c;
    public final /* synthetic */ ResultCallback d;

    public /* synthetic */ k91(Client client, Protocol.Command command, ResultCallback resultCallback, int i2) {
        this.a = i2;
        this.b = client;
        this.c = command;
        this.d = resultCallback;
    }

    @Override // defpackage.v44
    public final void b(final Throwable th) {
        switch (this.a) {
            case 0:
                Client.Companion companion = Client.INSTANCE;
                final ResultCallback resultCallback = this.d;
                resultCallback.getClass();
                final Client client = this.b;
                ExecutorService executorService = client.p;
                final int i2 = 1;
                final Protocol.Command command = this.c;
                executorService.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        Throwable th2 = th;
                        ResultCallback resultCallback2 = resultCallback;
                        Protocol.Command command2 = command;
                        Client client2 = client;
                        switch (i3) {
                            case 0:
                                Client.Companion companion2 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion3 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion4 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion5 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion6 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                            default:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback2.getClass();
                                command2.getClass();
                                client2.a(command2);
                                th2.getClass();
                                resultCallback2.onFail(th2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                Client.Companion companion2 = Client.INSTANCE;
                final ResultCallback resultCallback2 = this.d;
                resultCallback2.getClass();
                final Client client2 = this.b;
                ExecutorService executorService2 = client2.p;
                final int i3 = 0;
                final Protocol.Command command2 = this.c;
                executorService2.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i3;
                        Throwable th2 = th;
                        ResultCallback resultCallback3 = resultCallback2;
                        Protocol.Command command3 = command2;
                        Client client3 = client2;
                        switch (i4) {
                            case 0:
                                Client.Companion companion3 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion4 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion5 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion6 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                            default:
                                Client.Companion companion8 = Client.INSTANCE;
                                resultCallback3.getClass();
                                command3.getClass();
                                client3.a(command3);
                                th2.getClass();
                                resultCallback3.onFail(th2);
                                break;
                        }
                    }
                });
                break;
            case 2:
                Client.Companion companion3 = Client.INSTANCE;
                final ResultCallback resultCallback3 = this.d;
                resultCallback3.getClass();
                final Client client3 = this.b;
                ExecutorService executorService3 = client3.p;
                final int i4 = 3;
                final Protocol.Command command3 = this.c;
                executorService3.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5 = i4;
                        Throwable th2 = th;
                        ResultCallback resultCallback4 = resultCallback3;
                        Protocol.Command command4 = command3;
                        Client client4 = client3;
                        switch (i5) {
                            case 0:
                                Client.Companion companion4 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion5 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion6 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion8 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                            default:
                                Client.Companion companion9 = Client.INSTANCE;
                                resultCallback4.getClass();
                                command4.getClass();
                                client4.a(command4);
                                th2.getClass();
                                resultCallback4.onFail(th2);
                                break;
                        }
                    }
                });
                break;
            case 3:
                Client.Companion companion4 = Client.INSTANCE;
                final ResultCallback resultCallback4 = this.d;
                resultCallback4.getClass();
                final Client client4 = this.b;
                ExecutorService executorService4 = client4.p;
                final int i5 = 4;
                final Protocol.Command command4 = this.c;
                executorService4.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i6 = i5;
                        Throwable th2 = th;
                        ResultCallback resultCallback5 = resultCallback4;
                        Protocol.Command command5 = command4;
                        Client client5 = client4;
                        switch (i6) {
                            case 0:
                                Client.Companion companion5 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion6 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion8 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion9 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                            default:
                                Client.Companion companion10 = Client.INSTANCE;
                                resultCallback5.getClass();
                                command5.getClass();
                                client5.a(command5);
                                th2.getClass();
                                resultCallback5.onFail(th2);
                                break;
                        }
                    }
                });
                break;
            case 4:
                Client.Companion companion5 = Client.INSTANCE;
                final ResultCallback resultCallback5 = this.d;
                resultCallback5.getClass();
                final Client client5 = this.b;
                ExecutorService executorService5 = client5.p;
                final int i6 = 2;
                final Protocol.Command command5 = this.c;
                executorService5.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i6;
                        Throwable th2 = th;
                        ResultCallback resultCallback6 = resultCallback5;
                        Protocol.Command command6 = command5;
                        Client client6 = client5;
                        switch (i7) {
                            case 0:
                                Client.Companion companion6 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion8 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion9 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion10 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                            default:
                                Client.Companion companion11 = Client.INSTANCE;
                                resultCallback6.getClass();
                                command6.getClass();
                                client6.a(command6);
                                th2.getClass();
                                resultCallback6.onFail(th2);
                                break;
                        }
                    }
                });
                break;
            default:
                Client.Companion companion6 = Client.INSTANCE;
                final ResultCallback resultCallback6 = this.d;
                resultCallback6.getClass();
                final Client client6 = this.b;
                ExecutorService executorService6 = client6.p;
                final int i7 = 5;
                final Protocol.Command command6 = this.c;
                executorService6.submit(new Runnable() { // from class: o91
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i8 = i7;
                        Throwable th2 = th;
                        ResultCallback resultCallback7 = resultCallback6;
                        Protocol.Command command7 = command6;
                        Client client7 = client6;
                        switch (i8) {
                            case 0:
                                Client.Companion companion7 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                            case 1:
                                Client.Companion companion8 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                            case 2:
                                Client.Companion companion9 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                            case 3:
                                Client.Companion companion10 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                            case 4:
                                Client.Companion companion11 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                            default:
                                Client.Companion companion12 = Client.INSTANCE;
                                resultCallback7.getClass();
                                command7.getClass();
                                client7.a(command7);
                                th2.getClass();
                                resultCallback7.onFail(th2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
