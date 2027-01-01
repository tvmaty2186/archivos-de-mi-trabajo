package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzimy extends zzihc implements zziij {
    private static final zzimy zzQ;
    private zzimu zzA;
    private zzilf zzC;
    private zzikx zzE;
    private int zzG;
    private long zzJ;
    private zzimx zzK;
    private zzily zzL;
    private zzimr zzN;
    private int zza;
    private int zzb;
    private int zzc;
    private zzilb zzg;
    private zzime zzk;
    private boolean zzl;
    private boolean zzo;
    private boolean zzp;
    private zziml zzv;
    private boolean zzw;
    private byte zzP = 2;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private zziho zzh = zzihc.zzbN();
    private zziho zzi = zzihc.zzbN();
    private String zzj = "";
    private zziho zzm = zzihc.zzbN();
    private String zzn = "";
    private zzifx zzu = zzifx.zza;
    private String zzx = "";
    private zziho zzy = zzihc.zzbN();
    private zziho zzz = zzihc.zzbN();
    private zziho zzB = zzihc.zzbN();
    private String zzD = "";
    private zziho zzF = zzihc.zzbN();
    private zziho zzH = zzihc.zzbN();
    private zziho zzI = zzihc.zzbN();
    private String zzM = "";
    private zziho zzO = zzihc.zzbN();

    static {
        zzimy zzimyVar = new zzimy();
        zzQ = zzimyVar;
        zzihc.zzbv(zzimy.class, zzimyVar);
    }

    private zzimy() {
    }

    public static zzikz zzg() {
        return (zzikz) zzQ.zzbn();
    }

    public final String zzc() {
        return this.zzd;
    }

    public final List zzd() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 0) {
            return Byte.valueOf(this.zzP);
        }
        byte[] bArr = null;
        if (iOrdinal == 1) {
            this.zzP = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzQ, "\u0001$\u0000\u0001\u0001%$\u0000\n\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001d᠌\u0014\u001e\u001b\u001f\u001b ဂ\u0015!ဉ\u0016\"ဉ\u0017#ဈ\u0018$ဉ\u0019%\u001b", new Object[]{"zza", "zzd", "zze", "zzf", "zzh", zzimj.class, "zzl", "zzm", "zzn", "zzo", "zzp", "zzb", zzimf.zza, "zzc", zziky.zza, "zzg", "zzj", "zzk", "zzu", "zzi", zzinc.class, "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", zzini.class, "zzC", "zzD", "zzE", "zzF", zzilj.class, "zzG", zzims.zza, "zzH", zzilw.class, "zzI", zzimb.class, "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", zzimo.class});
        }
        if (iOrdinal == 3) {
            return new zzimy();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new zzikz(bArr);
    }

    public final String zze() {
        return this.zzj;
    }

    public final /* synthetic */ void zzh(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4;
        this.zzd = str;
    }

    public final /* synthetic */ void zzi(String str) {
        Objects.requireNonNull(str);
        this.zza |= 8;
        this.zze = str;
    }

    public final /* synthetic */ void zzj(zzilb zzilbVar) {
        Objects.requireNonNull(zzilbVar);
        this.zzg = zzilbVar;
        this.zza |= 32;
    }

    public final /* synthetic */ void zzk(zzimj zzimjVar) {
        Objects.requireNonNull(zzimjVar);
        zziho zzihoVar = this.zzh;
        if (!zzihoVar.zza()) {
            this.zzh = zzihc.zzbO(zzihoVar);
        }
        this.zzh.add(zzimjVar);
    }

    public final /* synthetic */ void zzl(String str) {
        Objects.requireNonNull(str);
        this.zza |= 64;
        this.zzj = str;
    }

    public final /* synthetic */ void zzm() {
        this.zza &= -65;
        this.zzj = zzQ.zzj;
    }

    public final /* synthetic */ void zzn(zzime zzimeVar) {
        Objects.requireNonNull(zzimeVar);
        this.zzk = zzimeVar;
        this.zza |= 128;
    }

    public final /* synthetic */ void zzo(zziml zzimlVar) {
        Objects.requireNonNull(zzimlVar);
        this.zzv = zzimlVar;
        this.zza |= 8192;
    }

    public final /* synthetic */ void zzp(Iterable iterable) {
        zziho zzihoVar = this.zzy;
        if (!zzihoVar.zza()) {
            this.zzy = zzihc.zzbO(zzihoVar);
        }
        zzifg.zzaW(iterable, this.zzy);
    }

    public final /* synthetic */ void zzq(Iterable iterable) {
        zziho zzihoVar = this.zzz;
        if (!zzihoVar.zza()) {
            this.zzz = zzihc.zzbO(zzihoVar);
        }
        zzifg.zzaW(iterable, this.zzz);
    }

    public final /* synthetic */ void zzs(int i2) {
        this.zzb = i2 - 1;
        this.zza |= 1;
    }
}
