package defpackage;

import com.crazymaple.apm.crash.internal.engine.AnrPlugin;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vo implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnrPlugin b;

    public /* synthetic */ vo(AnrPlugin anrPlugin, int i2) {
        this.a = i2;
        this.b = anrPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AnrPlugin anrPlugin = this.b;
        switch (i2) {
            case 0:
                AnrPlugin.start$lambda$7(anrPlugin);
                break;
            case 1:
                AnrPlugin.scheduleConfirmation$lambda$21(anrPlugin);
                break;
            default:
                AnrPlugin.stop$lambda$11(anrPlugin);
                break;
        }
    }
}
