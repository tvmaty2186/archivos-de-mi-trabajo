package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ry6;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2", f = "NegativeFeedBackTipsManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2}, l = {103, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {"$this$ioLaunch", "latch", "jsonResult", "imageResultsArray", "$this$ioLaunch", "latch", "jsonResult", "imageResultsArray", "finalImageResults", "finalJsonPath", "$this$ioLaunch", "e"}, nl = {104, 135, 141}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1"}, v = 2)
final class NegativeFeedBackTipsManager$prepareResources$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<String> $imageUrls;
    final /* synthetic */ String $lottieJsonUrl;
    final /* synthetic */ ry6 $onReady;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2$3", f = "NegativeFeedBackTipsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $finalImageResults;
        final /* synthetic */ String $finalJsonPath;
        final /* synthetic */ List<String> $imageUrls;
        final /* synthetic */ ry6 $onReady;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(List<String> list, String str, ry6 ry6Var, List<String> list2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$finalImageResults = list;
            this.$finalJsonPath = str;
            this.$onReady = ry6Var;
            this.$imageUrls = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$finalImageResults, this.$finalJsonPath, this.$onReady, this.$imageUrls, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$finalImageResults.isEmpty() || this.$finalJsonPath.length() == 0) {
                this.$onReady.onError("图片或 JSON 地址为空");
                return Unit.a;
            }
            int size = this.$finalImageResults.size();
            int size2 = this.$imageUrls.size();
            ry6 ry6Var = this.$onReady;
            if (size != size2) {
                ry6Var.onError("图片没有下载完");
                return Unit.a;
            }
            ry6Var.k(this.$finalJsonPath, this.$finalImageResults);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2$4", f = "NegativeFeedBackTipsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $e;
        final /* synthetic */ ry6 $onReady;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ry6 ry6Var, Exception exc, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$onReady = ry6Var;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$onReady, this.$e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.$onReady.onError(this.$e.getMessage());
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NegativeFeedBackTipsManager$prepareResources$2(List<String> list, Context context, String str, ry6 ry6Var, Continuation<? super NegativeFeedBackTipsManager$prepareResources$2> continuation) {
        super(2, continuation);
        this.$imageUrls = list;
        this.$context = context;
        this.$lottieJsonUrl = str;
        this.$onReady = ry6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NegativeFeedBackTipsManager$prepareResources$2 negativeFeedBackTipsManager$prepareResources$2 = new NegativeFeedBackTipsManager$prepareResources$2(this.$imageUrls, this.$context, this.$lottieJsonUrl, this.$onReady, continuation);
        negativeFeedBackTipsManager$prepareResources$2.L$0 = obj;
        return negativeFeedBackTipsManager$prepareResources$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NegativeFeedBackTipsManager$prepareResources$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x019e, code lost:
    
        if (defpackage.ki1.S(r4, r5, r20) == r3) goto L62;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.NegativeFeedBackTipsManager$prepareResources$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
