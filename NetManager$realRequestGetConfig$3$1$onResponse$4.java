package com.cms.ad.sdk.net;

import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import defpackage.ws1;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.net.NetManager$realRequestGetConfig$3$1$onResponse$4", f = "NetManager.kt", i = {3, 4}, l = {382, 383, 389, 441, 450}, m = "invokeSuspend", n = {"sessionConfig", "sessionConfig"}, nl = {383, 384, 390, 445, 451}, s = {"L$0", "L$0"}, v = 2)
public final class NetManager$realRequestGetConfig$3$1$onResponse$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xz0 $continuation;
    final /* synthetic */ AdServiceConfig $data;
    final /* synthetic */ boolean $isRetry;
    final /* synthetic */ String $json;
    final /* synthetic */ int $maxRetries;
    final /* synthetic */ AdServiceConfig $oldServiceConfig;
    final /* synthetic */ AtomicBoolean $resumed;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetManager$realRequestGetConfig$3$1$onResponse$4(AdServiceConfig adServiceConfig, String str, boolean z, AdServiceConfig adServiceConfig2, int i2, AtomicBoolean atomicBoolean, xz0 xz0Var, Continuation<? super NetManager$realRequestGetConfig$3$1$onResponse$4> continuation) {
        super(2, continuation);
        this.$data = adServiceConfig;
        this.$json = str;
        this.$isRetry = z;
        this.$oldServiceConfig = adServiceConfig2;
        this.$maxRetries = i2;
        this.$resumed = atomicBoolean;
        this.$continuation = xz0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetManager$realRequestGetConfig$3$1$onResponse$4(this.$data, this.$json, this.$isRetry, this.$oldServiceConfig, this.$maxRetries, this.$resumed, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NetManager$realRequestGetConfig$3$1$onResponse$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[Catch: all -> 0x0042, TryCatch #2 {all -> 0x0042, blocks: (B:13:0x003e, B:35:0x00ae, B:37:0x00be, B:32:0x00a0), top: B:107:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00be A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #2 {all -> 0x0042, blocks: (B:13:0x003e, B:35:0x00ae, B:37:0x00be, B:32:0x00a0), top: B:107:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0107 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x010d A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:48:0x011f A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0135 A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x017a A[Catch: all -> 0x0112, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x018e A[Catch: all -> 0x0112, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x019a A[Catch: all -> 0x01d5, TryCatch #3 {all -> 0x01d5, blocks: (B:59:0x0190, B:61:0x019a, B:64:0x01d7, B:67:0x01df), top: B:109:0x0105 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01dd A[Catch: all -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0112, blocks: (B:38:0x0103, B:40:0x0107, B:42:0x010d, B:46:0x0117, B:48:0x011f, B:50:0x0125, B:52:0x012b, B:54:0x0135, B:56:0x017a, B:58:0x018e, B:66:0x01dd), top: B:106:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x023b A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #0 {all -> 0x0241, blocks: (B:73:0x0233, B:75:0x023b), top: B:104:0x0233 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x028d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0292  */
    /* JADX WARN: Code duplicated, block: B:92:0x0298  */
    /* JADX WARN: Code duplicated, block: B:93:0x029e  */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02ac, code lost:
    
        if (r2.checkCache(r22) == r5) goto L95;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0135, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x019a, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.net.NetManager$realRequestGetConfig$3$1$onResponse$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
