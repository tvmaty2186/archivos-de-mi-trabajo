package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.yo2;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1", f = "DiscoverCategoryViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ yo2 $cache$inlined;
    final /* synthetic */ RequestScene $requestScene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1(Continuation continuation, b bVar, yo2 yo2Var, RequestScene requestScene) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$cache$inlined = yo2Var;
        this.$requestScene$inlined = requestScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1 discoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1 = new DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1(continuation, this.this$0, this.$cache$inlined, this.$requestScene$inlined);
        discoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1.L$0 = obj;
        return discoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$restorePageCache$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b bVar;
        f fVar;
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar2 = this.this$0;
        yo2 yo2Var = this.$cache$inlined;
        int i2 = b.R;
        bVar2.getClass();
        List list = yo2Var.a;
        bVar2.y = 1;
        bVar2.L = yo2Var.b;
        bVar2.l = yo2Var.c;
        int i3 = yo2Var.f;
        bVar2.v = i3;
        bVar2.B.setValue(Integer.valueOf(i3));
        boolean z = yo2Var.d;
        bVar2.P = z;
        bVar2.r.setValue(Boolean.valueOf(z));
        bVar2.f2035i.setNewData(list);
        bVar2.w = false;
        bVar2.I = false;
        bVar2.D.setValue(list.isEmpty() ? 4 : 2);
        bVar2.C.setValue(Boolean.TRUE);
        String strS = this.this$0.D() ? this.this$0.s() : "filter-001";
        ExecutorService executorService = od8.a;
        od8.c(PvPage.Discover, this.this$0.n, strS);
        ki1.C(ws1Var, null, null, new DiscoverCategoryViewModelV2$restorePageCache$2$1(this.this$0, null), 3);
        if (this.$requestScene$inlined == RequestScene.REQUEST_FILTER && (fVar = (bVar = this.this$0).f2034h) != null) {
            fVar.p(this.$cache$inlined.e, "result_show", strS, b.w(bVar));
        }
        return Unit.a;
    }
}
