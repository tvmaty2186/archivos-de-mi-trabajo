package androidx.compose.material;

import defpackage.bl4;
import defpackage.e35;
import defpackage.f68;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ot3;
import defpackage.qla;
import defpackage.r62;
import defpackage.t53;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.yz2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.material.DefaultButtonElevation$elevation$3", f = "Button.kt", i = {}, l = {561}, m = "invokeSuspend", n = {}, s = {})
final class DefaultButtonElevation$elevation$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ androidx.compose.animation.core.a $animatable;
    final /* synthetic */ e35 $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ r62 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultButtonElevation$elevation$3(androidx.compose.animation.core.a aVar, r62 r62Var, float f, e35 e35Var, Continuation<? super DefaultButtonElevation$elevation$3> continuation) {
        super(2, continuation);
        this.$animatable = aVar;
        this.this$0 = r62Var;
        this.$target = f;
        this.$interaction = e35Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DefaultButtonElevation$elevation$3(this.$animatable, this.this$0, this.$target, this.$interaction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((DefaultButtonElevation$elevation$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        e35 ot3Var;
        Object objE;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        qla qlaVar = null;
        if (i2 == 0) {
            kotlin.b.b(obj);
            float f = ((yz2) this.$animatable.e.getValue()).a;
            this.this$0.getClass();
            if (yz2.a(f, 8.0f)) {
                ot3Var = new f68(vc7.b);
            } else {
                this.this$0.getClass();
                if (yz2.a(f, 4.0f)) {
                    ot3Var = new bl4();
                } else {
                    this.this$0.getClass();
                    ot3Var = yz2.a(f, 4.0f) ? new ot3() : null;
                }
            }
            androidx.compose.animation.core.a aVar = this.$animatable;
            float f2 = this.$target;
            e35 e35Var = this.$interaction;
            this.label = 1;
            qla qlaVar2 = t53.b;
            qla qlaVar3 = t53.a;
            if (e35Var != null) {
                if ((e35Var instanceof f68) || (e35Var instanceof bl4) || (e35Var instanceof ot3)) {
                    qlaVar = qlaVar3;
                }
            } else if (ot3Var != null) {
                if (ot3Var instanceof f68) {
                    qlaVar = qlaVar2;
                } else if (ot3Var instanceof bl4) {
                    qlaVar = t53.c;
                } else if (ot3Var instanceof ot3) {
                    qlaVar = qlaVar2;
                }
            }
            if (qlaVar == null ? (objE = aVar.e(new yz2(f2), this)) != m55.getCOROUTINE_SUSPENDED() : (objE = androidx.compose.animation.core.a.c(aVar, new yz2(f2), qlaVar, this)) != m55.getCOROUTINE_SUSPENDED()) {
                objE = Unit.a;
            }
            if (objE == coroutine_suspended) {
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
