package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.bo;
import defpackage.co;
import defpackage.fo;
import defpackage.j2b;
import defpackage.lo;
import defpackage.m55;
import defpackage.rn;
import defpackage.s7a;
import defpackage.sa2;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Llo;", "V", "Lbo;", "<anonymous>", "()Lbo;"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.animation.core.Animatable$runAnimation$2", f = "Animatable.kt", i = {0, 0}, l = {291}, m = "invokeSuspend", n = {"endState", "clampingNeeded"}, s = {"L$0", "L$1"})
final class Animatable$runAnimation$2 extends SuspendLambda implements Function1<Continuation<? super bo>, Object> {
    final /* synthetic */ rn $animation;
    final /* synthetic */ Function1<a, Unit> $block;
    final /* synthetic */ Object $initialVelocity;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Animatable$runAnimation$2(a aVar, Object obj, rn rnVar, long j, Function1<? super a, Unit> function1, Continuation<? super Animatable$runAnimation$2> continuation) {
        super(1, continuation);
        this.this$0 = aVar;
        this.$initialVelocity = obj;
        this.$animation = rnVar;
        this.$startTime = j;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new Animatable$runAnimation$2(this.this$0, this.$initialVelocity, this.$animation, this.$startTime, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    @Nullable
    public final Object invoke(@Nullable Continuation<? super bo> continuation) {
        return ((Animatable$runAnimation$2) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        fo foVar;
        Ref$BooleanRef ref$BooleanRef;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                a aVar = this.this$0;
                fo foVar2 = aVar.c;
                lo loVar = (lo) ((Function1) aVar.a.b).invoke(this.$initialVelocity);
                foVar2.getClass();
                loVar.getClass();
                foVar2.c = loVar;
                this.this$0.e.setValue(((s7a) this.$animation).d);
                this.this$0.d.setValue(Boolean.TRUE);
                fo foVar3 = this.this$0.c;
                final fo foVar4 = new fo(foVar3.a, foVar3.b.getValue(), sa2.j(foVar3.c), foVar3.d, Long.MIN_VALUE, foVar3.f);
                final Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                rn rnVar = this.$animation;
                long j = this.$startTime;
                final a aVar2 = this.this$0;
                final Function1<a, Unit> function1 = this.$block;
                Function1<co, Unit> function2 = new Function1<co, Unit>() { // from class: androidx.compose.animation.core.Animatable$runAnimation$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull co coVar) {
                        coVar.getClass();
                        d.g(coVar, aVar2.c);
                        a aVar3 = aVar2;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = coVar.d;
                        Object objA = a.a(aVar3, parcelableSnapshotMutableState.getValue());
                        if (Intrinsics.b(objA, parcelableSnapshotMutableState.getValue())) {
                            Function1<a, Unit> function3 = function1;
                            if (function3 != null) {
                                function3.invoke(aVar2);
                                return;
                            }
                            return;
                        }
                        aVar2.c.b.setValue(objA);
                        foVar4.b.setValue(objA);
                        Function1<a, Unit> function4 = function1;
                        if (function4 != null) {
                            function4.invoke(aVar2);
                        }
                        coVar.f464h.setValue(Boolean.FALSE);
                        coVar.c.invoke();
                        ref$BooleanRef2.element = true;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((co) obj2);
                        return Unit.a;
                    }
                };
                this.L$0 = foVar4;
                this.L$1 = ref$BooleanRef2;
                this.label = 1;
                if (d.a(foVar4, rnVar, j, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                foVar = foVar4;
                ref$BooleanRef = ref$BooleanRef2;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$BooleanRef = (Ref$BooleanRef) this.L$1;
                foVar = (fo) this.L$0;
                kotlin.b.b(obj);
            }
            AnimationEndReason animationEndReason = ref$BooleanRef.element ? AnimationEndReason.BoundReached : AnimationEndReason.Finished;
            a.b(this.this$0);
            return new bo(foVar, animationEndReason);
        } catch (CancellationException e) {
            a.b(this.this$0);
            throw e;
        }
    }
}
