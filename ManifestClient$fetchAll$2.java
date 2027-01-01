package com.newleaf.app.android.victor.cmsrn.manifest;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestClient$fetchAll$2", f = "ManifestClient.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 151, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA, 155}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "start", "$i$a$-runCatching-ManifestClient$fetchAll$2$result$1", "$this$withContext", "result", "fields", "start", "$this$withContext", "result", "fields", "start", "$this$withContext", "result", "fields", "start"}, nl = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 152, 155, 157}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"}, v = 2)
final class ManifestClient$fetchAll$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Pair<String, String>> $localKnown;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestClient$fetchAll$2(List<Pair<String, String>> list, Continuation<? super ManifestClient$fetchAll$2> continuation) {
        super(2, continuation);
        this.$localKnown = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ManifestClient$fetchAll$2 manifestClient$fetchAll$2 = new ManifestClient$fetchAll$2(this.$localKnown, continuation);
        manifestClient$fetchAll$2.L$0 = obj;
        return manifestClient$fetchAll$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ManifestClient$fetchAll$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0163, code lost:
    
        if (r14.d(defpackage.bg9.a("homepage"), r13) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0194, code lost:
    
        if (r13 == r1) goto L62;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.manifest.ManifestClient$fetchAll$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
