package com.newleaf.app.android.victor.cmsrn.manifest;

import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zt0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestFetch;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestFetch;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.NetworkManifestSource$fetchAll$2", f = "NetworkManifestSource.kt", i = {0}, l = {46}, m = "invokeSuspend", n = {"installed"}, nl = {-1}, s = {"L$0"}, v = 2)
final class NetworkManifestSource$fetchAll$2 extends SuspendLambda implements Function2<ws1, Continuation<? super ManifestFetch>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkManifestSource$fetchAll$2(d dVar, Continuation<? super NetworkManifestSource$fetchAll$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkManifestSource$fetchAll$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super ManifestFetch> continuation) {
        return ((NetworkManifestSource$fetchAll$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            return obj;
        }
        kotlin.b.b(obj);
        i iVar = i.a;
        i.s();
        ArrayList arrayListP = dd1.p(i.c.values());
        ArrayList arrayList = new ArrayList(dd1.o(arrayListP, 10));
        int size = arrayListP.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayListP.get(i3);
            i3++;
            zt0 zt0Var = (zt0) obj2;
            arrayList.add(new a.C0371a(zt0Var.getName(), zt0Var.getVersion()));
        }
        d dVar = this.this$0;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
        this.label = 1;
        Object objA = d.a(dVar, emptyList, arrayList, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
