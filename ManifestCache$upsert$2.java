package com.newleaf.app.android.victor.cmsrn.manifest;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestCache$upsert$2", f = "ManifestCache.kt", i = {0, 0}, l = {188}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {PsExtractor.PRIVATE_STREAM_1}, s = {"L$0", "I$0"}, v = 2)
final class ManifestCache$upsert$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ManifestEntry $entry;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestCache$upsert$2(ManifestEntry manifestEntry, Continuation<? super ManifestCache$upsert$2> continuation) {
        super(2, continuation);
        this.$entry = manifestEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestCache$upsert$2(this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ManifestCache$upsert$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        ManifestEntry manifestEntry;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            String strInvalidCoreReason = this.$entry.invalidCoreReason();
            if (strInvalidCoreReason != null) {
                ManifestEntry manifestEntry2 = this.$entry;
                b bVar = b.a;
                b.d("upsert", kotlin.collections.a.b(new Pair(manifestEntry2, strInvalidCoreReason)));
                return Unit.a;
            }
            kotlinx.coroutines.sync.a aVar = b.d;
            ManifestEntry manifestEntry3 = this.$entry;
            this.L$0 = aVar;
            this.L$1 = manifestEntry3;
            this.I$0 = 0;
            this.label = 1;
            if (aVar.a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
            manifestEntry = manifestEntry3;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            manifestEntry = (ManifestEntry) this.L$1;
            mutex = (Mutex) this.L$0;
            kotlin.b.b(obj);
        }
        try {
            b bVar2 = b.a;
            b.c();
            b.c = kotlin.collections.b.l(b.c, new Pair(manifestEntry.getName(), manifestEntry));
            b.b(b.c);
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }
}
