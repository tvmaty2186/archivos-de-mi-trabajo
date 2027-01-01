package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.impl.e;
import defpackage.cd;
import defpackage.dv9;
import defpackage.evb;
import defpackage.ex3;
import defpackage.gv5;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.pe;
import defpackage.ry0;
import defpackage.sub;
import defpackage.vy5;
import defpackage.ws1;
import defpackage.zb9;
import defpackage.zu5;
import defpackage.zw3;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lws1;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", i = {}, l = {42, 50}, m = "invokeSuspend", n = {}, s = {})
final class WorkForegroundKt$workForeground$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Void>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ex3 $foregroundUpdater;
    final /* synthetic */ evb $spec;
    final /* synthetic */ gv5 $worker;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkForegroundKt$workForeground$2(gv5 gv5Var, evb evbVar, ex3 ex3Var, Context context, Continuation<? super WorkForegroundKt$workForeground$2> continuation) {
        super(2, continuation);
        this.$worker = gv5Var;
        this.$spec = evbVar;
        this.$foregroundUpdater = ex3Var;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkForegroundKt$workForeground$2(this.$worker, this.$spec, this.$foregroundUpdater, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Void> continuation) {
        return ((WorkForegroundKt$workForeground$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            zu5 foregroundInfoAsync = this.$worker.getForegroundInfoAsync();
            foregroundInfoAsync.getClass();
            gv5 gv5Var = this.$worker;
            this.label = 1;
            obj = e.a(foregroundInfoAsync, gv5Var, this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        zw3 zw3Var = (zw3) obj;
        if (zw3Var == null) {
            j2b.h(dv9.l(new StringBuilder("Worker was marked important ("), this.$spec.c, ") but did not provide ForegroundInfo"));
            return null;
        }
        int i3 = c.a;
        evb evbVar = this.$spec;
        vy5 vy5VarC = vy5.c();
        String str = evbVar.c;
        vy5VarC.getClass();
        ex3 ex3Var = this.$foregroundUpdater;
        Context context = this.$context;
        UUID id = this.$worker.getId();
        sub subVar = (sub) ex3Var;
        zb9 zb9Var = subVar.a.a;
        pe peVar = new pe(subVar, id, zw3Var, context, 19);
        zb9Var.getClass();
        ry0 ry0VarL = l8c.l(new cd(zb9Var, "setForegroundAsync", 10, peVar));
        this.label = 2;
        Object objA = androidx.concurrent.futures.c.a(ry0VarL, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
