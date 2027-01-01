package com.newleaf.app.android.victor.dialog;

import android.os.Bundle;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.dialog.bean.PopConfig;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.bean.PopLogic;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.c94;
import defpackage.i7a;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
import defpackage.rea;
import defpackage.t97;
import defpackage.v57;
import defpackage.ws1;
import defpackage.zy5;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27", f = "TestDialogActivity.kt", i = {1}, l = {1745, 1747}, m = "invokeSuspend", n = {"resp"}, nl = {1746, 1822}, s = {"L$0"}, v = 2)
final class TestDialogActivity$showDialog$27 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ TestDialogActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27$2", f = "TestDialogActivity.kt", i = {0, 0, 0}, l = {1754}, m = "invokeSuspend", n = {"config", "info", "$i$a$-let-TestDialogActivity$showDialog$27$2$1"}, nl = {1760}, s = {"L$1", "L$2", "I$0"}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<PopConfig> $resp;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ TestDialogActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseResp<PopConfig> baseResp, TestDialogActivity testDialogActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$resp = baseResp;
            this.this$0 = testDialogActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$resp, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TestDialogActivity testDialogActivity;
            String activityId;
            String url;
            Object objO;
            String version;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (!this.$resp.isResponceOk() || this.$resp.data.getLists() == null) {
                    rea.j("活动没有配置，接口数据返回为空");
                    zy5 zy5Var = zy5.a;
                    zy5.a.e("reelshort", "getPopConfig, fail==>" + this.$resp);
                } else {
                    List<PopData> lists = this.$resp.data.getLists();
                    if (lists != null) {
                        testDialogActivity = this.this$0;
                        Object data = lists.get(0).getData();
                        PopLogic popLogic = data != null ? (PopLogic) qc4.a.fromJson(c94.H(data), PopLogic.class) : null;
                        Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                        com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
                        String str = "";
                        if (popLogic == null || (activityId = popLogic.getActivityId()) == null) {
                            activityId = "";
                        }
                        if (popLogic == null || (url = popLogic.getUrl()) == null) {
                            url = "";
                        }
                        if (popLogic != null && (version = popLogic.getVersion()) != null) {
                            str = version;
                        }
                        this.L$0 = testDialogActivity;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(lists);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(popLogic);
                        this.I$0 = 0;
                        this.label = 1;
                        objO = com.newleaf.app.android.victor.webReward.b.o(bVarP, activityId, url, str, "discover", this, 16);
                        if (objO == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.a;
            }
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            TestDialogActivity testDialogActivity2 = (TestDialogActivity) this.L$0;
            kotlin.b.b(obj);
            testDialogActivity = testDialogActivity2;
            objO = obj;
            String str2 = (String) objO;
            if (testDialogActivity.isFinishing() || testDialogActivity.isDestroyed() || testDialogActivity.getSupportFragmentManager().N()) {
                return Unit.a;
            }
            if (str2.length() <= 0 || testDialogActivity.L != null) {
                WebFragment2 webFragment2 = testDialogActivity.L;
                if (webFragment2 != null) {
                    try {
                        w supportFragmentManager = testDialogActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                        aVar.k(webFragment2);
                        aVar.f(false);
                        testDialogActivity.L = null;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                WebFragment2 webFragment3 = new WebFragment2();
                Bundle bundle = new Bundle();
                bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, new WebPageParams(null, str2, "discover", "main_scene", null, false, 0, "WebCheckInDialog", null, null, null, null, null, null, null, null, null, false, null, false, 1048369, null));
                webFragment3.setArguments(bundle);
                webFragment3.r = new i7a(28);
                webFragment3.s = new t97(22, testDialogActivity, webFragment3);
                testDialogActivity.L = webFragment3;
                w supportFragmentManager2 = testDialogActivity.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(supportFragmentManager2);
                aVar2.d(R.id.fc_web_checkin, webFragment3, "CheckInWebFragment");
                aVar2.f(false);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDialogActivity$showDialog$27(TestDialogActivity testDialogActivity, Continuation<? super TestDialogActivity$showDialog$27> continuation) {
        super(2, continuation);
        this.this$0 = testDialogActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestDialogActivity$showDialog$27(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((TestDialogActivity$showDialog$27) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L4d
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L31
        L21:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            r6.label = r4
            java.lang.Object r7 = r7.V0(r6)
            if (r7 != r0) goto L31
            goto L4c
        L31:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27$2 r4 = new com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27$2
            com.newleaf.app.android.victor.dialog.TestDialogActivity r5 = r6.this$0
            r4.<init>(r7, r5, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L4d
        L4c:
            return r0
        L4d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$27.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
