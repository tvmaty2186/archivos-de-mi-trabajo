package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import defpackage.zg0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzapz implements zzaoh {
    private final zzey zza = new zzey();
    private final zzapq zzb = new zzapq();

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i3 + i2);
        zzeyVar.zzh(i2);
        ArrayList arrayList = new ArrayList();
        try {
            int iZzg = zzeyVar.zzg();
            Charset charset = StandardCharsets.UTF_8;
            String strZzN = zzeyVar.zzN(charset);
            if (strZzN == null || !strZzN.startsWith("WEBVTT")) {
                zzeyVar.zzh(iZzg);
                throw zzat.zzb("Expected WEBVTT. Got ".concat(String.valueOf(zzeyVar.zzN(charset))), null);
            }
            while (!TextUtils.isEmpty(zzeyVar.zzN(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                byte b = -1;
                int iZzg2 = 0;
                while (b == -1) {
                    iZzg2 = zzeyVar.zzg();
                    String strZzN2 = zzeyVar.zzN(StandardCharsets.UTF_8);
                    if (strZzN2 == null) {
                        b = 0;
                    } else if ("STYLE".equals(strZzN2)) {
                        b = 2;
                    } else {
                        b = strZzN2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                zzeyVar.zzh(iZzg2);
                if (b == 0) {
                    zzaob.zza(new zzaqc(arrayList2), zzaogVar, zzduVar);
                    return;
                }
                if (b == 1) {
                    while (!TextUtils.isEmpty(zzeyVar.zzN(StandardCharsets.UTF_8))) {
                    }
                } else if (b != 2) {
                    zzaps zzapsVarZza = zzapy.zza(zzeyVar, arrayList);
                    if (zzapsVarZza != null) {
                        arrayList2.add(zzapsVarZza);
                    }
                } else if (!arrayList2.isEmpty()) {
                    zg0.p("A style block was found after the first cue.");
                    return;
                } else {
                    zzeyVar.zzN(StandardCharsets.UTF_8);
                    arrayList.addAll(this.zzb.zza(zzeyVar));
                }
            }
        } catch (zzat e) {
            zg0.t(e);
        }
    }
}
