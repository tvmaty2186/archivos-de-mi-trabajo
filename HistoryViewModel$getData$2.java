package com.newleaf.app.android.victor.library.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.LibraryResp;
import defpackage.ij4;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.od8;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.HistoryViewModel$getData$2", f = "HistoryViewModel.kt", i = {1, 1, 1, 1}, l = {79, 101}, m = "invokeSuspend", n = {"ret", "historyList", "deleteStyle", "isDeleteAll"}, nl = {78, 127}, s = {"L$0", "L$1", "Z$0", "I$0"}, v = 2)
final class HistoryViewModel$getData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ ij4 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.HistoryViewModel$getData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.HistoryViewModel$getData$2$1", f = "HistoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<LibraryBookBean> $historyList;
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseResp<LibraryResp> $ret;
        int label;
        final /* synthetic */ ij4 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<LibraryBookBean> list, boolean z, ij4 ij4Var, BaseResp<LibraryResp> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$historyList = list;
            this.$isRefresh = z;
            this.this$0 = ij4Var;
            this.$ret = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$historyList, this.$isRefresh, this.this$0, this.$ret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            List<LibraryBookBean> list = this.$historyList;
            if (list == null || list.isEmpty()) {
                boolean z = this.$isRefresh;
                ij4 ij4Var = this.this$0;
                if (z) {
                    ij4Var.g.clear();
                    this.this$0.b.setValue(Boxing.boxInt(4));
                } else {
                    ij4Var.b.setValue(Boxing.boxInt(7));
                }
            } else {
                if (this.$isRefresh) {
                    ExecutorService executorService = od8.a;
                    od8.d(PvPage.History, 0, 6);
                    this.this$0.g.setNewData(this.$historyList);
                    LiveEventBus.get(EventBusConfigKt.EVENT_HISTORY_REFRESH_SYNC_DATA).post(this.$historyList);
                    this.this$0.b.setValue(Boxing.boxInt(2));
                } else {
                    this.this$0.g.addAll(this.$historyList);
                    this.this$0.b.setValue(Boxing.boxInt(3));
                }
                this.this$0.l = this.$ret.data.getOffset();
                int size = this.$historyList.size();
                ij4 ij4Var2 = this.this$0;
                boolean z2 = size % ij4Var2.m == 0;
                if (!z2) {
                    ij4Var2.g.add(new o57(null, 3));
                }
                this.this$0.j.setValue(Boxing.boxBoolean(z2));
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryViewModel$getData$2(ij4 ij4Var, boolean z, Continuation<? super HistoryViewModel$getData$2> continuation) {
        super(2, continuation);
        this.this$0 = ij4Var;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryViewModel$getData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HistoryViewModel$getData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00db, code lost:
    
        if (defpackage.ki1.S(r1, r10, r17) == r6) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.HistoryViewModel$getData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
