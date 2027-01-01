package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhdl extends zzhdj {
    public /* synthetic */ zzhdl(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhdj
    public final void zza(zzhdm zzhdmVar, Set set, Set set2) {
        synchronized (zzhdmVar) {
            try {
                if (zzhdmVar.seenExceptionsField == null) {
                    zzhdmVar.seenExceptionsField = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhdj
    public final int zzb(zzhdm zzhdmVar) {
        int i2;
        synchronized (zzhdmVar) {
            i2 = zzhdmVar.remainingField - 1;
            zzhdmVar.remainingField = i2;
        }
        return i2;
    }

    private zzhdl() {
        throw null;
    }
}
