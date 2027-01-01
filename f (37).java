package androidx.room.coroutines;

import android.database.SQLException;
import androidx.room.Transactor$SQLiteTransactionType;
import defpackage.abc;
import defpackage.cn1;
import defpackage.dn1;
import defpackage.dv9;
import defpackage.e38;
import defpackage.f38;
import defpackage.g29;
import defpackage.g38;
import defpackage.gia;
import defpackage.h38;
import defpackage.hd1;
import defpackage.iy;
import defpackage.j2b;
import defpackage.kn1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mg8;
import defpackage.nd3;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements gia, mg8 {
    public final dn1 a;
    public final kn1 b;
    public final boolean c;
    public final iy d;
    public final AtomicBoolean e;

    public f(dn1 dn1Var, kn1 kn1Var, boolean z) {
        dn1Var.getClass();
        this.a = dn1Var;
        this.b = kn1Var;
        this.c = z;
        this.d = new iy();
        this.e = new AtomicBoolean(false);
    }

    @Override // defpackage.mg8
    public final g29 a() {
        return this.b;
    }

    @Override // defpackage.gia
    public final Object b(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, SuspendLambda suspendLambda) {
        if (this.e.get()) {
            l8c.x(21, "Connection is recycled");
            throw null;
        }
        cn1 cn1Var = (cn1) suspendLambda.getContext().get(this.a);
        if (cn1Var != null && cn1Var.b == this) {
            return g(transactor$SQLiteTransactionType, function2, suspendLambda);
        }
        l8c.x(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.d38
    public final Object c(String str, Function1 function1, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$usePrepared$1 pooledConnectionImpl$usePrepared$1;
        Function1 function2;
        Mutex mutex;
        if (continuationImpl instanceof PooledConnectionImpl$usePrepared$1) {
            pooledConnectionImpl$usePrepared$1 = (PooledConnectionImpl$usePrepared$1) continuationImpl;
            int i2 = pooledConnectionImpl$usePrepared$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$usePrepared$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$usePrepared$1 = new PooledConnectionImpl$usePrepared$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$usePrepared$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pooledConnectionImpl$usePrepared$1.label;
        kn1 kn1Var = this.b;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (this.e.get()) {
                l8c.x(21, "Connection is recycled");
                throw null;
            }
            cn1 cn1Var = (cn1) pooledConnectionImpl$usePrepared$1.getContext().get(this.a);
            if (cn1Var == null || cn1Var.b != this) {
                l8c.x(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            pooledConnectionImpl$usePrepared$1.L$0 = str;
            pooledConnectionImpl$usePrepared$1.L$1 = function1;
            pooledConnectionImpl$usePrepared$1.L$2 = kn1Var;
            pooledConnectionImpl$usePrepared$1.label = 1;
            if (kn1Var.b.a(pooledConnectionImpl$usePrepared$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
            mutex = kn1Var;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) pooledConnectionImpl$usePrepared$1.L$2;
            Function1 function3 = (Function1) pooledConnectionImpl$usePrepared$1.L$1;
            String str2 = (String) pooledConnectionImpl$usePrepared$1.L$0;
            kotlin.b.b(obj);
            function2 = function3;
            mutex = mutex2;
            str = str2;
        }
        try {
            e38 e38Var = new e38(this, kn1Var.O(str));
            try {
                Object objInvoke = function2.invoke(e38Var);
                dv9.u(e38Var);
                mutex.b(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    abc.t(e38Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            mutex.b(null);
            throw th3;
        }
    }

    @Override // defpackage.gia
    public final Boolean d(Continuation continuation) {
        if (this.e.get()) {
            l8c.x(21, "Connection is recycled");
            throw null;
        }
        cn1 cn1Var = (cn1) continuation.getContext().get(this.a);
        if (cn1Var != null && cn1Var.b == this) {
            return Boxing.boxBoolean(!this.d.isEmpty() || this.b.a.u());
        }
        l8c.x(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$beginTransaction$1 pooledConnectionImpl$beginTransaction$1;
        Mutex mutex;
        iy iyVar = this.d;
        if (continuationImpl instanceof PooledConnectionImpl$beginTransaction$1) {
            pooledConnectionImpl$beginTransaction$1 = (PooledConnectionImpl$beginTransaction$1) continuationImpl;
            int i2 = pooledConnectionImpl$beginTransaction$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$beginTransaction$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$beginTransaction$1 = new PooledConnectionImpl$beginTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$beginTransaction$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pooledConnectionImpl$beginTransaction$1.label;
        kn1 kn1Var = this.b;
        if (i3 == 0) {
            kotlin.b.b(obj);
            pooledConnectionImpl$beginTransaction$1.L$0 = transactor$SQLiteTransactionType;
            pooledConnectionImpl$beginTransaction$1.L$1 = kn1Var;
            pooledConnectionImpl$beginTransaction$1.label = 1;
            if (kn1Var.b.a(pooledConnectionImpl$beginTransaction$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = kn1Var;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) pooledConnectionImpl$beginTransaction$1.L$1;
            Transactor$SQLiteTransactionType transactor$SQLiteTransactionType2 = (Transactor$SQLiteTransactionType) pooledConnectionImpl$beginTransaction$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            transactor$SQLiteTransactionType = transactor$SQLiteTransactionType2;
        }
        try {
            int size = iyVar.size();
            if (iyVar.isEmpty()) {
                int i4 = h38.$EnumSwitchMapping$0[transactor$SQLiteTransactionType.ordinal()];
                if (i4 == 1) {
                    l8c.h("BEGIN DEFERRED TRANSACTION", kn1Var);
                } else if (i4 == 2) {
                    l8c.h("BEGIN IMMEDIATE TRANSACTION", kn1Var);
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    l8c.h("BEGIN EXCLUSIVE TRANSACTION", kn1Var);
                }
            } else {
                l8c.h("SAVEPOINT '" + size + '\'', kn1Var);
            }
            iyVar.addLast(new g38(size));
            Unit unit = Unit.a;
            mutex.b(null);
            return unit;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, ContinuationImpl continuationImpl) {
        PooledConnectionImpl$endTransaction$1 pooledConnectionImpl$endTransaction$1;
        Mutex mutex;
        iy iyVar = this.d;
        if (continuationImpl instanceof PooledConnectionImpl$endTransaction$1) {
            pooledConnectionImpl$endTransaction$1 = (PooledConnectionImpl$endTransaction$1) continuationImpl;
            int i2 = pooledConnectionImpl$endTransaction$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$endTransaction$1.label = i2 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$endTransaction$1 = new PooledConnectionImpl$endTransaction$1(this, continuationImpl);
        }
        Object obj = pooledConnectionImpl$endTransaction$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = pooledConnectionImpl$endTransaction$1.label;
        kn1 kn1Var = this.b;
        if (i3 == 0) {
            kotlin.b.b(obj);
            pooledConnectionImpl$endTransaction$1.L$0 = kn1Var;
            pooledConnectionImpl$endTransaction$1.Z$0 = z;
            pooledConnectionImpl$endTransaction$1.label = 1;
            if (kn1Var.b.a(pooledConnectionImpl$endTransaction$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = kn1Var;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = pooledConnectionImpl$endTransaction$1.Z$0;
            mutex = (Mutex) pooledConnectionImpl$endTransaction$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            if (iyVar.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            g38 g38Var = (g38) hd1.x(iyVar);
            if (z) {
                g38Var.getClass();
                if (iyVar.isEmpty()) {
                    l8c.h("END TRANSACTION", kn1Var);
                } else {
                    l8c.h("RELEASE SAVEPOINT '" + g38Var.a + '\'', kn1Var);
                }
            } else if (iyVar.isEmpty()) {
                l8c.h("ROLLBACK TRANSACTION", kn1Var);
            } else {
                l8c.h("ROLLBACK TRANSACTION TO SAVEPOINT '" + g38Var.a + '\'', kn1Var);
            }
            Unit unit = Unit.a;
            mutex.b(null);
            return unit;
        } catch (Throwable th) {
            mutex.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        PooledConnectionImpl$transaction$1 pooledConnectionImpl$transaction$1;
        Throwable th;
        Throwable th2;
        int i2;
        boolean z;
        if (continuationImpl instanceof PooledConnectionImpl$transaction$1) {
            pooledConnectionImpl$transaction$1 = (PooledConnectionImpl$transaction$1) continuationImpl;
            int i3 = pooledConnectionImpl$transaction$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pooledConnectionImpl$transaction$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
            }
        } else {
            pooledConnectionImpl$transaction$1 = new PooledConnectionImpl$transaction$1(this, continuationImpl);
        }
        Object objInvoke = pooledConnectionImpl$transaction$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = pooledConnectionImpl$transaction$1.label;
        ConnectionPool$RollbackException connectionPool$RollbackException = null;
        try {
            if (i4 == 0) {
                kotlin.b.b(objInvoke);
                if (transactor$SQLiteTransactionType == null) {
                    transactor$SQLiteTransactionType = Transactor$SQLiteTransactionType.DEFERRED;
                }
                pooledConnectionImpl$transaction$1.L$0 = function2;
                pooledConnectionImpl$transaction$1.label = 1;
                if (e(transactor$SQLiteTransactionType, pooledConnectionImpl$transaction$1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i4 == 1) {
                function2 = (Function2) pooledConnectionImpl$transaction$1.L$0;
                kotlin.b.b(objInvoke);
            } else {
                if (i4 != 2) {
                    if (i4 == 3 || i4 == 4) {
                        Object obj = pooledConnectionImpl$transaction$1.L$0;
                        kotlin.b.b(objInvoke);
                        return obj;
                    }
                    if (i4 != 5) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) pooledConnectionImpl$transaction$1.L$1;
                    th2 = (Throwable) pooledConnectionImpl$transaction$1.L$0;
                    try {
                        kotlin.b.b(objInvoke);
                        throw th;
                    } catch (SQLException e) {
                        e = e;
                        if (th2 != null) {
                            throw e;
                        }
                        nd3.a(th2, e);
                        throw th;
                    }
                }
                i2 = pooledConnectionImpl$transaction$1.I$0;
                kotlin.b.b(objInvoke);
            }
            z = i2 != 0;
            pooledConnectionImpl$transaction$1.L$0 = objInvoke;
            pooledConnectionImpl$transaction$1.label = 3;
            if (f(z, pooledConnectionImpl$transaction$1) != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
            f38 f38Var = new f38(this);
            pooledConnectionImpl$transaction$1.L$0 = null;
            pooledConnectionImpl$transaction$1.I$0 = 1;
            pooledConnectionImpl$transaction$1.label = 2;
            objInvoke = function2.invoke(f38Var, pooledConnectionImpl$transaction$1);
            if (objInvoke != coroutine_suspended) {
                i2 = 1;
                if (i2 != 0) {
                }
                pooledConnectionImpl$transaction$1.L$0 = objInvoke;
                pooledConnectionImpl$transaction$1.label = 3;
                if (f(z, pooledConnectionImpl$transaction$1) != coroutine_suspended) {
                    return objInvoke;
                }
            }
        } catch (Throwable th3) {
            try {
                if (th3 instanceof ConnectionPool$RollbackException) {
                    Object result = th3.getResult();
                    pooledConnectionImpl$transaction$1.L$0 = result;
                    pooledConnectionImpl$transaction$1.label = 4;
                    if (f(false, pooledConnectionImpl$transaction$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return result;
                }
                try {
                    throw th3;
                } catch (Throwable th4) {
                    connectionPool$RollbackException = th3;
                    th = th4;
                    pooledConnectionImpl$transaction$1.L$0 = connectionPool$RollbackException;
                    pooledConnectionImpl$transaction$1.L$1 = th;
                    pooledConnectionImpl$transaction$1.label = 5;
                    if (f(false, pooledConnectionImpl$transaction$1) != coroutine_suspended) {
                        throw th;
                    }
                    return coroutine_suspended;
                }
                pooledConnectionImpl$transaction$1.L$0 = connectionPool$RollbackException;
                pooledConnectionImpl$transaction$1.L$1 = th;
                pooledConnectionImpl$transaction$1.label = 5;
                if (f(false, pooledConnectionImpl$transaction$1) != coroutine_suspended) {
                    throw th;
                }
                return coroutine_suspended;
            } catch (SQLException e2) {
                e = e2;
                th = th;
                th2 = connectionPool$RollbackException;
                if (th2 != null) {
                    throw e;
                }
                nd3.a(th2, e);
                throw th;
            }
        }
        return coroutine_suspended;
    }
}
