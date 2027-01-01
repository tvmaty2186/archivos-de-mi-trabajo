package com.fingerprintjs.android.fingerprint;

import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.lc4;
import defpackage.px8;
import defpackage.sa2;
import defpackage.sh2;
import defpackage.vl;
import defpackage.xc6;
import defpackage.y02;
import defpackage.z23;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "invoke", "com/fingerprintjs/android/fingerprint/Fingerprinter$runFingerprinterImplOnAnotherThread$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class Fingerprinter$getDeviceId$$inlined$runFingerprinterImplOnAnotherThread$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1 $listener$inlined;
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ Fingerprinter$Version $version$inlined;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fingerprinter$getDeviceId$$inlined$runFingerprinterImplOnAnotherThread$2(a aVar, Function1 function1, Function1 function2, Fingerprinter$Version fingerprinter$Version) {
        super(0);
        this.this$0 = aVar;
        this.$onSuccess = function1;
        this.$listener$inlined = function2;
        this.$version$inlined = fingerprinter$Version;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m425invoke() {
        Object objH;
        Object objA = a.a(this.this$0);
        if (Result.m813isSuccessimpl(objA)) {
            Fingerprinter$Version fingerprinter$Version = this.$version$inlined;
            com.fingerprintjs.android.fingerprint.device_id_signals.a aVar = ((c) objA).b;
            fingerprinter$Version.getClass();
            try {
                objH = Result.m806constructorimpl(new sh2(aVar.a(fingerprinter$Version).u(), ((lc4) aVar.d.getValue()).r, ((vl) aVar.e.getValue()).r, ((xc6) aVar.f.getValue()).r));
            } catch (Throwable th) {
                px8 px8Var = Result.Companion;
                objH = y02.h(th);
            }
            objA = Result.m805boximpl(objH);
        }
        Object objU = sa2.u(Result.m806constructorimpl(objA));
        Function1 function1 = this.$onSuccess;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objU);
        if (thM809exceptionOrNullimpl == null) {
            function1.invoke(objU);
        } else {
            this.$listener$inlined.invoke(z23.b);
            Log.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thM809exceptionOrNullimpl);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m425invoke();
        return Unit.a;
    }
}
