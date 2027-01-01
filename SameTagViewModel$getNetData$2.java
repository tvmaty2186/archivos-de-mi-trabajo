package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.SameTagViewModel$getNetData$2", f = "SameTagViewModel.kt", i = {1}, l = {86, 93}, m = "invokeSuspend", n = {"ret"}, nl = {91, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, s = {"L$0"}, v = 2)
final class SameTagViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.foryou.viewmodel.SameTagViewModel$getNetData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.SameTagViewModel$getNetData$2$1", f = "SameTagViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseResp<ItemPageList> $ret;
        int label;
        final /* synthetic */ h this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, BaseResp<ItemPageList> baseResp, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = hVar;
            this.$ret = baseResp;
            this.$isRefresh = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ret, this.$isRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<HallBookBean> books;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.v = false;
            h hVar = this.this$0;
            hVar.t++;
            ItemPageList itemPageList = this.$ret.data;
            hVar.q = itemPageList != null ? itemPageList.getShow_session_id() : null;
            ItemPageList itemPageList2 = this.$ret.data;
            if (itemPageList2 != null && (books = itemPageList2.getBooks()) != null) {
                boolean z = this.$isRefresh;
                h hVar2 = this.this$0;
                if (z) {
                    hVar2.f2058i.setNewData(books);
                } else {
                    Boxing.boxBoolean(hVar2.f2058i.addAll(books));
                }
            }
            if (this.this$0.f2058i.isEmpty() && this.$isRefresh) {
                this.this$0.g.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            ItemPageList itemPageList3 = this.$ret.data;
            itemPageList3.getClass();
            if (itemPageList3.isFinished() != 1 || this.this$0.f2058i.isEmpty()) {
                this.this$0.f2057h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
            } else {
                if (!(CollectionsKt.V(this.this$0.f2058i) instanceof o57)) {
                    this.this$0.f2058i.add(new o57(null, 3));
                }
                this.this$0.f2057h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SameTagViewModel$getNetData$2(h hVar, boolean z, Continuation<? super SameTagViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SameTagViewModel$getNetData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SameTagViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0106, code lost:
    
        if (defpackage.ki1.S(r13, r1, r12) == r0) goto L47;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.viewmodel.SameTagViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
