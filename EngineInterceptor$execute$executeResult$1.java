package coil.intercept;

import defpackage.j2b;
import defpackage.j93;
import defpackage.kh7;
import defpackage.m55;
import defpackage.oc3;
import defpackage.ok3;
import defpackage.qq9;
import defpackage.tk1;
import defpackage.vt4;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lj93;", "<anonymous>", "(Lws1;)Lj93;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
final class EngineInterceptor$execute$executeResult$1 extends SuspendLambda implements Function2<ws1, Continuation<? super j93>, Object> {
    final /* synthetic */ Ref$ObjectRef<tk1> $components;
    final /* synthetic */ oc3 $eventListener;
    final /* synthetic */ Ref$ObjectRef<ok3> $fetchResult;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ Ref$ObjectRef<kh7> $options;
    final /* synthetic */ vt4 $request;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$execute$executeResult$1(a aVar, Ref$ObjectRef<ok3> ref$ObjectRef, Ref$ObjectRef<tk1> ref$ObjectRef2, vt4 vt4Var, Object obj, Ref$ObjectRef<kh7> ref$ObjectRef3, oc3 oc3Var, Continuation<? super EngineInterceptor$execute$executeResult$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$fetchResult = ref$ObjectRef;
        this.$components = ref$ObjectRef2;
        this.$request = vt4Var;
        this.$mappedData = obj;
        this.$options = ref$ObjectRef3;
        this.$eventListener = oc3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new EngineInterceptor$execute$executeResult$1(this.this$0, this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super j93> continuation) {
        return ((EngineInterceptor$execute$executeResult$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = this.this$0;
        qq9 qq9Var = (qq9) this.$fetchResult.element;
        tk1 tk1Var = this.$components.element;
        vt4 vt4Var = this.$request;
        Object obj2 = this.$mappedData;
        kh7 kh7Var = this.$options.element;
        oc3 oc3Var = this.$eventListener;
        this.label = 1;
        Object objA = a.a(aVar, qq9Var, tk1Var, vt4Var, obj2, kh7Var, oc3Var, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
