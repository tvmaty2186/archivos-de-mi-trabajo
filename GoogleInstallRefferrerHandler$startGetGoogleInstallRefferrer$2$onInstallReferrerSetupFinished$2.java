package com.newleaf.app.android.victor.deeplink;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.ReferrerDetails;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2", f = "GoogleInstallRefferrerHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $responseCode;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2(int i2, f fVar, Continuation<? super GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2> continuation) {
        super(2, continuation);
        this.$responseCode = i2;
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2(this.$responseCode, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleInstallRefferrerHandler$startGetGoogleInstallRefferrer$2$onInstallReferrerSetupFinished$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            int i2 = this.$responseCode;
            if (i2 == 0) {
                InstallReferrerClient installReferrerClient = this.this$0.b;
                if (installReferrerClient == null) {
                    Intrinsics.h("referrerClient");
                    throw null;
                }
                ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                installReferrer.getClass();
                String installReferrer2 = installReferrer.getInstallReferrer();
                installReferrer2.getClass();
                f fVar = this.this$0;
                fVar.getClass();
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/sys/decryptReferrer", new GoogleInstallRefferrerHandler$requestData$1(fVar, null), new GoogleInstallRefferrerHandler$requestData$2(installReferrer2, fVar, null));
                installReferrer.getReferrerClickTimestampSeconds();
                installReferrer.getInstallBeginTimestampSeconds();
                this.this$0.getClass();
                f.a(this.this$0, "gp_end", installReferrer2, System.currentTimeMillis() - this.this$0.d, null, 8);
            } else if (i2 == 1) {
                f.a(this.this$0, "error", "responseCode =SERVICE_UNAVAILABLE", System.currentTimeMillis() - this.this$0.d, null, 8);
                this.this$0.getClass();
            } else if (i2 == 2) {
                this.this$0.getClass();
                f.a(this.this$0, "error", "responseCode =FEATURE_NOT_SUPPORTED", System.currentTimeMillis() - this.this$0.d, null, 8);
            }
            InstallReferrerClient installReferrerClient2 = this.this$0.b;
            if (installReferrerClient2 != null) {
                installReferrerClient2.endConnection();
                return Unit.a;
            }
            Intrinsics.h("referrerClient");
            throw null;
        } catch (Exception e) {
            e.printStackTrace();
            f.a(this.this$0, "error", jl5.h("exception = ", e.getMessage()), 0L, null, 8);
            this.this$0.getClass();
        }
    }
}
