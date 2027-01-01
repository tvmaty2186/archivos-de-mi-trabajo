package androidx.room.util;

import androidx.room.RoomDatabase;
import androidx.room.coroutines.g;
import defpackage.dia;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final CoroutineContext a(RoomDatabase roomDatabase, boolean z, ContinuationImpl continuationImpl) {
        dia diaVar = (dia) continuationImpl.getContext().get(dia.b);
        CoroutineContext coroutineContext = diaVar != null ? diaVar.a : null;
        if (roomDatabase.inCompatibilityMode()) {
            if (coroutineContext != null) {
                return roomDatabase.getQueryContext().plus(coroutineContext);
            }
            return z ? roomDatabase.getTransactionContext$room_runtime() : roomDatabase.getQueryContext();
        }
        CoroutineContext queryContext = roomDatabase.getQueryContext();
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return queryContext.plus(coroutineContext);
    }

    public static final Object b(RoomDatabase roomDatabase, boolean z, boolean z2, Function1 function1) {
        roomDatabase.getClass();
        roomDatabase.assertNotMainThread();
        roomDatabase.assertNotSuspendingTransaction();
        CoroutineContext coroutineContext = roomDatabase.getSuspendingTransactionContext().get();
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return g.a(new DBUtil__DBUtil_androidKt$performBlocking$1(coroutineContext, roomDatabase, z2, z, function1, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object c(RoomDatabase roomDatabase, boolean z, boolean z2, Function1 function1, Continuation continuation) {
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$1;
        RoomDatabase roomDatabase2;
        boolean z3;
        Function1 function2;
        if (continuation instanceof DBUtil__DBUtil_androidKt$performSuspending$1) {
            dBUtil__DBUtil_androidKt$performSuspending$1 = (DBUtil__DBUtil_androidKt$performSuspending$1) continuation;
            int i2 = dBUtil__DBUtil_androidKt$performSuspending$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dBUtil__DBUtil_androidKt$performSuspending$1.label = i2 - Integer.MIN_VALUE;
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(continuation);
            }
        } else {
            dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(continuation);
        }
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$2 = dBUtil__DBUtil_androidKt$performSuspending$1;
        Object obj = dBUtil__DBUtil_androidKt$performSuspending$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = dBUtil__DBUtil_androidKt$performSuspending$2.label;
        if (i3 == 0) {
            b.b(obj);
            if (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) {
                DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(z2, z, roomDatabase, null, function1);
                dBUtil__DBUtil_androidKt$performSuspending$2.label = 1;
                Object objUseConnection = roomDatabase.useConnection(z, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (objUseConnection != coroutine_suspended) {
                    return objUseConnection;
                }
            } else {
                dBUtil__DBUtil_androidKt$performSuspending$2.L$0 = roomDatabase;
                dBUtil__DBUtil_androidKt$performSuspending$2.L$1 = function1;
                dBUtil__DBUtil_androidKt$performSuspending$2.Z$0 = z;
                dBUtil__DBUtil_androidKt$performSuspending$2.Z$1 = z2;
                dBUtil__DBUtil_androidKt$performSuspending$2.label = 2;
                CoroutineContext coroutineContextA = a(roomDatabase, z2, dBUtil__DBUtil_androidKt$performSuspending$2);
                if (coroutineContextA != coroutine_suspended) {
                    roomDatabase2 = roomDatabase;
                    obj = coroutineContextA;
                    z3 = z2;
                    function2 = function1;
                }
            }
        }
        if (i3 == 1) {
            b.b(obj);
            return obj;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z4 = dBUtil__DBUtil_androidKt$performSuspending$2.Z$1;
        z = dBUtil__DBUtil_androidKt$performSuspending$2.Z$0;
        Function1 function3 = (Function1) dBUtil__DBUtil_androidKt$performSuspending$2.L$1;
        RoomDatabase roomDatabase3 = (RoomDatabase) dBUtil__DBUtil_androidKt$performSuspending$2.L$0;
        b.b(obj);
        z3 = z4;
        function2 = function3;
        roomDatabase2 = roomDatabase3;
        DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 = new DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1(null, roomDatabase2, z, z3, function2);
        dBUtil__DBUtil_androidKt$performSuspending$2.L$0 = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.L$1 = null;
        dBUtil__DBUtil_androidKt$performSuspending$2.label = 3;
        Object objS = ki1.S((CoroutineContext) obj, dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1, dBUtil__DBUtil_androidKt$performSuspending$2);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
