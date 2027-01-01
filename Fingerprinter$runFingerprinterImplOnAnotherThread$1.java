package com.fingerprintjs.android.fingerprint;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.sa2;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class Fingerprinter$runFingerprinterImplOnAnotherThread$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<c, Result<Object>> $call;
    final /* synthetic */ Function1<Throwable, Unit> $onError;
    final /* synthetic */ Function1<Object, Unit> $onSuccess;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Fingerprinter$runFingerprinterImplOnAnotherThread$1(a aVar, Function1<? super Throwable, Unit> function1, Function1<? super c, ? extends Result<Object>> function2, Function1<Object, Unit> function3) {
        super(0);
        this.this$0 = aVar;
        this.$onError = function1;
        this.$call = function2;
        this.$onSuccess = function3;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m429invoke() {
        Object objA = a.a(this.this$0);
        Function1<c, Result<Object>> function1 = this.$call;
        if (Result.m813isSuccessimpl(objA)) {
            objA = Result.m805boximpl(((Result) function1.invoke((c) objA)).getValue());
        }
        Object objU = sa2.u(Result.m806constructorimpl(objA));
        Function1<Object, Unit> function2 = this.$onSuccess;
        Function1<Throwable, Unit> function3 = this.$onError;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objU);
        if (thM809exceptionOrNullimpl == null) {
            function2.invoke(objU);
        } else {
            function3.invoke(thM809exceptionOrNullimpl);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m429invoke();
        return Unit.a;
    }
}
