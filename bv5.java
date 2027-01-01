package defpackage;

import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bv5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ b c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ bv5(AtomicBoolean atomicBoolean, b bVar, Function0 function0, int i2) {
        this.a = i2;
        this.b = atomicBoolean;
        this.c = bVar;
        this.d = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Function0 function0 = this.d;
        b bVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (i2) {
            case 0:
                if (!atomicBoolean.get()) {
                    try {
                        bVar.a(function0.invoke());
                    } catch (Throwable th) {
                        bVar.b(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get()) {
                    try {
                        bVar.a(function0.invoke());
                    } catch (Throwable th2) {
                        bVar.b(th2);
                    }
                    break;
                }
                break;
        }
    }
}
