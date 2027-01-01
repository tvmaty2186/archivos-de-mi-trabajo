package androidx.datastore.core;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n02;
import defpackage.p05;
import defpackage.rv;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ln02;", "<anonymous>", "()Ln02;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {437, 458, 546, 468}, m = "invokeSuspend", n = {"updateLock", "initializationComplete", "currentData", "updateLock", "initializationComplete", "currentData", "api", "initializationComplete", "currentData", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
final class DataStoreImpl$InitDataStore$doRun$initData$1 extends SuspendLambda implements Function1<Continuation<? super n02>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ f this$0;
    final /* synthetic */ d this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1(f fVar, d dVar, Continuation<? super DataStoreImpl$InitDataStore$doRun$initData$1> continuation) {
        super(1, continuation);
        this.this$0 = fVar;
        this.this$1 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DataStoreImpl$InitDataStore$doRun$initData$1(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super n02> continuation) {
        return ((DataStoreImpl$InitDataStore$doRun$initData$1) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:40:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a4->B:51:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v5, types: [T, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws CorruptionException {
        Mutex mutexA;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$BooleanRef ref$BooleanRef2;
        Mutex mutex;
        Iterator it;
        Mutex mutex2;
        Ref$BooleanRef ref$BooleanRef3;
        Ref$ObjectRef ref$ObjectRef3;
        c cVar;
        Ref$ObjectRef ref$ObjectRef4;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Integer numA;
        Object obj3;
        int i2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutexA = rv.a();
            ref$BooleanRef = new Ref$BooleanRef();
            ref$ObjectRef = new Ref$ObjectRef();
            f fVar = this.this$0;
            this.L$0 = mutexA;
            this.L$1 = ref$BooleanRef;
            this.L$2 = ref$ObjectRef;
            this.L$3 = ref$ObjectRef;
            this.label = 1;
            obj = f.f(fVar, true, this);
            if (obj != coroutine_suspended) {
                ref$ObjectRef2 = ref$ObjectRef;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ref$ObjectRef = (Ref$ObjectRef) this.L$3;
            ref$ObjectRef2 = (Ref$ObjectRef) this.L$2;
            ref$BooleanRef = (Ref$BooleanRef) this.L$1;
            mutexA = (Mutex) this.L$0;
            kotlin.b.b(obj);
        } else {
            if (i3 == 2) {
                it = (Iterator) this.L$4;
                cVar = (c) this.L$3;
                ref$ObjectRef3 = (Ref$ObjectRef) this.L$2;
                ref$BooleanRef3 = (Ref$BooleanRef) this.L$1;
                mutex2 = (Mutex) this.L$0;
                kotlin.b.b(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.L$0 = mutex2;
                    this.L$1 = ref$BooleanRef3;
                    this.L$2 = ref$ObjectRef3;
                    this.L$3 = cVar;
                    this.L$4 = it;
                    this.label = 2;
                    if (function2.invoke(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ref$ObjectRef2 = ref$ObjectRef3;
                ref$BooleanRef2 = ref$BooleanRef3;
                mutex = mutex2;
                this.this$1.c = null;
                this.L$0 = ref$BooleanRef2;
                this.L$1 = ref$ObjectRef2;
                this.L$2 = mutex;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (mutex.a(this) != coroutine_suspended) {
                    ref$ObjectRef4 = ref$ObjectRef2;
                    ref$BooleanRef2.element = true;
                    Unit unit = Unit.a;
                    mutex.b(null);
                    obj2 = ref$ObjectRef4.element;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p05 p05VarG = this.this$0.g();
                    this.L$0 = obj2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.I$0 = iHashCode;
                    this.label = 4;
                    numA = ((m) p05VarG).a();
                    if (numA != coroutine_suspended) {
                        obj = numA;
                        obj3 = obj2;
                        i2 = iHashCode;
                    }
                }
                return coroutine_suspended;
            }
            if (i3 == 3) {
                mutex = (Mutex) this.L$2;
                ref$ObjectRef4 = (Ref$ObjectRef) this.L$1;
                ref$BooleanRef2 = (Ref$BooleanRef) this.L$0;
                kotlin.b.b(obj);
                try {
                    ref$BooleanRef2.element = true;
                    Unit unit2 = Unit.a;
                    mutex.b(null);
                    obj2 = ref$ObjectRef4.element;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    p05 p05VarG2 = this.this$0.g();
                    this.L$0 = obj2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.I$0 = iHashCode;
                    this.label = 4;
                    numA = ((m) p05VarG2).a();
                    if (numA != coroutine_suspended) {
                        obj = numA;
                        obj3 = obj2;
                        i2 = iHashCode;
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    mutex.b(null);
                    throw th;
                }
            }
            if (i3 != 4) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            obj3 = this.L$0;
            kotlin.b.b(obj);
        }
        return new n02(obj3, i2, ((Number) obj).intValue());
        ref$ObjectRef.element = ((n02) obj).b;
        c cVar2 = new c(mutexA, ref$BooleanRef, ref$ObjectRef2, this.this$0);
        List list = this.this$1.c;
        if (list != null) {
            it = list.iterator();
            mutex2 = mutexA;
            ref$BooleanRef3 = ref$BooleanRef;
            ref$ObjectRef3 = ref$ObjectRef2;
            cVar = cVar2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.L$0 = mutex2;
                this.L$1 = ref$BooleanRef3;
                this.L$2 = ref$ObjectRef3;
                this.L$3 = cVar;
                this.L$4 = it;
                this.label = 2;
                if (function2.invoke(cVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ref$ObjectRef2 = ref$ObjectRef3;
            ref$BooleanRef2 = ref$BooleanRef3;
            mutex = mutex2;
        } else {
            ref$BooleanRef2 = ref$BooleanRef;
            mutex = mutexA;
        }
        this.this$1.c = null;
        this.L$0 = ref$BooleanRef2;
        this.L$1 = ref$ObjectRef2;
        this.L$2 = mutex;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 3;
        if (mutex.a(this) != coroutine_suspended) {
            ref$ObjectRef4 = ref$ObjectRef2;
            ref$BooleanRef2.element = true;
            Unit unit3 = Unit.a;
            mutex.b(null);
            obj2 = ref$ObjectRef4.element;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            p05 p05VarG3 = this.this$0.g();
            this.L$0 = obj2;
            this.L$1 = null;
            this.L$2 = null;
            this.I$0 = iHashCode;
            this.label = 4;
            numA = ((m) p05VarG3).a();
            if (numA != coroutine_suspended) {
                obj = numA;
                obj3 = obj2;
                i2 = iHashCode;
                return new n02(obj3, i2, ((Number) obj).intValue());
            }
        }
        return coroutine_suspended;
    }
}
