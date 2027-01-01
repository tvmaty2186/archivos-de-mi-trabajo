package androidx.room.util;

import androidx.room.RoomDatabase;
import androidx.room.Transactor$SQLiteTransactionType;
import defpackage.fia;
import defpackage.gia;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mg8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¨\u0006\u0003"}, d2 = {"R", "Lgia;", "transactor", "androidx/room/util/DBUtil__DBUtilKt$internalPerform$2", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
public final class DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 extends SuspendLambda implements Function2<gia, Continuation<Object>, Object> {
    final /* synthetic */ Function1 $block$inlined;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    final /* synthetic */ RoomDatabase $this_internalPerform;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¨\u0006\u0002"}, d2 = {"R", "Lfia;", "androidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<fia, Continuation<Object>, Object> {
        final /* synthetic */ Function1 $block$inlined;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$block$inlined = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.$block$inlined);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(fia fiaVar, Continuation<Object> continuation) {
            return ((AnonymousClass1) create(fiaVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            fia fiaVar = (fia) this.L$0;
            fiaVar.getClass();
            return this.$block$inlined.invoke(((mg8) fiaVar).a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1(boolean z, boolean z2, RoomDatabase roomDatabase, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.$inTransaction = z;
        this.$isReadOnly = z2;
        this.$this_internalPerform = roomDatabase;
        this.$block$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, continuation, this.$block$inlined);
        dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1.L$0 = obj;
        return dBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(gia giaVar, Continuation<Object> continuation) {
        return ((DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1) create(giaVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a0 A[PHI: r1 r9
      0x00a0: PHI (r1v11 gia) = (r1v8 gia), (r1v18 gia) binds: [B:35:0x009d, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:35:0x009d, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c3 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Transactor$SQLiteTransactionType transactor$SQLiteTransactionType;
        gia giaVar;
        gia giaVar2;
        Transactor$SQLiteTransactionType transactor$SQLiteTransactionType2;
        gia giaVar3;
        Boolean boolD;
        Object obj2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            gia giaVar4 = (gia) this.L$0;
            if (!this.$inTransaction) {
                giaVar4.getClass();
                return this.$block$inlined.invoke(((mg8) giaVar4).a());
            }
            boolean z = this.$isReadOnly;
            transactor$SQLiteTransactionType = z ? Transactor$SQLiteTransactionType.DEFERRED : Transactor$SQLiteTransactionType.IMMEDIATE;
            if (z) {
                giaVar = giaVar4;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = giaVar;
                this.L$1 = null;
                this.label = 3;
                obj = giaVar.b(transactor$SQLiteTransactionType, anonymousClass1, this);
                if (obj != coroutine_suspended) {
                    if (this.$isReadOnly) {
                        return obj;
                    }
                    this.L$0 = obj;
                    this.label = 4;
                    boolD = giaVar.d(this);
                    if (boolD != coroutine_suspended) {
                        obj2 = obj;
                        obj = boolD;
                        if (!((Boolean) obj).booleanValue()) {
                            this.$this_internalPerform.getInvalidationTracker().b();
                        }
                        return obj2;
                    }
                }
            } else {
                this.L$0 = giaVar4;
                this.L$1 = transactor$SQLiteTransactionType;
                this.label = 1;
                Boolean boolD2 = giaVar4.d(this);
                if (boolD2 != coroutine_suspended) {
                    giaVar2 = giaVar4;
                    obj = boolD2;
                    transactor$SQLiteTransactionType2 = transactor$SQLiteTransactionType;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            transactor$SQLiteTransactionType2 = (Transactor$SQLiteTransactionType) this.L$1;
            giaVar2 = (gia) this.L$0;
            b.b(obj);
        } else {
            if (i2 == 2) {
                transactor$SQLiteTransactionType2 = (Transactor$SQLiteTransactionType) this.L$1;
                giaVar3 = (gia) this.L$0;
                b.b(obj);
                transactor$SQLiteTransactionType = transactor$SQLiteTransactionType2;
                giaVar = giaVar3;
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = giaVar;
                this.L$1 = null;
                this.label = 3;
                obj = giaVar.b(transactor$SQLiteTransactionType, anonymousClass2, this);
                if (obj != coroutine_suspended) {
                    if (this.$isReadOnly) {
                        return obj;
                    }
                    this.L$0 = obj;
                    this.label = 4;
                    boolD = giaVar.d(this);
                    if (boolD != coroutine_suspended) {
                        obj2 = obj;
                        obj = boolD;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                giaVar = (gia) this.L$0;
                b.b(obj);
                if (this.$isReadOnly) {
                    return obj;
                }
                this.L$0 = obj;
                this.label = 4;
                boolD = giaVar.d(this);
                if (boolD != coroutine_suspended) {
                    obj2 = obj;
                    obj = boolD;
                }
                return coroutine_suspended;
            }
            if (i2 != 4) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.L$0;
            b.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            this.$this_internalPerform.getInvalidationTracker().b();
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            transactor$SQLiteTransactionType = transactor$SQLiteTransactionType2;
            giaVar = giaVar2;
            AnonymousClass1 anonymousClass3 = new AnonymousClass1(null, this.$block$inlined);
            this.L$0 = giaVar;
            this.L$1 = null;
            this.label = 3;
            obj = giaVar.b(transactor$SQLiteTransactionType, anonymousClass3, this);
            if (obj != coroutine_suspended) {
                if (this.$isReadOnly) {
                    return obj;
                }
                this.L$0 = obj;
                this.label = 4;
                boolD = giaVar.d(this);
                if (boolD != coroutine_suspended) {
                    obj2 = obj;
                    obj = boolD;
                    if (!((Boolean) obj).booleanValue()) {
                        this.$this_internalPerform.getInvalidationTracker().b();
                    }
                    return obj2;
                }
            }
        } else {
            androidx.room.b invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
            this.L$0 = giaVar2;
            this.L$1 = transactor$SQLiteTransactionType2;
            this.label = 2;
            if (invalidationTracker.c(this) != coroutine_suspended) {
                giaVar3 = giaVar2;
                transactor$SQLiteTransactionType = transactor$SQLiteTransactionType2;
                giaVar = giaVar3;
                AnonymousClass1 anonymousClass4 = new AnonymousClass1(null, this.$block$inlined);
                this.L$0 = giaVar;
                this.L$1 = null;
                this.label = 3;
                obj = giaVar.b(transactor$SQLiteTransactionType, anonymousClass4, this);
                if (obj != coroutine_suspended) {
                    if (this.$isReadOnly) {
                        return obj;
                    }
                    this.L$0 = obj;
                    this.label = 4;
                    boolD = giaVar.d(this);
                    if (boolD != coroutine_suspended) {
                        obj2 = obj;
                        obj = boolD;
                        if (!((Boolean) obj).booleanValue()) {
                            this.$this_internalPerform.getInvalidationTracker().b();
                        }
                        return obj2;
                    }
                }
            }
        }
        return coroutine_suspended;
    }
}
