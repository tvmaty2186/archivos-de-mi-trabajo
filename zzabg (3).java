package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.internal.zzabf;
import com.google.ads.interactivemedia.v3.internal.zzabg;
import defpackage.ij6;
import defpackage.x7c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzabg<MessageType extends zzabg<MessageType, BuilderType>, BuilderType extends zzabf<MessageType, BuilderType>> implements zzadx {
    protected int zza = 0;

    @Override // com.google.ads.interactivemedia.v3.internal.zzadx
    public final zzabt zzaO() {
        try {
            int iZzaB = zzaB();
            zzabt zzabtVar = zzabt.zzb;
            byte[] bArr = new byte[iZzaB];
            int i2 = zzabz.zzb;
            zzabx zzabxVar = new zzabx(bArr, 0, iZzaB);
            zzaA(zzabxVar);
            zzabxVar.zzy();
            return new zzabs(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            x7c.o(ij6.q(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public final byte[] zzaq() {
        try {
            int iZzaB = zzaB();
            byte[] bArr = new byte[iZzaB];
            int i2 = zzabz.zzb;
            zzabx zzabxVar = new zzabx(bArr, 0, iZzaB);
            zzaA(zzabxVar);
            zzabxVar.zzy();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            x7c.o(ij6.q(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public int zzar(zzaem zzaemVar) {
        throw null;
    }
}
