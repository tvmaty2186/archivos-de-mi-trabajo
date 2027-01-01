package androidx.datastore.core;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import defpackage.m55;
import defpackage.p05;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", i = {}, l = {387, 388, 390}, m = "invokeSuspend", n = {}, s = {})
final class DataStoreImpl$readDataOrHandleCorruption$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $newData;
    final /* synthetic */ Ref$IntRef $version;
    Object L$0;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$3(Ref$ObjectRef<Object> ref$ObjectRef, f fVar, Ref$IntRef ref$IntRef, Continuation<? super DataStoreImpl$readDataOrHandleCorruption$3> continuation) {
        super(1, continuation);
        this.$newData = ref$ObjectRef;
        this.this$0 = fVar;
        this.$version = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new DataStoreImpl$readDataOrHandleCorruption$3(this.$newData, this.this$0, this.$version, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
        return ((DataStoreImpl$readDataOrHandleCorruption$3) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Ref$IntRef ref$IntRef;
        Ref$ObjectRef<Object> ref$ObjectRef;
        T t;
        Ref$IntRef ref$IntRef2;
        Object obj3;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                ref$ObjectRef = this.$newData;
                f fVar = this.this$0;
                this.L$0 = ref$ObjectRef;
                this.label = 1;
                Object objI = fVar.i(this);
                t = objI;
                if (objI == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                kotlin.b.b(obj);
                t = obj;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$IntRef = (Ref$IntRef) this.L$0;
                    kotlin.b.b(obj);
                    obj2 = obj;
                    ref$IntRef.element = ((Number) obj2).intValue();
                    return Unit.a;
                }
                ref$IntRef2 = (Ref$IntRef) this.L$0;
                kotlin.b.b(obj);
                obj3 = obj;
            }
            ref$IntRef2.element = ((Number) obj3).intValue();
            return Unit.a;
            ref$ObjectRef.element = t;
            ref$IntRef2 = this.$version;
            p05 p05VarG = this.this$0.g();
            this.L$0 = ref$IntRef2;
            this.label = 2;
            Integer numA = ((m) p05VarG).a();
            obj3 = numA;
            if (numA == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$IntRef2.element = ((Number) obj3).intValue();
        } catch (CorruptionException unused) {
            Ref$IntRef ref$IntRef3 = this.$version;
            f fVar2 = this.this$0;
            Object obj4 = this.$newData.element;
            this.L$0 = ref$IntRef3;
            this.label = 3;
            Object objJ = fVar2.j(obj4, true, this);
            if (objJ != coroutine_suspended) {
                obj2 = objJ;
                ref$IntRef = ref$IntRef3;
            }
            return coroutine_suspended;
        }
        return Unit.a;
    }
}
