package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.Transactor$SQLiteTransactionType;
import defpackage.abc;
import defpackage.g29;
import defpackage.gia;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mg8;
import defpackage.n29;
import defpackage.nd3;
import defpackage.ol7;
import defpackage.pl7;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements gia, mg8 {
    public final Function2 a;
    public final g29 b;
    public final AtomicInteger c;
    public Transactor$SQLiteTransactionType d;

    public c(Function2 function2, g29 g29Var) {
        g29Var.getClass();
        this.a = function2;
        this.b = g29Var;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.mg8
    public final g29 a() {
        return this.b;
    }

    @Override // defpackage.gia
    public final Object b(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        Object objInvoke = this.a.invoke(new PassthroughConnection$withTransaction$2(this, transactor$SQLiteTransactionType, function2, null), suspendLambda);
        m55.getCOROUTINE_SUSPENDED();
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.d38
    public final Object c(String str, Function1 function1, ContinuationImpl continuationImpl) {
        PassthroughConnection$usePrepared$1 passthroughConnection$usePrepared$1;
        if (continuationImpl instanceof PassthroughConnection$usePrepared$1) {
            passthroughConnection$usePrepared$1 = (PassthroughConnection$usePrepared$1) continuationImpl;
            int i2 = passthroughConnection$usePrepared$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                passthroughConnection$usePrepared$1.label = i2 - Integer.MIN_VALUE;
            } else {
                passthroughConnection$usePrepared$1 = new PassthroughConnection$usePrepared$1(this, continuationImpl);
            }
        } else {
            passthroughConnection$usePrepared$1 = new PassthroughConnection$usePrepared$1(this, continuationImpl);
        }
        Object objD = passthroughConnection$usePrepared$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = passthroughConnection$usePrepared$1.label;
        if (i3 == 0) {
            kotlin.b.b(objD);
            passthroughConnection$usePrepared$1.L$0 = str;
            passthroughConnection$usePrepared$1.L$1 = function1;
            passthroughConnection$usePrepared$1.label = 1;
            objD = d(passthroughConnection$usePrepared$1);
            if (objD != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.b.b(objD);
                return objD;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = (Function1) passthroughConnection$usePrepared$1.L$1;
        str = (String) passthroughConnection$usePrepared$1.L$0;
        kotlin.b.b(objD);
        if (((Boolean) objD).booleanValue()) {
            PassthroughConnection$usePrepared$2 passthroughConnection$usePrepared$2 = new PassthroughConnection$usePrepared$2(this, str, function1, null);
            passthroughConnection$usePrepared$1.L$0 = null;
            passthroughConnection$usePrepared$1.L$1 = null;
            passthroughConnection$usePrepared$1.label = 2;
            Object objInvoke = this.a.invoke(passthroughConnection$usePrepared$2, passthroughConnection$usePrepared$1);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
        n29 n29VarO = this.b.O(str);
        try {
            Object objInvoke2 = function1.invoke(n29VarO);
            abc.t(n29VarO, null);
            return objInvoke2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.gia
    public final Boolean d(Continuation continuation) {
        return Boxing.boxBoolean(this.d != null || this.b.u());
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b2 A[Catch: SQLException -> 0x00b5, TryCatch #0 {SQLException -> 0x00b5, blocks: (B:56:0x00ac, B:58:0x00b2, B:61:0x00b7), top: B:67:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) {
        PassthroughConnection$transaction$1 passthroughConnection$transaction$1;
        ConnectionPool$RollbackException connectionPool$RollbackException;
        if (continuationImpl instanceof PassthroughConnection$transaction$1) {
            passthroughConnection$transaction$1 = (PassthroughConnection$transaction$1) continuationImpl;
            int i2 = passthroughConnection$transaction$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                passthroughConnection$transaction$1.label = i2 - Integer.MIN_VALUE;
            } else {
                passthroughConnection$transaction$1 = new PassthroughConnection$transaction$1(this, continuationImpl);
            }
        } else {
            passthroughConnection$transaction$1 = new PassthroughConnection$transaction$1(this, continuationImpl);
        }
        Object objInvoke = passthroughConnection$transaction$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = passthroughConnection$transaction$1.label;
        AtomicInteger atomicInteger = this.c;
        int i4 = 1;
        g29 g29Var = this.b;
        try {
            if (i3 == 0) {
                kotlin.b.b(objInvoke);
                int i5 = pl7.$EnumSwitchMapping$0[transactor$SQLiteTransactionType.ordinal()];
                if (i5 == 1) {
                    l8c.h("BEGIN DEFERRED TRANSACTION", g29Var);
                } else if (i5 == 2) {
                    l8c.h("BEGIN IMMEDIATE TRANSACTION", g29Var);
                } else {
                    if (i5 != 3) {
                        l2c.g();
                        return null;
                    }
                    l8c.h("BEGIN EXCLUSIVE TRANSACTION", g29Var);
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.d = transactor$SQLiteTransactionType;
                }
                Object ol7Var = new ol7(this);
                passthroughConnection$transaction$1.I$0 = 1;
                passthroughConnection$transaction$1.label = 1;
                objInvoke = function2.invoke(ol7Var, passthroughConnection$transaction$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = passthroughConnection$transaction$1.I$0;
                kotlin.b.b(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.d = null;
            }
            if (i4 != 0) {
                l8c.h("END TRANSACTION", g29Var);
                return objInvoke;
            }
            l8c.h("ROLLBACK TRANSACTION", g29Var);
            return objInvoke;
        } catch (Throwable th) {
            try {
                if (th instanceof ConnectionPool$RollbackException) {
                    Object result = th.getResult();
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    l8c.h("ROLLBACK TRANSACTION", g29Var);
                    return result;
                }
                try {
                    throw th;
                } catch (Throwable th2) {
                    connectionPool$RollbackException = th;
                    th = th2;
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.d = null;
                    }
                    l8c.h("ROLLBACK TRANSACTION", g29Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                connectionPool$RollbackException = null;
            }
            try {
                if (atomicInteger.decrementAndGet() == 0) {
                    this.d = null;
                }
                l8c.h("ROLLBACK TRANSACTION", g29Var);
                throw th;
            } catch (SQLException e) {
                if (connectionPool$RollbackException == null) {
                    throw e;
                }
                nd3.a(connectionPool$RollbackException, e);
                throw th;
            }
        }
    }
}
