package coil.compose;

import android.graphics.drawable.Drawable;
import coil.size.Precision;
import coil.size.Scale;
import defpackage.cf;
import defpackage.d2a;
import defpackage.i00;
import defpackage.j2b;
import defpackage.k00;
import defpackage.l00;
import defpackage.l2c;
import defpackage.m55;
import defpackage.n00;
import defpackage.pb3;
import defpackage.pc2;
import defpackage.tt4;
import defpackage.uya;
import defpackage.vs4;
import defpackage.vt4;
import defpackage.wp1;
import defpackage.ws1;
import defpackage.xp1;
import defpackage.zt4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "coil.compose.AsyncImagePainter$onRemembered$1", f = "AsyncImagePainter.kt", i = {}, l = {246}, m = "invokeSuspend", n = {}, s = {})
final class AsyncImagePainter$onRemembered$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: coil.compose.AsyncImagePainter$onRemembered$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lvt4;", "it", "Ll00;", "<anonymous>", "(Lvt4;)Ll00;"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "coil.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<vt4, Continuation<? super l00>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(e eVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull vt4 vt4Var, @Nullable Continuation<? super l00> continuation) {
            return ((AnonymousClass2) create(vt4Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            e eVar;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                e eVar2 = this.this$0;
                vs4 vs4Var = (vs4) eVar2.u.getValue();
                e eVar3 = this.this$0;
                vt4 vt4Var = (vt4) eVar3.t.getValue();
                tt4 tt4VarA = vt4.a(vt4Var);
                tt4VarA.d = new cf(eVar3, 2);
                tt4VarA.o = null;
                tt4VarA.p = null;
                tt4VarA.q = null;
                pc2 pc2Var = vt4Var.y;
                if (pc2Var.a == null) {
                    tt4VarA.m = new n00(eVar3);
                    tt4VarA.o = null;
                    tt4VarA.p = null;
                    tt4VarA.q = null;
                }
                if (pc2Var.b == null) {
                    xp1 xp1Var = eVar3.p;
                    int i3 = uya.b;
                    tt4VarA.n = Intrinsics.b(xp1Var, wp1.b) ? true : Intrinsics.b(xp1Var, wp1.c) ? Scale.FIT : Scale.FILL;
                }
                if (pc2Var.c != Precision.EXACT) {
                    tt4VarA.e = Precision.INEXACT;
                }
                vt4 vt4VarA = tt4VarA.a();
                this.L$0 = eVar2;
                this.label = 1;
                Object objC = ((coil.b) vs4Var).c(vt4VarA, this);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objC;
                eVar = eVar2;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eVar = (e) this.L$0;
                kotlin.b.b(obj);
            }
            zt4 zt4Var = (zt4) obj;
            Function1 function1 = e.v;
            eVar.getClass();
            if (zt4Var instanceof d2a) {
                d2a d2aVar = (d2a) zt4Var;
                return new k00(eVar.j(d2aVar.a), d2aVar);
            }
            if (!(zt4Var instanceof pb3)) {
                l2c.g();
                return null;
            }
            pb3 pb3Var = (pb3) zt4Var;
            Drawable drawable = pb3Var.a;
            return new i00(drawable != null ? eVar.j(drawable) : null, pb3Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncImagePainter$onRemembered$1(e eVar, Continuation<? super AsyncImagePainter$onRemembered$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
    }

    public static final /* synthetic */ Object access$invokeSuspend$updateState(e eVar, l00 l00Var, Continuation continuation) {
        Function1 function1 = e.v;
        eVar.k(l00Var);
        return Unit.a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AsyncImagePainter$onRemembered$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((AsyncImagePainter$onRemembered$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            final e eVar = this.this$0;
            kotlinx.coroutines.flow.internal.d dVarP = kotlinx.coroutines.flow.e.p(androidx.compose.runtime.e.i(new Function0<vt4>() { // from class: coil.compose.AsyncImagePainter$onRemembered$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final vt4 invoke() {
                    return (vt4) eVar.t.getValue();
                }
            }), new AnonymousClass2(this.this$0, null));
            c cVar = new c(this.this$0);
            this.label = 1;
            if (dVarP.collect(cVar, this) == coroutine_suspended) {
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
