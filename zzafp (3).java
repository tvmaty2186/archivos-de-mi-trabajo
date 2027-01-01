package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzafp extends zzacs implements zzady {
    private static final zzafp zzh;
    private int zzf;
    private String zzb = "";
    private String zzd = "";
    private String zze = "";
    private String zzg = "";

    static {
        zzafp zzafpVar = new zzafp();
        zzh = zzafpVar;
        zzacs.zzaD(zzafp.class, zzafpVar);
    }

    private zzafp() {
    }

    public static zzafo zza() {
        return (zzafo) zzh.zzax();
    }

    public final /* synthetic */ void zzb(String str) {
        str.getClass();
        this.zzb = str;
    }

    public final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzd = str;
    }

    public final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zze = str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzh, "\u0004\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0005Ȉ", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzafp();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzafo(bArr);
        }
        if (i3 == 5) {
            return zzh;
        }
        throw null;
    }
}
