package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallRankInfo;
import defpackage.j2b;
import defpackage.m55;
import defpackage.my5;
import defpackage.rv;
import defpackage.ws1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ int $shelfId$inlined;
    final /* synthetic */ Function2 $successCallback$inlined;
    final /* synthetic */ String $tabName$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, c cVar, int i2, String str, Function2 function2) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = cVar;
        this.$shelfId$inlined = i2;
        this.$tabName$inlined = str;
        this.$successCallback$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1 discoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0, this.$shelfId$inlined, this.$tabName$inlined, this.$successCallback$inlined);
        discoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverViewModel$requestRankBooks$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean zIsResponceOk = this.$resp$inlined.isResponceOk();
        BaseResp baseResp = this.$resp$inlined;
        if (zIsResponceOk) {
            ArrayList<HallBookBean> books = ((HallRankInfo) baseResp.data).getBooks();
            if (books != null && (!books.isEmpty())) {
                this.this$0.j(this.$shelfId$inlined, this.$tabName$inlined, books);
            }
            Function2 function2 = this.$successCallback$inlined;
            if (function2 != null) {
                function2.invoke(books, null);
            }
        } else {
            int i2 = baseResp.code;
            if (i2 != 6009902 && i2 != 9009900) {
                my5.h(baseResp.msg);
                return null;
            }
            Function2 function3 = this.$successCallback$inlined;
            if (function3 != null) {
                function3.invoke(null, null);
            }
            rv.B("DiscoverViewModel getRank resp.code=" + this.$resp$inlined.code);
        }
        return Unit.a;
    }
}
