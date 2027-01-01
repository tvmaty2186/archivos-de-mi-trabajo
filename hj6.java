package defpackage;

import com.crazymaple.im.core.MessageProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hj6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MessageProvider b;

    public /* synthetic */ hj6(MessageProvider messageProvider, int i2) {
        this.a = i2;
        this.b = messageProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MessageProvider messageProvider = this.b;
        switch (i2) {
            case 0:
                MessageProvider.Companion companion = MessageProvider.Companion;
                messageProvider.n = null;
                messageProvider.h();
                break;
            default:
                MessageProvider.Companion companion2 = MessageProvider.Companion;
                if (messageProvider.g.get()) {
                    messageProvider.b();
                    break;
                }
                break;
        }
    }
}
