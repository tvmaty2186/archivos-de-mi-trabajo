package com.newleaf.app.android.victor.cmsrn.manifest;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.t76;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestCache$replaceAll$2", f = "ManifestCache.kt", i = {0, 0, 0, 1, 1, 1}, l = {203, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"invalid", "$this$withLock_u24default$iv", "$i$f$withLock", "invalid", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {204, 215}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 2)
final class ManifestCache$replaceAll$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ManifestEntry> $entries;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestCache$replaceAll$2(List<ManifestEntry> list, Continuation<? super ManifestCache$replaceAll$2> continuation) {
        super(2, continuation);
        this.$entries = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestCache$replaceAll$2(this.$entries, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ManifestCache$replaceAll$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2 A[Catch: all -> 0x00e1, LOOP:0: B:39:0x00cc->B:41:0x00d2, LOOP_END, TryCatch #0 {all -> 0x00e1, blocks: (B:35:0x00b2, B:38:0x00c3, B:39:0x00cc, B:41:0x00d2, B:44:0x00e3), top: B:49:0x00b2 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        List<ManifestEntry> list;
        Mutex mutex2;
        int iB;
        LinkedHashMap linkedHashMap;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                mutex2 = (Mutex) this.L$1;
                kotlin.b.b(obj);
                try {
                    b bVar = b.a;
                    b.c();
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    mutex2.b(null);
                }
            }
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = (List) this.L$2;
            mutex = (Mutex) this.L$1;
            kotlin.b.b(obj);
            try {
                List<ManifestEntry> list2 = list;
                iB = t76.b(dd1.o(list2, 10));
                if (iB < 16) {
                    iB = 16;
                }
                linkedHashMap = new LinkedHashMap(iB);
                for (Object obj2 : list2) {
                    linkedHashMap.put(((ManifestEntry) obj2).getName(), obj2);
                }
                b bVar2 = b.a;
                b.c = linkedHashMap;
                b.e = true;
                b bVar3 = b.a;
                b.b(linkedHashMap);
                Unit unit2 = Unit.a;
                return Unit.a;
            } finally {
                mutex.b(null);
            }
        }
        kotlin.b.b(obj);
        List<ManifestEntry> list3 = this.$entries;
        ArrayList arrayList = new ArrayList();
        for (ManifestEntry manifestEntry : list3) {
            String strInvalidCoreReason = manifestEntry.invalidCoreReason();
            Pair pair = strInvalidCoreReason != null ? new Pair(manifestEntry, strInvalidCoreReason) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        if (arrayList.isEmpty()) {
            kotlinx.coroutines.sync.a aVar = b.d;
            List<ManifestEntry> list4 = this.$entries;
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$1 = aVar;
            this.L$2 = list4;
            this.I$0 = 0;
            this.label = 2;
            if (aVar.a(this) != coroutine_suspended) {
                mutex = aVar;
                list = list4;
                List<ManifestEntry> list5 = list;
                iB = t76.b(dd1.o(list5, 10));
                if (iB < 16) {
                    iB = 16;
                }
                linkedHashMap = new LinkedHashMap(iB);
                while (r8.hasNext()) {
                    linkedHashMap.put(((ManifestEntry) obj2).getName(), obj2);
                }
                b bVar4 = b.a;
                b.c = linkedHashMap;
                b.e = true;
                b bVar5 = b.a;
                b.b(linkedHashMap);
                Unit unit3 = Unit.a;
                return Unit.a;
            }
        } else {
            b bVar6 = b.a;
            b.d("replaceAll", arrayList);
            kotlinx.coroutines.sync.a aVar2 = b.d;
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$1 = aVar2;
            this.I$0 = 0;
            this.label = 1;
            if (aVar2.a(this) != coroutine_suspended) {
                mutex2 = aVar2;
                b bVar7 = b.a;
                b.c();
                Unit unit4 = Unit.a;
                return Unit.a;
            }
        }
        return coroutine_suspended;
    }
}
