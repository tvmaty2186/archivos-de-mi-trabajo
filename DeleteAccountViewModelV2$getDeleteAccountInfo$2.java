package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yd2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$getDeleteAccountInfo$2", f = "DeleteAccountViewModelV2.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {81, TsExtractor.TS_STREAM_TYPE_DVBSUBS, TTAdConstant.DOWNLOAD_URL_CODE}, m = "invokeSuspend", n = {"response", "data", "reasons", "newReasonItems", "newConfirmItems", "newSurveyTitle", "response", "data", "reasons", "$i$f$runOnMain"}, nl = {82, 103, TTAdConstant.IMAGE_CODE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class DeleteAccountViewModelV2$getDeleteAccountInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$getDeleteAccountInfo$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$getDeleteAccountInfo$2$1", f = "DeleteAccountViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeleteAccountInfoResp $data;
        final /* synthetic */ List<Object> $newConfirmItems;
        final /* synthetic */ List<yd2> $newReasonItems;
        final /* synthetic */ String $newSurveyTitle;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(b bVar, DeleteAccountInfoResp deleteAccountInfoResp, String str, List<? extends yd2> list, List<? extends Object> list2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
            this.$data = deleteAccountInfoResp;
            this.$newSurveyTitle = str;
            this.$newReasonItems = list;
            this.$newConfirmItems = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$data, this.$newSurveyTitle, this.$newReasonItems, this.$newConfirmItems, continuation);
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
            b bVar = this.this$0;
            bVar.A = false;
            bVar.u = "";
            bVar.y = this.$data.getDeleteCount();
            this.this$0.z = this.$data.getMaxLimit();
            this.this$0.w = this.$data.getCancelSubscription();
            b bVar2 = this.this$0;
            UserInfoDetail userInfo = this.$data.getUserInfo();
            bVar2.x = userInfo != null ? userInfo.getAccount() : null;
            this.this$0.p.setValue(Boxing.boxBoolean(false));
            this.this$0.o.setValue(this.$newSurveyTitle);
            this.this$0.l.setNewData(this.$newReasonItems);
            this.this$0.m.setNewData(this.$newConfirmItems);
            this.this$0.n.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAccountViewModelV2$getDeleteAccountInfo$2(b bVar, Continuation<? super DeleteAccountViewModelV2$getDeleteAccountInfo$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeleteAccountViewModelV2$getDeleteAccountInfo$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeleteAccountViewModelV2$getDeleteAccountInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0177, code lost:
    
        if (defpackage.ki1.S(r2, r6, r13) == r0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a0, code lost:
    
        if (defpackage.ki1.S(r4, r6, r13) == r0) goto L84;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountViewModelV2$getDeleteAccountInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
