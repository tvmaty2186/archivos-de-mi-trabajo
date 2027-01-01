package androidx.compose.foundation;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.av9;
import defpackage.f68;
import defpackage.h91;
import defpackage.j2b;
import defpackage.kr6;
import defpackage.l8c;
import defpackage.lr6;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zr6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1", f = "Clickable.kt", i = {1}, l = {TTAdConstant.LANDING_PAGE_TYPE_CODE, TTAdConstant.IMAGE_LIST_CODE}, m = "invokeSuspend", n = {"pressInteraction"}, s = {"L$0"})
public final class ClickableKt$handlePressInteraction$2$delayJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ av9 $delayPressInteraction;
    final /* synthetic */ kr6 $interactionSource;
    final /* synthetic */ long $pressPoint;
    final /* synthetic */ zr6 $pressedInteraction;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$handlePressInteraction$2$delayJob$1(av9 av9Var, long j, kr6 kr6Var, zr6 zr6Var, Continuation<? super ClickableKt$handlePressInteraction$2$delayJob$1> continuation) {
        super(2, continuation);
        this.$delayPressInteraction = av9Var;
        this.$pressPoint = j;
        this.$interactionSource = kr6Var;
        this.$pressedInteraction = zr6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ClickableKt$handlePressInteraction$2$delayJob$1(this.$delayPressInteraction, this.$pressPoint, this.$interactionSource, this.$pressedInteraction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((ClickableKt$handlePressInteraction$2$delayJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        f68 f68Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            if (((Boolean) ((Function0) this.$delayPressInteraction.getValue()).invoke()).booleanValue()) {
                long j = h91.a;
                this.label = 1;
                if (l8c.e(j, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f68Var = (f68) this.L$0;
            kotlin.b.b(obj);
        }
        this.$pressedInteraction.setValue(f68Var);
        return Unit.a;
        f68 f68Var2 = new f68(this.$pressPoint);
        kr6 kr6Var = this.$interactionSource;
        this.L$0 = f68Var2;
        this.label = 2;
        if (((lr6) kr6Var).a(f68Var2, this) != coroutine_suspended) {
            f68Var = f68Var2;
            this.$pressedInteraction.setValue(f68Var);
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
