package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$trim$2", f = "BundleStorageManager.kt", i = {1, 1}, l = {235, 686}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {236, 687}, s = {"L$0", "I$1"}, v = 2)
final class BundleStorageManager$trim$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    final /* synthetic */ int $maxVersions;
    final /* synthetic */ String $targetVersion;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$trim$2(String str, String str2, String str3, int i2, Continuation<? super BundleStorageManager$trim$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
        this.$targetVersion = str3;
        this.$maxVersions = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleStorageManager$trim$2(this.$biz, this.$entry, this.$targetVersion, this.$maxVersions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BundleStorageManager$trim$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Mutex mutex;
        String str2;
        String str3;
        int i2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            i iVar = i.a;
            this.label = 1;
            if (i.d(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            kotlin.b.b(obj);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            str3 = (String) this.L$3;
            str2 = (String) this.L$2;
            str = (String) this.L$1;
            mutex = (Mutex) this.L$0;
            kotlin.b.b(obj);
        }
        try {
            i iVar2 = i.a;
            i.b(i2, str, str2, str3);
            i.t();
            Unit unit = Unit.a;
            return Unit.a;
        } finally {
            mutex.b(null);
        }
        i iVar3 = i.a;
        Mutex mutexG = i.g();
        str = this.$biz;
        String str4 = this.$entry;
        String str5 = this.$targetVersion;
        int i4 = this.$maxVersions;
        this.L$0 = mutexG;
        this.L$1 = str;
        this.L$2 = str4;
        this.L$3 = str5;
        this.I$0 = i4;
        this.I$1 = 0;
        this.label = 2;
        if (mutexG.a(this) != coroutine_suspended) {
            mutex = mutexG;
            str2 = str4;
            str3 = str5;
            i2 = i4;
            i iVar4 = i.a;
            i.b(i2, str, str2, str3);
            i.t();
            Unit unit2 = Unit.a;
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
