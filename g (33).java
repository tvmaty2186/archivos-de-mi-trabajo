package androidx.room;

import com.moloco.sdk.acm.db.MetricsDb_Impl;
import com.moloco.sdk.acm.eventprocessing.k$a;
import defpackage.dia;
import defpackage.ki1;
import defpackage.m55;
import defpackage.yz8;
import defpackage.zz0;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final Object a(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        if (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) {
            return function1.invoke(continuation);
        }
        return continuation.getContext().get(yz8.a) == null ? function1.invoke(continuation) : c(roomDatabase, function1, continuation);
    }

    public static final Object b(MetricsDb_Impl metricsDb_Impl, com.moloco.sdk.acm.db.b bVar, k$a k_a) {
        return c(metricsDb_Impl, new RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2(metricsDb_Impl, bVar, null), k_a);
    }

    public static final Object c(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) throws DispatchException {
        RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 = new RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1(function1, null);
        dia diaVar = (dia) continuation.getContext().get(dia.b);
        kotlin.coroutines.d dVar = diaVar != null ? diaVar.a : null;
        if (dVar != null) {
            return ki1.S(dVar, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, continuation);
        }
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        try {
            roomDatabase.getTransactionExecutor().execute(new h(zz0Var, roomDatabase, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1));
        } catch (RejectedExecutionException e) {
            zz0Var.a(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }
}
