package defpackage;

import android.os.Process;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y68 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Runnable b;

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Runnable runnable = this.b;
        switch (i2) {
            case 0:
                runnable.getClass();
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused) {
                }
                runnable.run();
                break;
            default:
                try {
                    px8 px8Var = Result.Companion;
                    Process.setThreadPriority(10);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
                runnable.run();
                break;
        }
    }
}
