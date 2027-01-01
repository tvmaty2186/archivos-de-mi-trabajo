package com.fingerprintjs.android.fingerprint;

import defpackage.ao3;
import defpackage.kh4;
import defpackage.ol4;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final com.fingerprintjs.android.fingerprint.fingerprinting_signals.a a;
    public final com.fingerprintjs.android.fingerprint.device_id_signals.a b;

    public c(com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar, com.fingerprintjs.android.fingerprint.device_id_signals.a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    public static String a(kh4 kh4Var, List list) {
        return ((ol4) kh4Var).z(CollectionsKt.U(list, "", null, null, new Function1<ao3, CharSequence>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterImpl$hash$joinedString$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull ao3 ao3Var) {
                ao3Var.getClass();
                return ao3Var.a();
            }
        }, 30));
    }
}
