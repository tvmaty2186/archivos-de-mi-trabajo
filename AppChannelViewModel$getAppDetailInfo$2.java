package com.newleaf.app.android.victor.appchannel;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2", f = "AppChannelViewModel.kt", i = {0, 1, 1}, l = {45, 46}, m = "invokeSuspend", n = {"uid", "response", "uid"}, nl = {46, 78}, s = {"J$0", "L$0", "J$0"}, v = 2)
final class AppChannelViewModel$getAppDetailInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appId;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2$1", f = "AppChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<AppInfoBean> $response;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<AppInfoBean> baseResp, b bVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = baseResp;
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String open;
            AppInfoBean.AppLinkBean.AndroidBean android2;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (!this.$response.isResponceOk() || this.$response.data == null) {
                int i2 = this.$response.code;
                b bVar = this.this$0;
                if (i2 == 6100014) {
                    bVar.b.setValue(Boxing.boxInt(4));
                } else {
                    bVar.b.setValue(Boxing.boxInt(11));
                }
            } else {
                this.this$0.b.setValue(Boxing.boxInt(-1));
                this.this$0.j.setValue(this.$response.data);
                this.this$0.f1916i.setNewData(this.$response.data.getApp_image());
                if (!this.$response.data.getTask_list().isEmpty()) {
                    this.this$0.f1915h.setNewData(this.$response.data.getTask_list().get(0).getReward_list());
                }
                ArrayList arrayList = new ArrayList();
                for (AppInfoBean appInfoBean : this.$response.data.getApp_list()) {
                    AppInfoBean.AppLinkBean app_link = appInfoBean.getApp_link();
                    if (app_link == null || (android2 = app_link.getAndroid()) == null || (open = android2.getOpen()) == null) {
                        open = "";
                    }
                    if (!open.equals("com.stardust.kissreader") || appInfoBean.is_open_task() != 0 || !ji1.c("com.stardust.kissreader")) {
                        arrayList.add(appInfoBean);
                    }
                }
                this.this$0.g.setNewData(arrayList);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppChannelViewModel$getAppDetailInfo$2(String str, b bVar, Continuation<? super AppChannelViewModel$getAppDetailInfo$2> continuation) {
        super(2, continuation);
        this.$appId = str;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppChannelViewModel$getAppDetailInfo$2(this.$appId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AppChannelViewModel$getAppDetailInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
    
        if (defpackage.ki1.S(r1, r6, r8) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto L5c
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r2
        L1d:
            long r4 = r8.J$0
            kotlin.b.b(r9)
            goto L3e
        L23:
            kotlin.b.b(r9)
            com.newleaf.app.android.victor.manager.l r9 = defpackage.xxa.a
            long r5 = r9.z()
            n3b r9 = defpackage.qp.c()
            java.lang.String r1 = r8.$appId
            r8.J$0 = r5
            r8.label = r4
            java.lang.Object r9 = r9.f(r5, r1, r8)
            if (r9 != r0) goto L3d
            goto L5b
        L3d:
            r4 = r5
        L3e:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2$1 r6 = new com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2$1
            com.newleaf.app.android.victor.appchannel.b r7 = r8.this$0
            r6.<init>(r9, r7, r2)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.J$0 = r4
            r8.label = r3
            java.lang.Object r8 = defpackage.ki1.S(r1, r6, r8)
            if (r8 != r0) goto L5c
        L5b:
            return r0
        L5c:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.appchannel.AppChannelViewModel$getAppDetailInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
