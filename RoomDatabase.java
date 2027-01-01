package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import defpackage.a09;
import defpackage.abc;
import defpackage.b09;
import defpackage.c3a;
import defpackage.c81;
import defpackage.dd1;
import defpackage.dia;
import defpackage.f48;
import defpackage.ff2;
import defpackage.fia;
import defpackage.g29;
import defpackage.gc7;
import defpackage.gia;
import defpackage.gx8;
import defpackage.h29;
import defpackage.ih1;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.my5;
import defpackage.n22;
import defpackage.n29;
import defpackage.nk6;
import defpackage.ns1;
import defpackage.py5;
import defpackage.q40;
import defpackage.r40;
import defpackage.rv;
import defpackage.rz7;
import defpackage.rz8;
import defpackage.s2a;
import defpackage.t76;
import defpackage.tz8;
import defpackage.u58;
import defpackage.uq1;
import defpackage.uz8;
import defpackage.v2a;
import defpackage.vz8;
import defpackage.wa1;
import defpackage.wq8;
import defpackage.ws1;
import defpackage.x2a;
import defpackage.xh5;
import defpackage.xj6;
import defpackage.xz8;
import defpackage.zb9;
import defpackage.zc2;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    @NotNull
    public static final uz8 Companion = new uz8();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;

    @Nullable
    private q40 autoCloser;
    private n22 configuration;
    private rz8 connectionManager;
    private ws1 coroutineScope;
    private Executor internalQueryExecutor;
    private b internalTracker;
    private Executor internalTransactionExecutor;

    @Nullable
    protected List<? extends tz8> mCallbacks;

    @Nullable
    protected volatile s2a mDatabase;
    private CoroutineContext transactionContext;

    @NotNull
    private final wa1 closeBarrier = new wa1(new RoomDatabase$closeBarrier$1(this));

    @NotNull
    private final ThreadLocal<CoroutineContext> suspendingTransactionContext = new ThreadLocal<>();

    @NotNull
    private final Map<KClass<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"androidx/room/RoomDatabase$JournalMode", "", "Landroidx/room/RoomDatabase$JournalMode;", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "resolve$room_runtime", "(Landroid/content/Context;)Landroidx/room/RoomDatabase$JournalMode;", "resolve", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final JournalMode resolve$room_runtime(@NotNull Context context) {
            context.getClass();
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabase$performClear$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasForeignKeys;
        final /* synthetic */ String[] $tableNames;
        int label;

        /* JADX INFO: renamed from: androidx.room.RoomDatabase$performClear$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgia;", "connection", "", "<anonymous>", "(Lgia;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 2, 3, 4}, l = {532, 533, 535, 541, 542, 543}, m = "invokeSuspend", n = {"connection", "connection", "connection", "connection", "connection"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
        public static final class C00071 extends SuspendLambda implements Function2<gia, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $hasForeignKeys;
            final /* synthetic */ String[] $tableNames;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RoomDatabase this$0;

            /* JADX INFO: renamed from: androidx.room.RoomDatabase$performClear$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lfia;", "", "<anonymous>", "(Lfia;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 1}, l = {537, 539}, m = "invokeSuspend", n = {"$this$withTransaction", "$this$withTransaction", "$this$forEach$iv"}, s = {"L$0", "L$0", "L$1"})
            public static final class C00081 extends SuspendLambda implements Function2<fia, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $hasForeignKeys;
                final /* synthetic */ String[] $tableNames;
                int I$0;
                int I$1;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00081(boolean z, String[] strArr, Continuation<? super C00081> continuation) {
                    super(2, continuation);
                    this.$hasForeignKeys = z;
                    this.$tableNames = strArr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00081 c00081 = new C00081(this.$hasForeignKeys, this.$tableNames, continuation);
                    c00081.L$0 = obj;
                    return c00081;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(fia fiaVar, Continuation<? super Unit> continuation) {
                    return ((C00081) create(fiaVar, continuation)).invokeSuspend(Unit.a);
                }

                /* JADX WARN: Code duplicated, block: B:17:0x0050  */
                /* JADX WARN: Code duplicated, block: B:21:0x006d  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
                
                    if (defpackage.r32.j(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
                
                    if (defpackage.r32.j(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x006a, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:20:0x006b). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                        int r1 = r9.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L2d
                        if (r1 == r3) goto L25
                        if (r1 != r2) goto L1e
                        int r1 = r9.I$1
                        int r4 = r9.I$0
                        java.lang.Object r5 = r9.L$1
                        java.lang.String[] r5 = (java.lang.String[]) r5
                        java.lang.Object r6 = r9.L$0
                        fia r6 = (defpackage.fia) r6
                        kotlin.b.b(r10)
                        goto L6b
                    L1e:
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        defpackage.j2b.h(r9)
                        r9 = 0
                        return r9
                    L25:
                        java.lang.Object r1 = r9.L$0
                        fia r1 = (defpackage.fia) r1
                        kotlin.b.b(r10)
                        goto L46
                    L2d:
                        kotlin.b.b(r10)
                        java.lang.Object r10 = r9.L$0
                        r1 = r10
                        fia r1 = (defpackage.fia) r1
                        boolean r10 = r9.$hasForeignKeys
                        if (r10 == 0) goto L46
                        r9.L$0 = r1
                        r9.label = r3
                        java.lang.String r10 = "PRAGMA defer_foreign_keys = TRUE"
                        java.lang.Object r10 = defpackage.r32.j(r1, r10, r9)
                        if (r10 != r0) goto L46
                        goto L6a
                    L46:
                        java.lang.String[] r10 = r9.$tableNames
                        int r4 = r10.length
                        r5 = 0
                        r6 = r1
                        r1 = r4
                        r4 = r5
                        r5 = r10
                    L4e:
                        if (r4 >= r1) goto L6d
                        r10 = r5[r4]
                        java.lang.String r7 = "DELETE FROM `"
                        r8 = 96
                        java.lang.String r10 = defpackage.ij6.h(r8, r7, r10)
                        r9.L$0 = r6
                        r9.L$1 = r5
                        r9.I$0 = r4
                        r9.I$1 = r1
                        r9.label = r2
                        java.lang.Object r10 = defpackage.r32.j(r6, r10, r9)
                        if (r10 != r0) goto L6b
                    L6a:
                        return r0
                    L6b:
                        int r4 = r4 + r3
                        goto L4e
                    L6d:
                        kotlin.Unit r9 = kotlin.Unit.a
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.AnonymousClass1.C00071.C00081.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00071(RoomDatabase roomDatabase, boolean z, String[] strArr, Continuation<? super C00071> continuation) {
                super(2, continuation);
                this.this$0 = roomDatabase;
                this.$hasForeignKeys = z;
                this.$tableNames = strArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00071 c00071 = new C00071(this.this$0, this.$hasForeignKeys, this.$tableNames, continuation);
                c00071.L$0 = obj;
                return c00071;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(gia giaVar, Continuation<? super Unit> continuation) {
                return ((C00071) create(giaVar, continuation)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x005d  */
            /* JADX WARN: Code duplicated, block: B:21:0x006f A[PHI: r1
              0x006f: PHI (r1v7 gia) = (r1v4 gia), (r1v4 gia), (r1v9 gia) binds: [B:17:0x005b, B:19:0x006c, B:10:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:24:0x0086 A[PHI: r1
              0x0086: PHI (r1v10 gia) = (r1v7 gia), (r1v12 gia) binds: [B:22:0x0083, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r1 r8
              0x0092: PHI (r1v13 gia) = (r1v10 gia), (r1v15 gia) binds: [B:25:0x008f, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]
              0x0092: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x008f, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:29:0x009a  */
            /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[PHI: r1
              0x00a8: PHI (r1v16 gia) = (r1v13 gia), (r1v18 gia) binds: [B:30:0x00a5, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
            
                if (defpackage.r32.j(r1, "VACUUM", r7) == r0) goto L34;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instruction units count: 212
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.AnonymousClass1.C00071.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, String[] strArr, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hasForeignKeys = z;
            this.$tableNames = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RoomDatabase.this.new AnonymousClass1(this.$hasForeignKeys, this.$tableNames, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                rz8 rz8Var = RoomDatabase.this.connectionManager;
                if (rz8Var == null) {
                    Intrinsics.h("connectionManager");
                    throw null;
                }
                C00071 c00071 = new C00071(RoomDatabase.this, this.$hasForeignKeys, this.$tableNames, null);
                this.label = 1;
                if (rz8Var.f.X(false, c00071, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    public static final void access$onClosed(RoomDatabase roomDatabase) throws Exception {
        ws1 ws1Var = roomDatabase.coroutineScope;
        if (ws1Var == null) {
            Intrinsics.h("coroutineScope");
            throw null;
        }
        abc.m(ws1Var, null);
        e eVar = roomDatabase.getInvalidationTracker().f262i;
        if (eVar != null) {
            eVar.c();
        }
        rz8 rz8Var = roomDatabase.connectionManager;
        if (rz8Var == null) {
            Intrinsics.h("connectionManager");
            throw null;
        }
        rz8Var.f.close();
        v2a v2aVar = rz8Var.g;
        if (v2aVar != null) {
            v2aVar.close();
        }
    }

    public static /* synthetic */ Cursor query$default(RoomDatabase roomDatabase, x2a x2aVar, CancellationSignal cancellationSignal, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: query");
            return null;
        }
        if ((i2 & 2) != 0) {
            cancellationSignal = null;
        }
        return roomDatabase.query(x2aVar, cancellationSignal);
    }

    public final Object a(Function0 function0) {
        if (!inCompatibilityMode()) {
            return androidx.room.util.a.b(this, false, true, new ih1(8, function0));
        }
        beginTransaction();
        try {
            Object objInvoke = function0.invoke();
            setTransactionSuccessful();
            return objInvoke;
        } finally {
            endTransaction();
        }
    }

    public final void addTypeConverter$room_runtime(@NotNull KClass<?> kClass, @NotNull Object obj) {
        kClass.getClass();
        obj.getClass();
        this.typeConverters.put(kClass, obj);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            j2b.h("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inCompatibilityMode() || inTransaction()) {
            return;
        }
        CoroutineContext coroutineContext = this.suspendingTransactionContext.get();
        if ((coroutineContext != null ? (dia) coroutineContext.get(dia.b) : null) == null) {
            return;
        }
        j2b.h("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    @ff2
    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        s2a writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.u()) {
            b invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            androidx.room.coroutines.g.a(new InvalidationTracker$syncBlocking$1(invalidationTracker, null));
        }
        if (writableDatabase.w0()) {
            writableDatabase.z();
        } else {
            writableDatabase.v();
        }
    }

    public abstract void clearAllTables();

    public void close() {
        wa1 wa1Var = this.closeBarrier;
        synchronized (wa1Var) {
            if (wa1Var.c.compareAndSet(false, true)) {
                Unit unit = Unit.a;
                while (wa1Var.b.get() != 0) {
                }
                wa1Var.a.invoke();
            }
        }
    }

    @NotNull
    public c3a compileStatement(@NotNull String str) {
        str.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().k0(str);
    }

    @NotNull
    public List<nk6> createAutoMigrations(@NotNull Map<KClass<Object>, Object> map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(t76.b(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(rv.H((KClass) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    @NotNull
    public final rz8 createConnectionManager$room_runtime(@NotNull n22 n22Var) {
        a09 a09Var;
        n22Var.getClass();
        try {
            b09 b09VarCreateOpenDelegate = createOpenDelegate();
            b09VarCreateOpenDelegate.getClass();
            a09Var = (a09) b09VarCreateOpenDelegate;
        } catch (NotImplementedError unused) {
            a09Var = null;
        }
        return a09Var == null ? new rz8(n22Var, new rz7(this, 18), new RoomDatabase$createConnectionManager$2(this)) : new rz8(n22Var, a09Var, new RoomDatabase$createConnectionManager$3(this));
    }

    @NotNull
    public abstract b createInvalidationTracker();

    @NotNull
    public b09 createOpenDelegate() {
        throw new NotImplementedError(null, 1, null);
    }

    @ff2
    @NotNull
    public v2a createOpenHelper(@NotNull n22 n22Var) {
        n22Var.getClass();
        throw new NotImplementedError(null, 1, null);
    }

    @ff2
    public void endTransaction() {
        getOpenHelper().getWritableDatabase().f0();
        if (inTransaction()) {
            return;
        }
        b invalidationTracker = getInvalidationTracker();
        invalidationTracker.c.e(invalidationTracker.f, invalidationTracker.g);
    }

    @ff2
    @NotNull
    public List<nk6> getAutoMigrations(@NotNull Map<Class<Object>, Object> map) {
        map.getClass();
        return EmptyList.INSTANCE;
    }

    @NotNull
    public final wa1 getCloseBarrier$room_runtime() {
        return this.closeBarrier;
    }

    @NotNull
    public final ws1 getCoroutineScope() {
        ws1 ws1Var = this.coroutineScope;
        if (ws1Var != null) {
            return ws1Var;
        }
        Intrinsics.h("coroutineScope");
        throw null;
    }

    @NotNull
    public final h29 getDriver() {
        n22 n22Var = this.configuration;
        if (n22Var == null) {
            Intrinsics.h("configuration");
            throw null;
        }
        h29 h29Var = n22Var.t;
        if (h29Var != null) {
            return h29Var;
        }
        j2b.h("No SQLiteDriver was configured with Room.");
        return null;
    }

    @NotNull
    public b getInvalidationTracker() {
        b bVar = this.internalTracker;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.h("internalTracker");
        throw null;
    }

    @NotNull
    public v2a getOpenHelper() {
        rz8 rz8Var = this.connectionManager;
        if (rz8Var == null) {
            Intrinsics.h("connectionManager");
            throw null;
        }
        v2a v2aVar = rz8Var.g;
        if (v2aVar != null) {
            return v2aVar;
        }
        j2b.h("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    @Nullable
    public final String getPath() {
        n22 n22Var = this.configuration;
        if (n22Var == null) {
            Intrinsics.h("configuration");
            throw null;
        }
        String str = n22Var.b;
        if (str == null) {
            return null;
        }
        if (n22Var != null) {
            return n22Var.a.getDatabasePath(str).getPath();
        }
        Intrinsics.h("configuration");
        throw null;
    }

    @NotNull
    public final CoroutineContext getQueryContext() {
        ws1 ws1Var = this.coroutineScope;
        if (ws1Var != null) {
            return ws1Var.getE();
        }
        Intrinsics.h("coroutineScope");
        throw null;
    }

    @NotNull
    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.h("internalQueryExecutor");
        throw null;
    }

    @NotNull
    public Set<KClass<Object>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(dd1.o(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(rv.J((Class) it.next()));
        }
        return CollectionsKt.t0(arrayList);
    }

    @ff2
    @NotNull
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return EmptySet.INSTANCE;
    }

    @NotNull
    public Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        int iB = t76.b(dd1.o(setEntrySet, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            c81 c81VarJ = rv.J(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(rv.J((Class) it2.next()));
            }
            Pair pair = new Pair(c81VarJ, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    @NotNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return kotlin.collections.b.d();
    }

    @NotNull
    public final ThreadLocal<CoroutineContext> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    @NotNull
    public final CoroutineContext getTransactionContext$room_runtime() {
        CoroutineContext coroutineContext = this.transactionContext;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.h("transactionContext");
        throw null;
    }

    @NotNull
    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.h("internalTransactionExecutor");
        throw null;
    }

    @ff2
    @Nullable
    public <T> T getTypeConverter(@NotNull Class<T> cls) {
        cls.getClass();
        return (T) this.typeConverters.get(wq8.a(cls));
    }

    public final boolean getUseTempTrackingTable$room_runtime() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        rz8 rz8Var = this.connectionManager;
        if (rz8Var != null) {
            return rz8Var.g != null;
        }
        Intrinsics.h("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().getWritableDatabase().u();
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x006d A[LOOP:0: B:3:0x0036->B:16:0x006d, LOOP_END] */
    public void init(@NotNull n22 n22Var) {
        CoroutineContext coroutineContext;
        boolean zContainsKey;
        int i2;
        int i3;
        n22Var.getClass();
        this.configuration = n22Var;
        boolean z = n22Var.v;
        String str = n22Var.b;
        Intent intent = n22Var.j;
        CoroutineContext coroutineContext2 = n22Var.u;
        this.useTempTrackingTable = z;
        this.connectionManager = createConnectionManager$room_runtime(n22Var);
        this.internalTracker = createInvalidationTracker();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<KClass<Object>> requiredAutoMigrationSpecClasses = getRequiredAutoMigrationSpecClasses();
        List list = n22Var.r;
        vz8 vz8Var = n22Var.d;
        int size = list.size();
        boolean[] zArr = new boolean[size];
        Iterator<KClass<Object>> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i4 = -1;
            if (it.hasNext()) {
                KClass<Object> next = it.next();
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i5 = size2 - 1;
                        i2 = i4;
                        if (next.isInstance(list.get(size2))) {
                            zArr[size2] = true;
                            i3 = size2;
                            break;
                        } else if (i5 >= 0) {
                            size2 = i5;
                            i4 = i2;
                        }
                    }
                    if (i3 >= 0) {
                        gx8.l("A required auto migration spec (", next.getQualifiedName(), ") is missing in the database configuration.");
                        return;
                    }
                    linkedHashMap.put(next, list.get(i3));
                } else {
                    i2 = -1;
                }
                i3 = i2;
                if (i3 >= 0) {
                    gx8.l("A required auto migration spec (", next.getQualifiedName(), ") is missing in the database configuration.");
                    return;
                }
                linkedHashMap.put(next, list.get(i3));
            } else {
                int size3 = list.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i6 = size3 - 1;
                        if (size3 >= size || !zArr[size3]) {
                            zg0.p("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            return;
                        } else if (i6 < 0) {
                            break;
                        } else {
                            size3 = i6;
                        }
                    }
                }
                for (nk6 nk6Var : createAutoMigrations(linkedHashMap)) {
                    int i7 = nk6Var.startVersion;
                    int i8 = nk6Var.endVersion;
                    LinkedHashMap linkedHashMap2 = vz8Var.a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i7))) {
                        Map mapD = (Map) linkedHashMap2.get(Integer.valueOf(i7));
                        if (mapD == null) {
                            mapD = kotlin.collections.b.d();
                        }
                        zContainsKey = mapD.containsKey(Integer.valueOf(i8));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        vz8Var.a(nk6Var);
                    }
                }
                Map<KClass<?>, List<KClass<?>>> requiredTypeConverterClassesMap$room_runtime = getRequiredTypeConverterClassesMap$room_runtime();
                List list2 = n22Var.q;
                boolean[] zArr2 = new boolean[list2.size()];
                Iterator<Map.Entry<KClass<?>, List<KClass<?>>>> it2 = requiredTypeConverterClassesMap$room_runtime.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        int size4 = list2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i9 = size4 - 1;
                                if (!zArr2[size4]) {
                                    my5.i("Unexpected type converter ", list2.get(size4), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    return;
                                } else if (i9 < 0) {
                                    break;
                                } else {
                                    size4 = i9;
                                }
                            }
                        }
                        v2a v2aVar = null;
                        if (coroutineContext2 != null) {
                            CoroutineContext.Element element = coroutineContext2.get(kotlin.coroutines.d.o9);
                            element.getClass();
                            ns1 ns1Var = (ns1) element;
                            Executor executorC = xz8.c(ns1Var);
                            this.internalQueryExecutor = executorC;
                            this.internalTransactionExecutor = new zb9(executorC, 1);
                            this.coroutineScope = abc.b(coroutineContext2.plus(new j2a((xh5) coroutineContext2.get(xj6.f4567h))));
                            boolean zInCompatibilityMode = inCompatibilityMode();
                            ws1 ws1Var = this.coroutineScope;
                            if (zInCompatibilityMode) {
                                if (ws1Var == null) {
                                    Intrinsics.h("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = ws1Var.getE().plus(ns1Var.h0(1));
                            } else {
                                if (ws1Var == null) {
                                    Intrinsics.h("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = ws1Var.getE();
                            }
                            this.transactionContext = coroutineContext;
                        } else {
                            this.internalQueryExecutor = n22Var.f3694h;
                            this.internalTransactionExecutor = new zb9(n22Var.f3695i, 1);
                            Executor executor = this.internalQueryExecutor;
                            if (executor == null) {
                                Intrinsics.h("internalQueryExecutor");
                                throw null;
                            }
                            uq1 uq1VarB = abc.b(xz8.B(executor).plus(rv.b()));
                            this.coroutineScope = uq1VarB;
                            CoroutineContext coroutineContext3 = uq1VarB.a;
                            Executor executor2 = this.internalTransactionExecutor;
                            if (executor2 == null) {
                                Intrinsics.h("internalTransactionExecutor");
                                throw null;
                            }
                            this.transactionContext = coroutineContext3.plus(xz8.B(executor2));
                        }
                        this.allowMainThreadQueries = n22Var.f;
                        rz8 rz8Var = this.connectionManager;
                        if (rz8Var == null) {
                            Intrinsics.h("connectionManager");
                            throw null;
                        }
                        v2a delegate = rz8Var.g;
                        if (delegate == null) {
                            delegate = null;
                            break;
                        }
                        while (!(delegate instanceof f48)) {
                            if (!(delegate instanceof zc2)) {
                                delegate = null;
                                break;
                            }
                            delegate = ((zc2) delegate).getDelegate();
                        }
                        rz8 rz8Var2 = this.connectionManager;
                        if (rz8Var2 == null) {
                            Intrinsics.h("connectionManager");
                            throw null;
                        }
                        v2a delegate2 = rz8Var2.g;
                        if (delegate2 != null) {
                            while (true) {
                                if (delegate2 instanceof r40) {
                                    v2aVar = delegate2;
                                    break;
                                } else if (!(delegate2 instanceof zc2)) {
                                    break;
                                } else {
                                    delegate2 = ((zc2) delegate2).getDelegate();
                                }
                            }
                        }
                        if (intent != null) {
                            if (str == null) {
                                zg0.p("Required value was null.");
                                return;
                            }
                            b invalidationTracker = getInvalidationTracker();
                            Context context = n22Var.a;
                            invalidationTracker.getClass();
                            context.getClass();
                            invalidationTracker.f261h = intent;
                            invalidationTracker.f262i = new e(context, str, invalidationTracker);
                            return;
                        }
                        return;
                    }
                    Map.Entry<KClass<?>, List<KClass<?>>> next2 = it2.next();
                    KClass<?> key = next2.getKey();
                    for (KClass<?> kClass : next2.getValue()) {
                        int size5 = list2.size() - 1;
                        if (size5 < 0) {
                            size5 = -1;
                            break;
                        }
                        while (true) {
                            int i10 = size5 - 1;
                            if (kClass.isInstance(list2.get(size5))) {
                                zArr2[size5] = true;
                                break;
                            } else {
                                if (i10 < 0) {
                                    size5 = -1;
                                    break;
                                }
                                size5 = i10;
                            }
                        }
                        if (size5 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + kClass.getQualifiedName() + ") for " + key.getQualifiedName() + " is missing in the database configuration.").toString());
                        }
                        addTypeConverter$room_runtime(kClass, list2.get(size5));
                    }
                }
            }
        }
    }

    public final void internalInitInvalidationTracker(@NotNull g29 g29Var) {
        g29Var.getClass();
        b invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        k kVar = invalidationTracker.c;
        kVar.getClass();
        n29 n29VarO = g29Var.O("PRAGMA query_only");
        try {
            n29VarO.N();
            boolean zO0 = n29VarO.o0();
            abc.t(n29VarO, null);
            if (!zO0) {
                l8c.h("PRAGMA temp_store = MEMORY", g29Var);
                l8c.h("PRAGMA recursive_triggers = 1", g29Var);
                l8c.h("DROP TABLE IF EXISTS room_table_modification_log", g29Var);
                if (kVar.d) {
                    l8c.h("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", g29Var);
                } else {
                    l8c.h(kotlin.text.d.u("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false), g29Var);
                }
                gc7 gc7Var = kVar.f266h;
                ReentrantLock reentrantLock = gc7Var.a;
                reentrantLock.lock();
                try {
                    gc7Var.d = true;
                    Unit unit = Unit.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (invalidationTracker.j) {
                try {
                    e eVar = invalidationTracker.f262i;
                    if (eVar != null) {
                        Intent intent = invalidationTracker.f261h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        eVar.b(intent);
                        Unit unit2 = Unit.a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                abc.t(n29VarO, th3);
                throw th4;
            }
        }
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        rz8 rz8Var = this.connectionManager;
        if (rz8Var == null) {
            Intrinsics.h("connectionManager");
            throw null;
        }
        s2a s2aVar = rz8Var.f4084h;
        if (s2aVar != null) {
            return s2aVar.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal$room_runtime() {
        rz8 rz8Var = this.connectionManager;
        if (rz8Var == null) {
            Intrinsics.h("connectionManager");
            throw null;
        }
        s2a s2aVar = rz8Var.f4084h;
        if (s2aVar != null) {
            return s2aVar.isOpen();
        }
        return false;
    }

    public final void performClear(boolean z, @NotNull String... strArr) {
        strArr.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        androidx.room.coroutines.g.a(new AnonymousClass1(z, strArr, null));
    }

    @NotNull
    public Cursor query(@NotNull x2a x2aVar, @Nullable CancellationSignal cancellationSignal) {
        x2aVar.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return cancellationSignal != null ? getOpenHelper().getWritableDatabase().H(x2aVar, cancellationSignal) : getOpenHelper().getWritableDatabase().Q(x2aVar);
    }

    public <V> V runInTransaction(@NotNull Callable<V> callable) {
        callable.getClass();
        return (V) a(new u58(callable, 13));
    }

    @ff2
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().c0();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z) {
        this.useTempTrackingTable = z;
    }

    @Nullable
    public final <R> Object useConnection(boolean z, @NotNull Function2<? super gia, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        rz8 rz8Var = this.connectionManager;
        if (rz8Var != null) {
            return rz8Var.f.X(z, function2, continuation);
        }
        Intrinsics.h("connectionManager");
        throw null;
    }

    @NotNull
    public final <T> T getTypeConverter(@NotNull KClass<T> kClass) {
        kClass.getClass();
        T t = (T) this.typeConverters.get(kClass);
        t.getClass();
        return t;
    }

    public void runInTransaction(@NotNull Runnable runnable) {
        runnable.getClass();
        a(new u58(runnable, 12));
    }

    @NotNull
    public Cursor query(@NotNull String str, @Nullable Object[] objArr) {
        str.getClass();
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().Q(new py5(str, objArr));
    }

    @NotNull
    public final Cursor query(@NotNull x2a x2aVar) {
        x2aVar.getClass();
        return query$default(this, x2aVar, null, 2, null);
    }

    @ff2
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @ff2
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    @ff2
    public void internalInitInvalidationTracker(@NotNull s2a s2aVar) {
        s2aVar.getClass();
        internalInitInvalidationTracker(new androidx.sqlite.driver.a(s2aVar));
    }
}
