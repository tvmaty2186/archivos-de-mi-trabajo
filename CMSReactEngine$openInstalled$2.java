package com.newleaf.app.android.victor.cmsrn.engine;

import android.os.Bundle;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.au0;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Landroid/view/View;", "<anonymous>", "(Lws1;)Landroid/view/View;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.engine.CMSReactEngine$openInstalled$2", f = "CMSReactEngine.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 143, 161, 172}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-CMSReactEngine$openInstalled$2$2", "$this$withContext", "$this$invokeSuspend_u24lambda_u241", "baseKey", "baseUrl", "$i$a$-runCatching-CMSReactEngine$openInstalled$2$2", "instanceCreateStartedAt", "$this$withContext", "$this$invokeSuspend_u24lambda_u241", "baseKey", "baseUrl", "bizUrl", "tracker", "$i$a$-runCatching-CMSReactEngine$openInstalled$2$2", "instanceCreateStartedAt", "instanceCreateDurationMs", "$this$withContext", "$this$invokeSuspend_u24lambda_u241", "baseKey", "baseUrl", "bizUrl", "$i$a$-runCatching-CMSReactEngine$openInstalled$2$2", "instanceCreateStartedAt", "instanceCreateDurationMs"}, nl = {136, 144, 162, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, s = {"L$0", "L$5", "I$0", "L$0", "L$5", "L$6", "L$7", "I$0", "J$0", "L$0", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "J$1"}, v = 2)
final class CMSReactEngine$openInstalled$2 extends SuspendLambda implements Function2<ws1, Continuation<? super View>, Object> {
    final /* synthetic */ au0 $bizKey;
    final /* synthetic */ String $comp;
    final /* synthetic */ Bundle $initialProps;
    int I$0;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMSReactEngine$openInstalled$2(a aVar, au0 au0Var, String str, Bundle bundle, Continuation<? super CMSReactEngine$openInstalled$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$bizKey = au0Var;
        this.$comp = str;
        this.$initialProps = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CMSReactEngine$openInstalled$2 cMSReactEngine$openInstalled$2 = new CMSReactEngine$openInstalled$2(this.this$0, this.$bizKey, this.$comp, this.$initialProps, continuation);
        cMSReactEngine$openInstalled$2.L$0 = obj;
        return cMSReactEngine$openInstalled$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super View> continuation) {
        return ((CMSReactEngine$openInstalled$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x03bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x03be  */
    /* JADX WARN: Code duplicated, block: B:111:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:120:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:123:0x0404  */
    /* JADX WARN: Code duplicated, block: B:127:0x0431  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fe A[Catch: all -> 0x03aa, TryCatch #5 {all -> 0x03aa, blocks: (B:51:0x01de, B:53:0x01fe, B:54:0x0200, B:36:0x014d, B:40:0x015a, B:42:0x019d, B:44:0x01c3, B:47:0x01d1, B:43:0x01af, B:39:0x0155), top: B:138:0x014d }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0204  */
    /* JADX WARN: Code duplicated, block: B:67:0x025b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0271 A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #4 {all -> 0x0249, blocks: (B:60:0x0221, B:68:0x0265, B:70:0x0271), top: B:136:0x0221 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0301  */
    /* JADX WARN: Code duplicated, block: B:76:0x0303  */
    /* JADX WARN: Code duplicated, block: B:79:0x0317 A[Catch: all -> 0x031c, TRY_LEAVE, TryCatch #6 {all -> 0x031c, blocks: (B:77:0x0313, B:79:0x0317, B:73:0x02ba), top: B:140:0x02ba }] */
    /* JADX WARN: Code duplicated, block: B:83:0x031e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0321  */
    /* JADX WARN: Code duplicated, block: B:90:0x032b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0339 A[Catch: all -> 0x0326, TryCatch #3 {all -> 0x0326, blocks: (B:101:0x03a3, B:86:0x0322, B:98:0x0368, B:91:0x0339, B:92:0x0355, B:95:0x0359, B:96:0x035c), top: B:135:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x035d  */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x03a0, code lost:
    
        if (r0 == r3) goto L100;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x03c2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x0339, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.engine.CMSReactEngine$openInstalled$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
