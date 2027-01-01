package com.newleaf.app.android.victor.profile.ugcPlayList;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcPlaylistSubmitResp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cqa;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3", f = "UgcPlaylistPublishViewModel.kt", i = {2}, l = {Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE}, m = "invokeSuspend", n = {"resp"}, nl = {Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE, 331}, s = {"L$0"}, v = 2)
final class UgcPlaylistPublishViewModel$submit$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookIds;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3$1", f = "UgcPlaylistPublishViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<UgcPlaylistSubmitResp> $resp;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, BaseResp<UgcPlaylistSubmitResp> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$resp = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$resp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            String str = null;
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.this$0.s = false;
            BaseResp<UgcPlaylistSubmitResp> baseResp = this.$resp;
            if (baseResp == null || !baseResp.isSuccess()) {
                a aVar = this.this$0;
                BaseResp<UgcPlaylistSubmitResp> baseResp2 = this.$resp;
                if (baseResp2 != null) {
                    IntRange intRange = cqa.a;
                    int i2 = intRange.a;
                    int i3 = intRange.b;
                    int i4 = baseResp2.code;
                    if (i2 <= i4 && i4 <= i3) {
                        str = baseResp2.msg;
                    }
                }
                aVar.r = str;
                aVar.q.setValue(Boxing.boxInt(2));
            } else {
                this.this$0.u = true;
                LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED).post(this.this$0.f2294h);
                this.this$0.q.setValue(Boxing.boxInt(1));
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgcPlaylistPublishViewModel$submit$3(a aVar, String str, Continuation<? super UgcPlaylistPublishViewModel$submit$3> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$bookIds = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UgcPlaylistPublishViewModel$submit$3(this.this$0, this.$bookIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UgcPlaylistPublishViewModel$submit$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r13 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r13 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (defpackage.ki1.S(r12, r1, r11) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L25
            if (r1 == r4) goto L20
            if (r1 != r3) goto L1a
            java.lang.Object r12 = r12.L$0
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            kotlin.b.b(r13)
            goto L80
        L1a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L20:
            kotlin.b.b(r13)
            r11 = r12
            goto L64
        L25:
            kotlin.b.b(r13)
            r11 = r12
            goto L4b
        L2a:
            kotlin.b.b(r13)
            com.newleaf.app.android.victor.profile.ugcPlayList.a r13 = r12.this$0
            int r13 = r13.g
            if (r13 != r5) goto L4e
            n3b r6 = defpackage.qp.c()
            com.newleaf.app.android.victor.profile.ugcPlayList.a r13 = r12.this$0
            java.lang.String r7 = r13.f2294h
            java.lang.String r8 = r13.m
            java.lang.String r9 = r13.n
            java.lang.String r10 = r12.$bookIds
            r12.label = r5
            r11 = r12
            java.lang.Object r13 = r6.c0(r7, r8, r9, r10, r11)
            if (r13 != r0) goto L4b
            goto L7f
        L4b:
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            goto L66
        L4e:
            r11 = r12
            n3b r12 = defpackage.qp.c()
            com.newleaf.app.android.victor.profile.ugcPlayList.a r13 = r11.this$0
            java.lang.String r1 = r13.m
            java.lang.String r13 = r13.n
            java.lang.String r5 = r11.$bookIds
            r11.label = r4
            java.lang.Object r13 = r12.A0(r1, r13, r5, r11)
            if (r13 != r0) goto L64
            goto L7f
        L64:
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
        L66:
            pa2 r12 = defpackage.ow2.a
            yg4 r12 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3$1 r1 = new com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3$1
            com.newleaf.app.android.victor.profile.ugcPlayList.a r4 = r11.this$0
            r1.<init>(r4, r13, r2)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r11.L$0 = r13
            r11.label = r3
            java.lang.Object r12 = defpackage.ki1.S(r12, r1, r11)
            if (r12 != r0) goto L80
        L7f:
            return r0
        L80:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishViewModel$submit$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
