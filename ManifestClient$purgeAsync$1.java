package com.newleaf.app.android.victor.cmsrn.manifest;

import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestClient$purgeAsync$1", f = "ManifestClient.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class ManifestClient$purgeAsync$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    final /* synthetic */ Set<String> $versions;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManifestClient$purgeAsync$1(String str, String str2, Set<String> set, Continuation<? super ManifestClient$purgeAsync$1> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
        this.$versions = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestClient$purgeAsync$1(this.$biz, this.$entry, this.$versions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ManifestClient$purgeAsync$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            i iVar = i.a;
            String str = this.$biz;
            String str2 = this.$entry;
            Set<String> set = this.$versions;
            this.label = 1;
            if (i.k(str, str2, set, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
