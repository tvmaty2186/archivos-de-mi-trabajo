package com.newleaf.app.android.victor.cmsrn.manifest;

import defpackage.au0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.n39;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestClient$get$2", f = "ManifestClient.kt", i = {}, l = {45, 50}, m = "invokeSuspend", n = {}, nl = {46, -1}, s = {}, v = 2)
final class ManifestClient$get$2 extends SuspendLambda implements Function2<ws1, Continuation<? super ManifestEntry>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestClient$get$2(String str, String str2, Continuation<? super ManifestClient$get$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestClient$get$2(this.$biz, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super ManifestEntry> continuation) {
        return ((ManifestClient$get$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Regex regex = au0.d;
            if (n39.u(this.$biz, this.$entry).length() == 0) {
                return null;
            }
            b bVar = b.a;
            String str = this.$biz;
            String str2 = this.$entry;
            this.label = 1;
            pa2 pa2Var = ow2.a;
            obj = ki1.S(u82.b, new ManifestCache$get$2(str, str2, null), this);
            if (obj != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ManifestEntry manifestEntry = (ManifestEntry) obj;
        if (manifestEntry == null) {
            c cVar = c.a;
            String str3 = this.$biz;
            String str4 = this.$entry;
            this.label = 2;
            Object objA = c.a(cVar, str3, str4, null, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
        String str5 = this.$biz;
        String str6 = this.$entry;
        c cVar2 = c.a;
        ManifestEntry.Companion.getClass();
        str5.getClass();
        str6.getClass();
        Regex regex2 = au0.d;
        String strU = n39.u(str5, str6);
        if (!c.c.add(strU)) {
            return manifestEntry;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new ManifestClient$revalidateAsync$1(str5, str6, manifestEntry, strU, null));
        return manifestEntry;
    }
}
