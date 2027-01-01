package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.au0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$acquireLeaseForLoad$2", f = "BundleStorageManager.kt", i = {1, 1}, l = {197, 686}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {198, 687}, s = {"L$0", "I$0"}, v = 2)
final class BundleStorageManager$acquireLeaseForLoad$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    final /* synthetic */ au0 $key;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$acquireLeaseForLoad$2(au0 au0Var, Continuation<? super BundleStorageManager$acquireLeaseForLoad$2> continuation) {
        super(2, continuation);
        this.$key = au0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleStorageManager$acquireLeaseForLoad$2(this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((BundleStorageManager$acquireLeaseForLoad$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:17:0x004d, B:26:0x0086, B:20:0x005a, B:22:0x0076, B:25:0x007d), top: B:31:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 A[Catch: all -> 0x007b, TryCatch #0 {all -> 0x007b, blocks: (B:17:0x004d, B:26:0x0086, B:20:0x005a, B:22:0x0076, B:25:0x007d), top: B:31:0x004d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex mutex;
        au0 au0Var;
        File fileA;
        String str;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = false;
        if (i2 == 0) {
            kotlin.b.b(obj);
            i iVar = i.a;
            this.label = 1;
            if (i.d(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            kotlin.b.b(obj);
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            au0Var = (au0) this.L$1;
            mutex = (Mutex) this.L$0;
            kotlin.b.b(obj);
        }
        try {
            fileA = f.a(au0Var);
            str = au0Var.c;
            if (!fileA.exists()) {
                HashMap map = i.f;
                i iVar2 = i.a;
                String strH = i.h(au0Var.b(), str);
                Integer num = (Integer) map.get(i.h(au0Var.b(), str));
                map.put(strH, Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
                z = true;
            }
            return Boxing.boxBoolean(z);
        } finally {
            mutex.b(null);
        }
        i iVar3 = i.a;
        Mutex mutexG = i.g();
        au0 au0Var2 = this.$key;
        this.L$0 = mutexG;
        this.L$1 = au0Var2;
        this.I$0 = 0;
        this.label = 2;
        if (mutexG.a(this) != coroutine_suspended) {
            mutex = mutexG;
            au0Var = au0Var2;
            fileA = f.a(au0Var);
            str = au0Var.c;
            if (!fileA.exists()) {
                HashMap map2 = i.f;
                i iVar4 = i.a;
                String strH2 = i.h(au0Var.b(), str);
                Integer num2 = (Integer) map2.get(i.h(au0Var.b(), str));
                map2.put(strH2, Boxing.boxInt((num2 != null ? num2.intValue() : 0) + 1));
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
        return coroutine_suspended;
    }
}
