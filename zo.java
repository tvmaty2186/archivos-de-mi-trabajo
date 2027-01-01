package defpackage;

import com.applovin.impl.communicator.MessagingServiceImpl;
import com.crazymaple.im.service.WebSocketService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zo implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ zo(int i2) {
        this.a = i2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "apm-anr-confirm");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "apm-transport");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, "apm-control");
                thread3.setDaemon(true);
                return thread3;
            case 3:
                Thread thread4 = new Thread(runnable, "apm-store");
                thread4.setDaemon(true);
                return thread4;
            case 4:
                Thread thread5 = new Thread(runnable, "apm-http-watchdog");
                thread5.setDaemon(true);
                return thread5;
            case 5:
                Thread thread6 = new Thread(runnable, "cm-im-token-auto-refresh");
                thread6.setDaemon(true);
                return thread6;
            case 6:
                Thread thread7 = new Thread(runnable, "cm-im-get-token-retry");
                thread7.setDaemon(true);
                return thread7;
            case 7:
                return MessagingServiceImpl.a(runnable);
            case 8:
                return new Thread(runnable, "push-process-config-store");
            case 9:
                Thread thread8 = new Thread(new y68(runnable), "startup-performance-release");
                thread8.setDaemon(true);
                return thread8;
            case 10:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            default:
                WebSocketService.Companion companion = WebSocketService.Companion;
                Thread thread9 = new Thread(runnable, "centrifuge-websocket-service");
                thread9.setDaemon(true);
                return thread9;
        }
    }
}
