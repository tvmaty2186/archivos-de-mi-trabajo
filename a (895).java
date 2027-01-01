package com.fingerprintjs.android.fingerprint.device_id_signals;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.device_id_providers.b;
import com.fingerprintjs.android.fingerprint.device_id_providers.c;
import defpackage.jr0;
import defpackage.lc4;
import defpackage.vl;
import defpackage.xc6;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final b a;
    public final com.fingerprintjs.android.fingerprint.device_id_providers.a b;
    public final c c;
    public final Lazy d = kotlin.a.b(new Function0<lc4>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$gsfIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final lc4 invoke() {
            String strA = this.this$0.a.a();
            if (strA == null) {
                strA = "";
            }
            return new lc4(strA);
        }
    });
    public final Lazy e = kotlin.a.b(new Function0<vl>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$androidIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final vl invoke() {
            return new vl(this.this$0.b.a());
        }
    });
    public final Lazy f = kotlin.a.b(new Function0<xc6>() { // from class: com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignalsProvider$mediaDrmIdSignal$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final xc6 invoke() {
            String strA = this.this$0.c.a();
            if (strA == null) {
                strA = "";
            }
            return new xc6(strA);
        }
    });

    public a(b bVar, com.fingerprintjs.android.fingerprint.device_id_providers.a aVar, c cVar) {
        this.a = bVar;
        this.b = aVar;
        this.c = cVar;
    }

    public final jr0 a(Fingerprinter$Version fingerprinter$Version) {
        jr0 jr0Var;
        fingerprinter$Version.getClass();
        Fingerprinter$Version fingerprinter$Version2 = Fingerprinter$Version.V_1;
        int iCompareTo = fingerprinter$Version.compareTo(Fingerprinter$Version.V_2);
        Lazy lazy = this.e;
        Lazy lazy2 = this.d;
        if (iCompareTo <= 0 && fingerprinter$Version.compareTo(fingerprinter$Version2) >= 0) {
            lc4 lc4Var = (lc4) lazy2.getValue();
            jr0Var = lc4Var.r.length() > 0 ? lc4Var : null;
            return jr0Var != null ? jr0Var : (vl) lazy.getValue();
        }
        lc4 lc4Var2 = (lc4) lazy2.getValue();
        if (lc4Var2.r.length() <= 0) {
            lc4Var2 = null;
        }
        if (lc4Var2 != null) {
            return lc4Var2;
        }
        xc6 xc6Var = (xc6) this.f.getValue();
        jr0Var = xc6Var.r.length() > 0 ? xc6Var : null;
        return jr0Var != null ? jr0Var : (vl) lazy.getValue();
    }
}
