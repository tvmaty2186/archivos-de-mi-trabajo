package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "retry", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleDownloader$retryDelayer$1", f = "BundleDownloader.kt", i = {0}, l = {144}, m = "invokeSuspend", n = {"retry"}, nl = {-1}, s = {"I$0"}, v = 2)
final class BundleDownloader$retryDelayer$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    /* synthetic */ int I$0;
    int label;

    public BundleDownloader$retryDelayer$1(Continuation<? super BundleDownloader$retryDelayer$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BundleDownloader$retryDelayer$1 bundleDownloader$retryDelayer$1 = new BundleDownloader$retryDelayer$1(continuation);
        bundleDownloader$retryDelayer$1.I$0 = ((Number) obj).intValue();
        return bundleDownloader$retryDelayer$1;
    }

    public final Object invoke(int i2, Continuation<? super Unit> continuation) {
        return ((BundleDownloader$retryDelayer$1) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i2 = this.I$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            c cVar = c.a;
            long j = (1 << (i2 - 1)) * 1000;
            if (j > 4000) {
                j = 4000;
            }
            this.I$0 = i2;
            this.label = 1;
            if (l8c.e(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
    }
}
