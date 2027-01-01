package com.newleaf.app.android.victor.cmsrn.manifest;

import com.mbridge.msdk.out.MBSupportMuteAdType;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "<anonymous>", "(Lws1;)Ljava/util/List;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestCache$all$2", f = "ManifestCache.kt", i = {}, l = {MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {}, nl = {95}, s = {}, v = 2)
final class ManifestCache$all$2 extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends ManifestEntry>>, Object> {
    int label;

    public ManifestCache$all$2(Continuation<? super ManifestCache$all$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestCache$all$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super List<ManifestEntry>> continuation) {
        return ((ManifestCache$all$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            b bVar = b.a;
            this.label = 1;
            if (b.a(bVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return CollectionsKt.q0(b.c.values());
    }
}
