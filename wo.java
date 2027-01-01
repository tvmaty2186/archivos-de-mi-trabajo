package defpackage;

import com.crazymaple.apm.crash.internal.engine.AnrPlugin;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wo implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AnrPlugin b;
    public final /* synthetic */ bp c;

    public /* synthetic */ wo(AnrPlugin anrPlugin, bp bpVar, int i2) {
        this.a = i2;
        this.b = anrPlugin;
        this.c = bpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        bp bpVar = this.c;
        AnrPlugin anrPlugin = this.b;
        switch (i2) {
            case 0:
                AnrPlugin.awaitErrorStateClear$lambda$34(anrPlugin, bpVar);
                break;
            default:
                AnrPlugin.awaitErrorStateClear$lambda$34$lambda$31$lambda$30(anrPlugin, bpVar);
                break;
        }
    }
}
