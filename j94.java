package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j94 extends Thread {
    public final /* synthetic */ int a = 0;

    public /* synthetic */ j94(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.a) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                super.run();
                break;
        }
    }

    public /* synthetic */ j94(Runnable runnable, String str) {
        super(runnable, str);
    }
}
