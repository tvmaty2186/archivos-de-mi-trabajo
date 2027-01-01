package com.newleaf.app.android.victor;

import com.newleaf.app.android.victor.task.victor.activity.MainActivityLaunchInitializer;
import defpackage.aj1;
import defpackage.dx;
import defpackage.j2b;
import defpackage.m36;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.MainActivity$startMainActivityStartupTasks$1", f = "MainActivity.kt", i = {}, l = {399}, m = "invokeSuspend", n = {}, nl = {400}, s = {}, v = 2)
final class MainActivity$startMainActivityStartupTasks$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ dx $startup;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$startMainActivityStartupTasks$1(MainActivity mainActivity, dx dxVar, Continuation<? super MainActivity$startMainActivityStartupTasks$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$startup = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$startMainActivityStartupTasks$1(this.this$0, this.$startup, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainActivity$startMainActivityStartupTasks$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            MainActivity mainActivity = this.this$0;
            dx dxVar = this.$startup;
            this.label = 1;
            if (MainActivity.B(mainActivity, dxVar, MainActivityLaunchInitializer.class, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        aj1 aj1Var = this.this$0.C;
        if (!aj1Var.g0()) {
            aj1Var.e0(Unit.a);
        }
        MainActivity mainActivity2 = this.this$0;
        if (!mainActivity2.isDestroyed() && !mainActivity2.isFinishing()) {
            try {
                mainActivity2.runOnUiThread(new m36(mainActivity2, 0));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return Unit.a;
    }
}
