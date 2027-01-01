package androidx.compose.foundation;

import defpackage.abc;
import defpackage.av9;
import defpackage.d68;
import defpackage.i28;
import defpackage.j2b;
import defpackage.kr6;
import defpackage.m55;
import defpackage.u44;
import defpackage.vc7;
import defpackage.zr6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.ClickableKt$clickable$4$gesture$1", f = "Clickable.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
public final class ClickableKt$clickable$4$gesture$1 extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
    final /* synthetic */ av9 $delayPressInteraction;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ kr6 $interactionSource;
    final /* synthetic */ av9 $onClickState;
    final /* synthetic */ zr6 $pressedInteraction;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1", f = "Clickable.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements u44 {
        final /* synthetic */ av9 $delayPressInteraction;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ kr6 $interactionSource;
        final /* synthetic */ zr6 $pressedInteraction;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, kr6 kr6Var, zr6 zr6Var, av9 av9Var, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$enabled = z;
            this.$interactionSource = kr6Var;
            this.$pressedInteraction = zr6Var;
            this.$delayPressInteraction = av9Var;
        }

        @Override // defpackage.u44
        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m32invoked4ec7I((d68) obj, ((vc7) obj2).a, (Continuation) obj3);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m32invoked4ec7I(@NotNull d68 d68Var, long j, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, continuation);
            anonymousClass1.L$0 = d68Var;
            anonymousClass1.J$0 = j;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                d68 d68Var = (d68) this.L$0;
                long j = this.J$0;
                if (this.$enabled) {
                    kr6 kr6Var = this.$interactionSource;
                    zr6 zr6Var = this.$pressedInteraction;
                    av9 av9Var = this.$delayPressInteraction;
                    this.label = 1;
                    Object objV = abc.v(new ClickableKt$handlePressInteraction$2(d68Var, j, kr6Var, zr6Var, av9Var, null), this);
                    if (objV != m55.getCOROUTINE_SUSPENDED()) {
                        objV = Unit.a;
                    }
                    if (objV == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$clickable$4$gesture$1(boolean z, kr6 kr6Var, zr6 zr6Var, av9 av9Var, av9 av9Var2, Continuation<? super ClickableKt$clickable$4$gesture$1> continuation) {
        super(2, continuation);
        this.$enabled = z;
        this.$interactionSource = kr6Var;
        this.$pressedInteraction = zr6Var;
        this.$delayPressInteraction = av9Var;
        this.$onClickState = av9Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ClickableKt$clickable$4$gesture$1 clickableKt$clickable$4$gesture$1 = new ClickableKt$clickable$4$gesture$1(this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, this.$onClickState, continuation);
        clickableKt$clickable$4$gesture$1.L$0 = obj;
        return clickableKt$clickable$4$gesture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull i28 i28Var, @Nullable Continuation<? super Unit> continuation) {
        return ((ClickableKt$clickable$4$gesture$1) create(i28Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            i28 i28Var = (i28) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, null);
            final boolean z = this.$enabled;
            final av9 av9Var = this.$onClickState;
            Function1<vc7, Unit> function1 = new Function1<vc7, Unit>() { // from class: androidx.compose.foundation.ClickableKt$clickable$4$gesture$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj2) {
                    m33invokek4lQ0M(((vc7) obj2).a);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m33invokek4lQ0M(long j) {
                    if (z) {
                        ((Function0) av9Var.getValue()).invoke();
                    }
                }
            };
            this.label = 1;
            if (androidx.compose.foundation.gestures.d.b(i28Var, anonymousClass1, function1, this) == coroutine_suspended) {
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
