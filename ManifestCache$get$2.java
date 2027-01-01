package com.newleaf.app.android.victor.cmsrn.manifest;

import defpackage.a56;
import defpackage.au0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n39;
import defpackage.ws1;
import java.util.Map;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestCache$get$2", f = "ManifestCache.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, nl = {53}, s = {}, v = 2)
final class ManifestCache$get$2 extends SuspendLambda implements Function2<ws1, Continuation<? super ManifestEntry>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestCache$get$2(String str, String str2, Continuation<? super ManifestCache$get$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestCache$get$2(this.$biz, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super ManifestEntry> continuation) {
        return ((ManifestCache$get$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        Map map = b.c;
        a56 a56Var = ManifestEntry.Companion;
        String str = this.$biz;
        String str2 = this.$entry;
        a56Var.getClass();
        str.getClass();
        str2.getClass();
        Regex regex = au0.d;
        return map.get(n39.u(str, str2));
    }
}
