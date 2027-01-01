package androidx.work.impl.constraints.controllers;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.e88;
import defpackage.ho1;
import defpackage.id0;
import defpackage.io1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.vy5;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Le88;", "Luo1;", "", "<anonymous>", "(Le88;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
final class BaseConstraintController$track$1 extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseConstraintController$track$1(a aVar, Continuation<? super BaseConstraintController$track$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseConstraintController$track$1 baseConstraintController$track$1 = new BaseConstraintController$track$1(this.this$0, continuation);
        baseConstraintController$track$1.L$0 = obj;
        return baseConstraintController$track$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
        return ((BaseConstraintController$track$1) create(e88Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            e88 e88Var = (e88) this.L$0;
            a aVar = this.this$0;
            final id0 id0Var = new id0(aVar, e88Var);
            ho1 ho1Var = aVar.a;
            ho1Var.getClass();
            synchronized (ho1Var.c) {
                try {
                    if (ho1Var.d.add(id0Var)) {
                        if (ho1Var.d.size() == 1) {
                            ho1Var.e = ho1Var.a();
                            vy5 vy5VarC = vy5.c();
                            int i3 = io1.a;
                            Objects.toString(ho1Var.e);
                            vy5VarC.getClass();
                            ho1Var.c();
                        }
                        id0Var.a(ho1Var.e);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            final a aVar2 = this.this$0;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.work.impl.constraints.controllers.BaseConstraintController$track$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m170invoke() {
                    ho1 ho1Var2 = aVar2.a;
                    id0 id0Var2 = id0Var;
                    ho1Var2.getClass();
                    id0Var2.getClass();
                    synchronized (ho1Var2.c) {
                        try {
                            if (ho1Var2.d.remove(id0Var2) && ho1Var2.d.isEmpty()) {
                                ho1Var2.d();
                            }
                            Unit unit2 = Unit.a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m170invoke();
                    return Unit.a;
                }
            };
            this.label = 1;
            if (c.a(e88Var, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
