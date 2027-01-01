package com.newleaf.app.android.victor.cmsrn.manifest;

import com.newleaf.app.android.victor.cmsrn.bundle.i;
import defpackage.au0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n39;
import defpackage.ws1;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.manifest.ManifestClient$purgeAllAsync$1", f = "ManifestClient.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {171}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "name", "versions", "biz", "e", "$i$f$forEach", "$i$a$-forEach-ManifestClient$purgeAllAsync$1$1"}, nl = {172}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 2)
final class ManifestClient$purgeAllAsync$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Set<String>> $toDelete;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ManifestClient$purgeAllAsync$1(Map<String, ? extends Set<String>> map, Continuation<? super ManifestClient$purgeAllAsync$1> continuation) {
        super(2, continuation);
        this.$toDelete = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManifestClient$purgeAllAsync$1(this.$toDelete, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ManifestClient$purgeAllAsync$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<String, Set<String>> map;
        Iterator<Map.Entry<String, Set<String>>> it;
        int i2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            Map<String, Set<String>> map2 = this.$toDelete;
            map = map2;
            it = map2.entrySet().iterator();
            i2 = 0;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            it = (Iterator) this.L$1;
            map = (Map) this.L$0;
            kotlin.b.b(obj);
        }
        while (it.hasNext()) {
            Map.Entry<String, Set<String>> next = it.next();
            String key = next.getKey();
            Set<String> value = next.getValue();
            Regex regex = au0.d;
            Pair pairZ = n39.z(key);
            if (pairZ != null) {
                String str = (String) pairZ.component1();
                String str2 = (String) pairZ.component2();
                i iVar = i.a;
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.L$1 = it;
                this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                this.L$3 = SpillingKt.nullOutSpilledVariable(key);
                this.L$4 = SpillingKt.nullOutSpilledVariable(value);
                this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                this.L$6 = SpillingKt.nullOutSpilledVariable(str2);
                this.I$0 = i2;
                this.I$1 = 0;
                this.label = 1;
                if (i.k(str, str2, value, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.a;
    }
}
