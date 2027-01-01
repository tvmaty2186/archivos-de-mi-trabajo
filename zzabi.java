package com.google.android.gms.internal.pal;

import com.google.android.gms.internal.pal.zzabh;
import com.google.android.gms.internal.pal.zzabi;
import defpackage.x7c;
import defpackage.yz0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzabi<MessageType extends zzabi<MessageType, BuilderType>, BuilderType extends zzabh<MessageType, BuilderType>> implements zzaef {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.pal.zzaef
    public final zzaby zzaI() {
        try {
            int iZzat = zzat();
            zzaby zzabyVar = zzaby.zzb;
            byte[] bArr = new byte[iZzat];
            zzach zzachVarZzC = zzach.zzC(bArr);
            zzaG(zzachVarZzC);
            zzachVarZzC.zzD();
            return new zzabv(bArr);
        } catch (IOException e) {
            x7c.o(yz0.h("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public int zzap() {
        throw null;
    }

    public void zzar(int i2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.pal.zzaef
    public final byte[] zzas() {
        try {
            byte[] bArr = new byte[zzat()];
            zzach zzachVarZzC = zzach.zzC(bArr);
            zzaG(zzachVarZzC);
            zzachVarZzC.zzD();
            return bArr;
        } catch (IOException e) {
            x7c.o(yz0.h("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }
}
