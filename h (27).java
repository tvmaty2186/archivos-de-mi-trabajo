package androidx.room;

import defpackage.ki1;
import defpackage.zz0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Runnable {
    public final /* synthetic */ zz0 a;
    public final /* synthetic */ RoomDatabase b;
    public final /* synthetic */ Function2 c;

    public h(zz0 zz0Var, RoomDatabase roomDatabase, Function2 function2) {
        this.a = zz0Var;
        this.b = roomDatabase;
        this.c = function2;
    }

    @Override // java.lang.Runnable
    public final void run() throws DispatchException {
        zz0 zz0Var = this.a;
        try {
            ki1.K(zz0Var.e.minusKey(kotlin.coroutines.d.o9), new RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(this.b, zz0Var, this.c, null));
        } catch (Throwable th) {
            zz0Var.a(th);
        }
    }
}
