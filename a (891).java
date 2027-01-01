package com.fingerprintjs.android.fingerprint;

import android.util.Log;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import defpackage.cd1;
import defpackage.kh4;
import defpackage.ol4;
import defpackage.px8;
import defpackage.qj9;
import defpackage.sa2;
import defpackage.y02;
import defpackage.z4;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final Function0 a;
    public final Lazy b = kotlin.a.b(new Function0<Result<? extends c>>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$impl$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return Result.m805boximpl(m428invoked1pmJ48());
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-d1pmJ48, reason: not valid java name */
        public final Object m428invoked1pmJ48() {
            a aVar = this.this$0;
            try {
                px8 px8Var = Result.Companion;
                return Result.m806constructorimpl((c) aVar.a.invoke());
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                return y02.h(th);
            }
        }
    });

    public a(Function0 function0) {
        this.a = function0;
    }

    public static final Object a(a aVar) {
        return ((Result) aVar.b.getValue()).getValue();
    }

    public static void b(final a aVar, final Fingerprinter$Version fingerprinter$Version, final StabilityLevel stabilityLevel, final com.newleaf.app.android.victor.util.a aVar2) {
        Object objH;
        final ol4 ol4Var = new ol4(13);
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.fingerprintjs.android.fingerprint.Fingerprinter$getFingerprint$$inlined$runFingerprinterImplOnAnotherThread$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m427invoke() {
                Object objH2;
                Object objA = a.a(this.this$0);
                if (Result.m813isSuccessimpl(objA)) {
                    Fingerprinter$Version fingerprinter$Version2 = fingerprinter$Version;
                    StabilityLevel stabilityLevel2 = stabilityLevel;
                    kh4 kh4Var = ol4Var;
                    com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar3 = ((c) objA).a;
                    fingerprinter$Version2.getClass();
                    stabilityLevel2.getClass();
                    kh4Var.getClass();
                    Fingerprinter$Version.Companion.getClass();
                    if (fingerprinter$Version2.compareTo(Fingerprinter$Version.V_5) < 0) {
                        try {
                            objH2 = Result.m806constructorimpl(((ol4) kh4Var).z(CollectionsKt.U(cd1.i(c.a(kh4Var, com.fingerprintjs.android.fingerprint.tools.a.b(aVar3, fingerprinter$Version2, stabilityLevel2)), c.a(kh4Var, com.fingerprintjs.android.fingerprint.tools.a.d(aVar3, fingerprinter$Version2, stabilityLevel2)), c.a(kh4Var, com.fingerprintjs.android.fingerprint.tools.a.a(aVar3, fingerprinter$Version2, stabilityLevel2)), c.a(kh4Var, com.fingerprintjs.android.fingerprint.tools.a.c(aVar3, fingerprinter$Version2, stabilityLevel2))), "", null, null, null, 62)));
                        } catch (Throwable th) {
                            px8 px8Var = Result.Companion;
                            objH2 = y02.h(th);
                        }
                    } else {
                        List listA = aVar3.a(fingerprinter$Version2, stabilityLevel2);
                        listA.getClass();
                        try {
                            objH2 = Result.m806constructorimpl(c.a(kh4Var, listA));
                        } catch (Throwable th2) {
                            px8 px8Var2 = Result.Companion;
                            objH2 = y02.h(th2);
                        }
                    }
                    objA = Result.m805boximpl(objH2);
                }
                Object objU = sa2.u(Result.m806constructorimpl(objA));
                Function1 function1 = aVar2;
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objU);
                if (thM809exceptionOrNullimpl == null) {
                    function1.invoke(objU);
                } else {
                    aVar2.invoke("");
                    Log.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thM809exceptionOrNullimpl);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m427invoke();
                return Unit.a;
            }
        };
        try {
            px8 px8Var = Result.Companion;
            qj9.a.submit(new z4(function0, 8));
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            aVar2.invoke("");
            Log.e("FingerprintJS", "Unexpected error occurred. Feel free to create an issue on Github repository of the fingerprintjs-android library.", thM809exceptionOrNullimpl);
        }
    }
}
