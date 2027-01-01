package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.RateConfigJumpInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.km2;
import defpackage.m55;
import defpackage.os6;
import defpackage.rea;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2", f = "ScoringDialog.kt", i = {0, 1, 1}, l = {Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 134}, m = "invokeSuspend", n = {"content", "content", "response"}, nl = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 169}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class ScoringDialog$initView$2$2$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ScoringDialog this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2$2", f = "ScoringDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<RateConfigJumpInfo> $response;
        int label;
        final /* synthetic */ ScoringDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScoringDialog scoringDialog, BaseResp<RateConfigJumpInfo> baseResp, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = scoringDialog;
            this.$response = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProgressBar progressBar;
            TextView textView;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.y(true);
            ScoringDialog scoringDialog = this.this$0;
            km2 km2Var = (km2) scoringDialog.c;
            if (km2Var != null && (textView = km2Var.E) != null) {
                Context context = scoringDialog.getContext();
                textView.setText(context != null ? context.getString(R.string.rate_popup_not_five_stars_button) : null);
            }
            km2 km2Var2 = (km2) this.this$0.c;
            if (km2Var2 != null && (progressBar = km2Var2.w) != null) {
                progressBar.setVisibility(8);
            }
            if (!this.$response.isResponceOk()) {
                rea.j(this.$response.msg);
            } else if (this.this$0.A() == 4) {
                int jump_type = this.$response.data.getJump_type();
                ScoringDialog scoringDialog2 = this.this$0;
                if (jump_type == 1) {
                    scoringDialog2.m = true;
                    scoringDialog2.dismiss();
                    ScoringDialog scoringDialog3 = this.this$0;
                    scoringDialog3.z(scoringDialog3.k, "write_a_comment");
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    com.newleaf.app.android.victor.util.g.e0();
                    Activity activityD = os6.a.d();
                    if (activityD != null) {
                        activityD.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + activityD.getPackageName())));
                    }
                } else {
                    scoringDialog2.z(scoringDialog2.l, "sent");
                    Context context2 = this.this$0.getContext();
                    rea.j(context2 != null ? context2.getString(R.string.successfully) : null);
                    this.this$0.dismiss();
                }
            } else {
                ScoringDialog scoringDialog4 = this.this$0;
                scoringDialog4.z(scoringDialog4.l, "sent");
                Context context3 = this.this$0.getContext();
                rea.j(context3 != null ? context3.getString(R.string.successfully) : null);
                this.this$0.dismiss();
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoringDialog$initView$2$2$2(ScoringDialog scoringDialog, Continuation<? super ScoringDialog$initView$2$2$2> continuation) {
        super(2, continuation);
        this.this$0 = scoringDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScoringDialog$initView$2$2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ScoringDialog$initView$2$2$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0086, code lost:
    
        if (defpackage.ki1.S(r4, r5, r7) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r7.L$1
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            java.lang.Object r7 = r7.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.b.b(r8)
            goto L89
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L21:
            java.lang.Object r1 = r7.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.b.b(r8)
            goto L67
        L29:
            kotlin.b.b(r8)
            com.newleaf.app.android.victor.dialog.ScoringDialog r8 = r7.this$0
            w7b r8 = r8.c
            km2 r8 = (defpackage.km2) r8
            if (r8 == 0) goto L3d
            android.widget.EditText r8 = r8.r
            if (r8 == 0) goto L3d
            android.text.Editable r8 = r8.getText()
            goto L3e
        L3d:
            r8 = r2
        L3e:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.CharSequence r8 = kotlin.text.StringsKt.x0(r8)
            java.lang.String r1 = r8.toString()
            java.lang.Class<n3b> r8 = defpackage.n3b.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            n3b r8 = (defpackage.n3b) r8
            com.newleaf.app.android.victor.dialog.ScoringDialog r5 = r7.this$0
            int r5 = r5.A()
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r6
            r7.label = r4
            java.lang.Object r8 = r8.D(r5, r1, r7)
            if (r8 != r0) goto L67
            goto L88
        L67:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2$2 r5 = new com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2$2
            com.newleaf.app.android.victor.dialog.ScoringDialog r6 = r7.this$0
            r5.<init>(r6, r8, r2)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$0 = r1
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r4, r5, r7)
            if (r7 != r0) goto L89
        L88:
            return r0
        L89:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.ScoringDialog$initView$2$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
