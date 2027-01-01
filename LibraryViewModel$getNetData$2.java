package com.newleaf.app.android.victor.library.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.LibraryResp;
import com.newleaf.app.android.victor.library.bean.LibraryVipSubBean;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.LibraryViewModel$getNetData$2", f = "LibraryViewModel.kt", i = {1, 1, 1}, l = {87, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend", n = {"ret", "newList", "deleteStyle"}, nl = {86, 164}, s = {"L$0", "L$1", "Z$0"}, v = 2)
final class LibraryViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.LibraryViewModel$getNetData$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.LibraryViewModel$getNetData$2$1", f = "LibraryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ List<LibraryBookBean> $newList;
        final /* synthetic */ BaseResp<LibraryResp> $ret;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, b bVar, BaseResp<LibraryResp> baseResp, List<LibraryBookBean> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = bVar;
            this.$ret = baseResp;
            this.$newList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isRefresh, this.this$0, this.$ret, this.$newList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String perkPromotionText;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$isRefresh) {
                this.this$0.p = this.$ret.data.getVipSubCfg();
                VipSubCfg vipSubCfg = this.$ret.data.getVipSubCfg();
                String perkPromotionText2 = vipSubCfg != null ? vipSubCfg.getPerkPromotionText() : null;
                if (perkPromotionText2 != null && perkPromotionText2.length() != 0) {
                    com.newleaf.app.android.victor.report.kissreport.c.m0(28, lt8.a, null, "vip_entry_show", "library_main", null, null);
                }
            }
            List<LibraryBookBean> list = this.$newList;
            if (list != null && !list.isEmpty()) {
                if (this.$isRefresh) {
                    ExecutorService executorService = od8.a;
                    od8.d(PvPage.Library, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    VipSubCfg vipSubCfg2 = this.$ret.data.getVipSubCfg();
                    perkPromotionText = vipSubCfg2 != null ? vipSubCfg2.getPerkPromotionText() : null;
                    if (perkPromotionText != null && perkPromotionText.length() != 0) {
                        VipSubCfg vipSubCfg3 = this.$ret.data.getVipSubCfg();
                        vipSubCfg3.getClass();
                        arrayList.add(new LibraryVipSubBean(vipSubCfg3));
                    }
                    arrayList.addAll(this.$newList);
                    this.this$0.f2118h.setNewData(arrayList);
                    LiveEventBus.get(EventBusConfigKt.EVENT_LIBRARY_REFRESH_SYNC_DATA).post(arrayList);
                    this.this$0.b.setValue(Boxing.boxInt(2));
                } else {
                    this.this$0.f2118h.addAll(this.$newList);
                    this.this$0.b.setValue(Boxing.boxInt(3));
                }
                this.this$0.m = this.$ret.data.getOffset();
                this.this$0.j.setValue(Boxing.boxBoolean(this.$newList.size() % this.this$0.n == 0));
            } else if (this.$isRefresh) {
                VipSubCfg vipSubCfg4 = this.$ret.data.getVipSubCfg();
                perkPromotionText = vipSubCfg4 != null ? vipSubCfg4.getPerkPromotionText() : null;
                if (perkPromotionText == null || perkPromotionText.length() == 0) {
                    this.this$0.f2118h.clear();
                    this.this$0.b.setValue(Boxing.boxInt(4));
                } else {
                    this.this$0.f2118h.clear();
                    ObservableArrayList observableArrayList = this.this$0.f2118h;
                    VipSubCfg vipSubCfg5 = this.$ret.data.getVipSubCfg();
                    vipSubCfg5.getClass();
                    observableArrayList.add(new LibraryVipSubBean(vipSubCfg5));
                    this.this$0.b.setValue(Boxing.boxInt(4));
                }
            } else {
                this.this$0.b.setValue(Boxing.boxInt(7));
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryViewModel$getNetData$2(b bVar, boolean z, Continuation<? super LibraryViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LibraryViewModel$getNetData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LibraryViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x013f, code lost:
    
        if (defpackage.ki1.S(r1, r10, r18) == r6) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.LibraryViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
