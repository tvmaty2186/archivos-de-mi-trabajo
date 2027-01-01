package com.newleaf.app.android.victor.library.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.plantgrass.PlayListCollectItem;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.ed9;
import defpackage.et6;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import java.util.Set;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2", f = "NewMyListViewModel.kt", i = {2}, l = {428, 434, 441}, m = "invokeSuspend", n = {"collectList"}, nl = {CommonGatewayClient.CODE_TOO_MANY_REQUESTS, 435, 468}, s = {"L$0"}, v = 2)
final class NewMyListViewModel$deleteWatchListItems$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $deleteIds;
    final /* synthetic */ boolean $isDeleteAll;
    final /* synthetic */ String $playListIds;
    Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2$1", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<PlayListCollectItem> $collectList;
        final /* synthetic */ Set<String> $deleteIds;
        final /* synthetic */ boolean $isDeleteAll;
        final /* synthetic */ String $playListIds;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, e eVar, Set<String> set, List<PlayListCollectItem> list, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isDeleteAll = z;
            this.this$0 = eVar;
            this.$deleteIds = set;
            this.$collectList = list;
            this.$playListIds = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isDeleteAll, this.this$0, this.$deleteIds, this.$collectList, this.$playListIds, continuation);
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
            boolean z = this.$isDeleteAll;
            e eVar = this.this$0;
            int i2 = 1;
            if (z) {
                eVar.w.clear();
                this.this$0.y = 0;
            } else {
                hd1.w(new et6(i2, this.$deleteIds), eVar.w);
                e eVar2 = this.this$0;
                int size = eVar2.y - this.$deleteIds.size();
                if (size < 0) {
                    size = 0;
                }
                eVar2.y = size;
            }
            ed9 ed9Var = new ed9(this.$isDeleteAll, this.$collectList);
            this.this$0.O = ed9Var;
            LiveEventBus.get(EventBusConfigKt.EVENT_SERIES_COLLECT_DATA_SYNC).post(ed9Var);
            lt8.a.H(false, "main_scene", "library_main", this.$isDeleteAll ? "ALL" : this.$playListIds, 0, "", "");
            e eVar3 = this.this$0;
            eVar3.A = false;
            eVar3.f2125i.setValue(Boxing.boxInt(12));
            this.this$0.j.setValue(Boxing.boxBoolean(false));
            this.this$0.q(true);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$deleteWatchListItems$2(boolean z, String str, e eVar, Set<String> set, Continuation<? super NewMyListViewModel$deleteWatchListItems$2> continuation) {
        super(2, continuation);
        this.$isDeleteAll = z;
        this.$playListIds = str;
        this.this$0 = eVar;
        this.$deleteIds = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$deleteWatchListItems$2(this.$isDeleteAll, this.$playListIds, this.this$0, this.$deleteIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewMyListViewModel$deleteWatchListItems$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r12 == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        if (r12 == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        if (defpackage.ki1.S(r12, r4, r11) == r0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r11 = r11.L$0
            java.util.List r11 = (java.util.List) r11
            kotlin.b.b(r12)
            goto La9
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L21:
            kotlin.b.b(r12)
            goto L65
        L25:
            kotlin.b.b(r12)
            goto L3e
        L29:
            kotlin.b.b(r12)
            boolean r12 = r11.$isDeleteAll
            if (r12 == 0) goto L56
            n3b r12 = defpackage.qp.c()
            r11.label = r5
            java.lang.Object r12 = r12.x(r11)
            if (r12 != r0) goto L3e
            goto La8
        L3e:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            if (r12 == 0) goto L4c
            boolean r1 = r12.isSuccess()
            if (r1 != r5) goto L4c
            kotlin.collections.EmptyList r12 = kotlin.collections.EmptyList.INSTANCE
        L4a:
            r8 = r12
            goto L88
        L4c:
            java.io.IOException r11 = new java.io.IOException
            if (r12 == 0) goto L52
            java.lang.String r2 = r12.msg
        L52:
            r11.<init>(r2)
            throw r11
        L56:
            n3b r12 = defpackage.qp.c()
            java.lang.String r1 = r11.$playListIds
            r11.label = r4
            java.lang.Object r12 = r12.G(r1, r11)
            if (r12 != r0) goto L65
            goto La8
        L65:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            if (r12 == 0) goto L76
            boolean r1 = r12.isResponceOk()
            if (r1 == 0) goto L70
            goto L76
        L70:
            java.lang.String r11 = r12.msg
            defpackage.ho3.h(r11)
            return r2
        L76:
            if (r12 == 0) goto Lac
            T r1 = r12.data
            com.newleaf.app.android.victor.hall.plantgrass.PlayListUncollectResp r1 = (com.newleaf.app.android.victor.hall.plantgrass.PlayListUncollectResp) r1
            if (r1 != 0) goto L7f
            goto Lac
        L7f:
            java.util.List r12 = r1.getList()
            if (r12 != 0) goto L4a
            kotlin.collections.EmptyList r12 = kotlin.collections.EmptyList.INSTANCE
            goto L4a
        L88:
            pa2 r12 = defpackage.ow2.a
            yg4 r12 = defpackage.b46.a
            com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2$1 r4 = new com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2$1
            boolean r5 = r11.$isDeleteAll
            com.newleaf.app.android.victor.library.viewmodel.e r6 = r11.this$0
            java.util.Set<java.lang.String> r7 = r11.$deleteIds
            java.lang.String r9 = r11.$playListIds
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r11.L$0 = r1
            r11.label = r3
            java.lang.Object r11 = defpackage.ki1.S(r12, r4, r11)
            if (r11 != r0) goto La9
        La8:
            return r0
        La9:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        Lac:
            java.io.IOException r11 = new java.io.IOException
            if (r12 == 0) goto Lb2
            java.lang.String r2 = r12.msg
        Lb2:
            r11.<init>(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteWatchListItems$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
