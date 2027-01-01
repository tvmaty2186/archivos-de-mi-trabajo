package androidx.compose.ui.platform;

import android.content.Context;
import android.view.View;
import defpackage.cv9;
import defpackage.ds5;
import defpackage.hn6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {0}, l = {391}, m = "invokeSuspend", n = {"durationScaleJob"}, s = {"L$0"})
final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ds5 $lifecycleOwner;
    final /* synthetic */ androidx.compose.runtime.l $recomposer;
    final /* synthetic */ m $self;
    final /* synthetic */ Ref$ObjectRef<hn6> $systemDurationScaleSettingConsumer;
    final /* synthetic */ View $this_createLifecycleAwareWindowRecomposer;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref$ObjectRef<hn6> ref$ObjectRef, androidx.compose.runtime.l lVar, ds5 ds5Var, m mVar, View view, Continuation<? super WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1> continuation) {
        super(2, continuation);
        this.$systemDurationScaleSettingConsumer = ref$ObjectRef;
        this.$recomposer = lVar;
        this.$lifecycleOwner = ds5Var;
        this.$self = mVar;
        this.$this_createLifecycleAwareWindowRecomposer = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$lifecycleOwner, this.$self, this.$this_createLifecycleAwareWindowRecomposer, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.L$0 = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        xh5 xh5Var;
        yt9 yt9VarC;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xh5Var = (xh5) this.L$0;
            try {
                kotlin.b.b(obj);
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                this.$lifecycleOwner.getLifecycle().c(this.$self);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                this.$lifecycleOwner.getLifecycle().c(this.$self);
                throw th;
            }
        }
        kotlin.b.b(obj);
        ws1 ws1Var = (ws1) this.L$0;
        try {
            hn6 hn6Var = this.$systemDurationScaleSettingConsumer.element;
            if (hn6Var != null) {
                Context applicationContext = this.$this_createLifecycleAwareWindowRecomposer.getContext().getApplicationContext();
                applicationContext.getClass();
                cv9 cv9VarA = n.a(applicationContext);
                hn6Var.a.setValue(Float.valueOf(((Number) cv9VarA.getValue()).floatValue()));
                yt9VarC = ki1.C(ws1Var, null, null, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1(cv9VarA, hn6Var, null), 3);
            } else {
                yt9VarC = null;
            }
            try {
                androidx.compose.runtime.l lVar = this.$recomposer;
                this.L$0 = yt9VarC;
                this.label = 1;
                if (lVar.C(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xh5Var = yt9VarC;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                this.$lifecycleOwner.getLifecycle().c(this.$self);
                return Unit.a;
            } catch (Throwable th2) {
                xh5Var = yt9VarC;
                th = th2;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                this.$lifecycleOwner.getLifecycle().c(this.$self);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            xh5Var = null;
        }
    }
}
