package com.newleaf.app.android.victor.dialog;

import android.os.Bundle;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.dialog.bean.PopConfig;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.dialog.web.ChristmasWebDialog;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import defpackage.zy5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39", f = "TestDialogActivity.kt", i = {1}, l = {2009, 2011}, m = "invokeSuspend", n = {"resp"}, nl = {2010, 2025}, s = {"L$0"}, v = 2)
final class TestDialogActivity$showDialog$39 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ TestDialogActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39$2", f = "TestDialogActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<PopConfig> $resp;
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
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (!this.$resp.isResponceOk() || this.$resp.data.getLists() == null) {
                rea.j("活动没有配置，接口数据返回为空");
                zy5 zy5Var = zy5.a;
                zy5.a.e("reelshort", "getPopConfig, fail==>" + this.$resp);
            } else {
                List<PopData> lists = this.$resp.data.getLists();
                if (lists != null) {
                    TestDialogActivity testDialogActivity = this.this$0;
                    ChristmasWebDialog christmasWebDialog = new ChristmasWebDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("dialog_data", lists.get(0));
                    christmasWebDialog.setArguments(bundle);
                    christmasWebDialog.show(testDialogActivity.getSupportFragmentManager(), "ChristmasWebDialog");
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestDialogActivity$showDialog$39(TestDialogActivity testDialogActivity, Continuation<? super TestDialogActivity$showDialog$39> continuation) {
        super(2, continuation);
        this.this$0 = testDialogActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestDialogActivity$showDialog$39(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((TestDialogActivity$showDialog$39) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
            com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39$2 r4 = new com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.TestDialogActivity$showDialog$39.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
