package com.newleaf.app.android.victor.cmsrn.manifest;

import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.a56;
import defpackage.au0;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n39;
import defpackage.ws1;
import defpackage.zt0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestFetch;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestFetch;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.NetworkManifestSource$fetch$2", f = "NetworkManifestSource.kt", i = {0, 0}, l = {37}, m = "invokeSuspend", n = {"name", "installed"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
final class NetworkManifestSource$fetch$2 extends SuspendLambda implements Function2<ws1, Continuation<? super ManifestFetch>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkManifestSource$fetch$2(String str, String str2, d dVar, Continuation<? super NetworkManifestSource$fetch$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkManifestSource$fetch$2(this.$biz, this.$entry, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super ManifestFetch> continuation) {
        return ((NetworkManifestSource$fetch$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        a56 a56Var = ManifestEntry.Companion;
        String str = this.$biz;
        String str2 = this.$entry;
        a56Var.getClass();
        str.getClass();
        str2.getClass();
        Regex regex = au0.d;
        String strU = n39.u(str, str2);
        i iVar = i.a;
        List listJ = i.j(this.$biz, this.$entry);
        ArrayList arrayList = new ArrayList(dd1.o(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(new a.C0371a(strU, ((zt0) it.next()).getVersion()));
        }
        d dVar = this.this$0;
        List listB = kotlin.collections.a.b(strU);
        this.L$0 = SpillingKt.nullOutSpilledVariable(strU);
        this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
        this.label = 1;
        Object objA = d.a(dVar, listB, arrayList, this);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
