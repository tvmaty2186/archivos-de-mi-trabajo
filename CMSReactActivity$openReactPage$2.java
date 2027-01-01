package com.newleaf.app.android.victor.cmsrn;

import android.os.SystemClock;
import com.newleaf.app.android.victor.cmsrn.engine.c;
import defpackage.au0;
import defpackage.cx0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.CMSReactActivity$openReactPage$2", f = "CMSReactActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CMSReactActivity$openReactPage$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ au0 $key;
    int label;
    final /* synthetic */ CMSReactActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMSReactActivity$openReactPage$2(CMSReactActivity cMSReactActivity, au0 au0Var, Continuation<? super CMSReactActivity$openReactPage$2> continuation) {
        super(2, continuation);
        this.this$0 = cMSReactActivity;
        this.$key = au0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CMSReactActivity$openReactPage$2(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CMSReactActivity$openReactPage$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        cx0 cx0Var = this.this$0.I;
        if (cx0Var == null) {
            Intrinsics.h("pageState");
            throw null;
        }
        f0 f0Var = cx0Var.a;
        Boolean bool = Boolean.FALSE;
        f0Var.getClass();
        f0Var.k(null, bool);
        cx0Var.d = false;
        c cVar = cx0Var.b;
        if (cVar != null) {
            cVar.f = null;
        }
        cx0 cx0Var2 = this.this$0.I;
        if (cx0Var2 == null) {
            Intrinsics.h("pageState");
            throw null;
        }
        au0 au0Var = this.$key;
        au0Var.getClass();
        c cVar2 = cx0Var2.b;
        if (cVar2 == null) {
            zg0.p("pageMetrics unavailable in test PageState");
            return null;
        }
        f0 f0Var2 = cVar2.b;
        f0Var2.getClass();
        f0Var2.k(null, au0Var);
        if (cVar2.c == 0) {
            cVar2.c = SystemClock.elapsedRealtime();
        }
        cVar2.d = SystemClock.elapsedRealtime();
        return Unit.a;
    }
}
