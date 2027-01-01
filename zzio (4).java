package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzin;
import com.google.android.gms.internal.measurement.zzio;
import defpackage.x7c;
import defpackage.yz0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzio<MessageType extends zzio<MessageType, BuilderType>, BuilderType extends zzin<MessageType, BuilderType>> implements zzlm {
    protected int zza = 0;

    public int zza(zzme zzmeVar) {
        int iZzcc = zzcc();
        if (iZzcc != -1) {
            return iZzcc;
        }
        int iZza = zzmeVar.zza(this);
        zzc(iZza);
        return iZza;
    }

    public void zzc(int i2) {
        throw new UnsupportedOperationException();
    }

    public int zzcc() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.zzlm
    public final zziy zzcd() {
        try {
            zzjd zzjdVarZzc = zziy.zzc(zzcf());
            zza(zzjdVarZzc.zzb());
            return zzjdVarZzc.zza();
        } catch (IOException e) {
            x7c.o(yz0.h("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public final byte[] zzce() {
        try {
            byte[] bArr = new byte[zzcf()];
            zzjn zzjnVarZzb = zzjn.zzb(bArr);
            zza(zzjnVarZzb);
            zzjnVarZzb.zzb();
            return bArr;
        } catch (IOException e) {
            x7c.o(yz0.h("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzin.zza(iterable, list);
    }
}
