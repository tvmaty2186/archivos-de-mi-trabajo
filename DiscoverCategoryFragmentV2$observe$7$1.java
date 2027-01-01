package com.newleaf.app.android.victor.hall.discover.newhall;

import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.uz3;
import defpackage.ws1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2$observe$7$1", f = "DiscoverCategoryFragmentV2.kt", i = {}, l = {596}, m = "invokeSuspend", n = {}, nl = {597}, s = {}, v = 2)
final class DiscoverCategoryFragmentV2$observe$7$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DiscoverCategoryFragmentV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryFragmentV2$observe$7$1(DiscoverCategoryFragmentV2 discoverCategoryFragmentV2, Continuation<? super DiscoverCategoryFragmentV2$observe$7$1> continuation) {
        super(2, continuation);
        this.this$0 = discoverCategoryFragmentV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverCategoryFragmentV2$observe$7$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryFragmentV2$observe$7$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                this.label = 1;
                if (l8c.e(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            SmartRefreshLayout smartRefreshLayout = ((uz3) this.this$0.O().k()).s;
            smartRefreshLayout.getClass();
            smartRefreshLayout.r(true);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        this.this$0.k = null;
        return Unit.a;
    }
}
