package com.fingerprintjs.android.fingerprint;

import android.util.Log;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.sa2;
import defpackage.z23;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke", "com/fingerprintjs/android/fingerprint/Fingerprinter$runFingerprinterImplOnAnotherThread$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1 $listener$inlined;
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ StabilityLevel $stabilityLevel$inlined;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$1(a aVar, Function1 function1, Function1 function2, StabilityLevel stabilityLevel) {
        super(0);
        this.this$0 = aVar;
        this.$onSuccess = function1;
        this.$listener$inlined = function2;
        this.$stabilityLevel$inlined = stabilityLevel;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m426invoke() {
        Object objA = a.a(this.this$0);
        if (Result.m813isSuccessimpl(objA)) {
            StabilityLevel stabilityLevel = this.$stabilityLevel$inlined;
            ((c) objA).getClass();
            stabilityLevel.getClass();
            zg0.p("Failed requirement.");
            return;
        }
        Object objU = sa2.u(Result.m806constructorimpl(objA));
        Function1 function1 = this.$onSuccess;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objU);
        if (thM809exceptionOrNullimpl == null) {
            function1.invoke(objU);
        } else {
            this.$listener$inlined.invoke(z23.a);
            Log.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thM809exceptionOrNullimpl);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m426invoke();
        return Unit.a;
    }
}
