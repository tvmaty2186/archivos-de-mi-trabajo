package com.google.android.gms.internal.ads;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzazk extends zzihc implements zziij {
    private static final zzazk zzbs;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzH;
    private long zzI;
    private long zzJ;
    private long zzL;
    private zzazm zzO;
    private int zza;
    private zzazf zzaF;
    private zzazd zzaG;
    private long zzaM;
    private long zzaN;
    private long zzaQ;
    private zzayt zzaR;
    private zzayv zzaS;
    private int zzaV;
    private zzazh zzag;
    private zzazj zzai;
    private int zzat;
    private int zzau;
    private int zzav;
    private int zzaw;
    private zzbac zzax;
    private int zzb;
    private int zzba;
    private zzayr zzbb;
    private boolean zzbc;
    private long zzbd;
    private boolean zzbg;
    private long zzbi;
    private zzbaa zzbj;
    private int zzbq;
    private int zzc;
    private int zzd;
    private long zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;
    private String zze = "";
    private String zzf = "";
    private String zzu = "";
    private String zzE = "";
    private String zzF = "D";
    private String zzG = "";
    private String zzK = "";
    private long zzM = -1;
    private long zzN = -1;
    private long zzP = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private long zzT = -1;
    private long zzU = -1;
    private String zzV = "D";
    private String zzW = "D";
    private long zzX = -1;
    private int zzY = 1000;
    private int zzZ = 1000;
    private long zzaa = -1;
    private long zzab = -1;
    private long zzac = -1;
    private long zzad = -1;
    private long zzae = -1;
    private int zzaf = 1000;
    private zziho zzah = zzihc.zzbN();
    private long zzaj = -1;
    private long zzak = -1;
    private long zzal = -1;
    private long zzam = -1;
    private long zzan = -1;
    private long zzao = -1;
    private long zzap = -1;
    private long zzaq = -1;
    private String zzar = "D";
    private long zzas = -1;
    private long zzay = -1;
    private int zzaz = 1000;
    private int zzaA = 1000;
    private String zzaB = "D";
    private zziho zzaC = zzihc.zzbN();
    private int zzaD = 1000;
    private zziho zzaE = zzihc.zzbN();
    private String zzaH = "";
    private long zzaI = -1;
    private long zzaJ = -1;
    private long zzaK = -1;
    private long zzaL = -1;
    private long zzaO = -1;
    private String zzaP = "";
    private long zzaT = -1;
    private long zzaU = -1;
    private String zzaW = "";
    private String zzaX = "";
    private long zzaY = -1;
    private long zzaZ = -1;
    private String zzbe = "";
    private int zzbf = 2;
    private String zzbh = "";
    private long zzbk = -1;
    private String zzbl = "";
    private zzihk zzbm = zzihc.zzbD();
    private long zzbn = -1;
    private int zzbo = 1000;
    private int zzbp = 1000;
    private String zzbr = "";

    static {
        zzazk zzazkVar = new zzazk();
        zzbs = zzazkVar;
        zzihc.zzbv(zzazk.class, zzazkVar);
    }

    private zzazk() {
    }

    public static zzazk zzk(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzazk) zzihc.zzbW(zzbs, bArr, zzigmVar);
    }

    public static zzayj zzl() {
        return (zzayj) zzbs.zzbn();
    }

    public static zzazk zzm() {
        return zzbs;
    }

    public final /* synthetic */ void zzA(long j) {
        this.zza |= 2097152;
        this.zzD = j;
    }

    public final /* synthetic */ void zzB(String str) {
        Objects.requireNonNull(str);
        this.zza |= 4194304;
        this.zzE = str;
    }

    public final /* synthetic */ void zzC(String str) {
        Objects.requireNonNull(str);
        this.zza |= 16777216;
        this.zzG = str;
    }

    public final /* synthetic */ void zzD(long j) {
        this.zza |= 33554432;
        this.zzH = j;
    }

    public final /* synthetic */ void zzE(long j) {
        this.zza |= 67108864;
        this.zzI = j;
    }

    public final /* synthetic */ void zzF(long j) {
        this.zza |= 134217728;
        this.zzJ = j;
    }

    public final /* synthetic */ void zzG(String str) {
        Objects.requireNonNull(str);
        this.zza |= 268435456;
        this.zzK = str;
    }

    public final /* synthetic */ void zzH(long j) {
        this.zza |= 536870912;
        this.zzL = j;
    }

    public final /* synthetic */ void zzI(long j) {
        this.zza |= 1073741824;
        this.zzM = j;
    }

    public final /* synthetic */ void zzJ(long j) {
        this.zza |= Integer.MIN_VALUE;
        this.zzN = j;
    }

    public final /* synthetic */ void zzK(long j) {
        this.zzb |= 2;
        this.zzP = j;
    }

    public final /* synthetic */ void zzL(long j) {
        this.zzb |= 4;
        this.zzQ = j;
    }

    public final /* synthetic */ void zzM(long j) {
        this.zzb |= 8;
        this.zzR = j;
    }

    public final /* synthetic */ void zzN(long j) {
        this.zzb |= 16;
        this.zzS = j;
    }

    public final /* synthetic */ void zzO(long j) {
        this.zzb |= 32;
        this.zzT = j;
    }

    public final /* synthetic */ void zzP(long j) {
        this.zzb |= 64;
        this.zzU = j;
    }

    public final /* synthetic */ void zzQ(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 128;
        this.zzV = str;
    }

    public final /* synthetic */ void zzR(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 256;
        this.zzW = str;
    }

    public final /* synthetic */ void zzS(zzazv zzazvVar) {
        this.zzY = zzazvVar.zza();
        this.zzb |= 1024;
    }

    public final /* synthetic */ void zzT(zzazv zzazvVar) {
        this.zzZ = zzazvVar.zza();
        this.zzb |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }

    public final /* synthetic */ void zzU(long j) {
        this.zzb |= 4096;
        this.zzaa = j;
    }

    public final /* synthetic */ void zzV(long j) {
        this.zzb |= 8192;
        this.zzab = j;
    }

    public final /* synthetic */ void zzW(long j) {
        this.zzb |= 16384;
        this.zzac = j;
    }

    public final /* synthetic */ void zzX(zzazv zzazvVar) {
        this.zzaf = zzazvVar.zza();
        this.zzb |= 131072;
    }

    public final /* synthetic */ void zzY(zzazh zzazhVar) {
        Objects.requireNonNull(zzazhVar);
        this.zzag = zzazhVar;
        this.zzb |= 262144;
    }

    public final /* synthetic */ void zzZ(zzazh zzazhVar) {
        Objects.requireNonNull(zzazhVar);
        zziho zzihoVar = this.zzah;
        if (!zzihoVar.zza()) {
            this.zzah = zzihc.zzbO(zzihoVar);
        }
        this.zzah.add(zzazhVar);
    }

    public final boolean zza() {
        return (this.zza & 524288) != 0;
    }

    public final /* synthetic */ void zzaa() {
        this.zzah = zzihc.zzbN();
    }

    public final /* synthetic */ void zzab(zzazj zzazjVar) {
        Objects.requireNonNull(zzazjVar);
        this.zzai = zzazjVar;
        this.zzb |= 524288;
    }

    public final /* synthetic */ void zzac(long j) {
        this.zzb |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        this.zzaj = j;
    }

    public final /* synthetic */ void zzad(long j) {
        this.zzb |= 2097152;
        this.zzak = j;
    }

    public final /* synthetic */ void zzae(long j) {
        this.zzb |= 4194304;
        this.zzal = j;
    }

    public final /* synthetic */ void zzaf(long j) {
        this.zzb |= 8388608;
        this.zzam = j;
    }

    public final /* synthetic */ void zzag(long j) {
        this.zzb |= 16777216;
        this.zzan = j;
    }

    public final /* synthetic */ void zzah(long j) {
        this.zzb |= 67108864;
        this.zzap = j;
    }

    public final /* synthetic */ void zzai(long j) {
        this.zzb |= 134217728;
        this.zzaq = j;
    }

    public final /* synthetic */ void zzaj(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 268435456;
        this.zzar = str;
    }

    public final /* synthetic */ void zzak(zzazv zzazvVar) {
        this.zzaz = zzazvVar.zza();
        this.zzc |= 16;
    }

    public final /* synthetic */ void zzal(zzazv zzazvVar) {
        this.zzaA = zzazvVar.zza();
        this.zzc |= 32;
    }

    public final /* synthetic */ void zzam(String str) {
        Objects.requireNonNull(str);
        this.zzc |= 1024;
        this.zzaH = str;
    }

    public final /* synthetic */ void zzan(long j) {
        this.zzc |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        this.zzaI = j;
    }

    public final /* synthetic */ void zzao(long j) {
        this.zzc |= 4096;
        this.zzaJ = j;
    }

    public final /* synthetic */ void zzap(long j) {
        this.zzc |= 8192;
        this.zzaK = j;
    }

    public final /* synthetic */ void zzaq(long j) {
        this.zzc |= 16384;
        this.zzaL = j;
    }

    public final /* synthetic */ void zzar(String str) {
        Objects.requireNonNull(str);
        this.zzc |= 262144;
        this.zzaP = str;
    }

    public final /* synthetic */ void zzas(zzayt zzaytVar) {
        Objects.requireNonNull(zzaytVar);
        this.zzaR = zzaytVar;
        this.zzc |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
    }

    public final /* synthetic */ void zzat(long j) {
        this.zzc |= 8388608;
        this.zzaU = j;
    }

    public final /* synthetic */ void zzau(zzayy zzayyVar) {
        this.zzaV = zzayyVar.zza();
        this.zzc |= 16777216;
    }

    public final /* synthetic */ void zzav(long j) {
        this.zzd |= 32;
        this.zzbi = j;
    }

    public final /* synthetic */ void zzaw(zzbaa zzbaaVar) {
        Objects.requireNonNull(zzbaaVar);
        this.zzbj = zzbaaVar;
        this.zzd |= 64;
    }

    public final /* synthetic */ void zzax(zzazv zzazvVar) {
        this.zzbo = zzazvVar.zza();
        this.zzd |= 1024;
    }

    public final long zzb() {
        return this.zzB;
    }

    public final boolean zzc() {
        return (this.zza & 4194304) != 0;
    }

    public final String zzd() {
        return this.zzE;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            zzihi zzihiVar = zzayn.zza;
            zzihi zzihiVar2 = zzazu.zza;
            return zzihc.zzbx(zzbs, "\u0001r\u0000\u0004\u0001Įr\u0000\u0004\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ`\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈa\u0019ဂe\u001a᠌b\u001bဈ\u0016\u001cဇc\u001dဈ\u0018\u001eဈd\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌AEဉBFဂCGဂ8Hဂ9I᠌DJဂ)Kဈ\u0017L᠌EMဈFN\u001bO᠌GP\u001bQဉHRဈJSဂKTဂLUဂMVဂNWဂOXဂQYဈRZဉT[ဉU\\ဂV]ဂW^᠌X_᠌@`ဉIaဂPbဈYcဈZdဂ[eဂ\\f᠌]gဂShဉ^iဇ_j'kဂil᠌jm᠌kn᠌loဈmÉဉfĭဂgĮဈh", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzbd", "zzC", "zzD", "zzbe", "zzbi", "zzbf", zzihiVar, "zzE", "zzbg", "zzG", "zzbh", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzah", zzazh.class, "zzT", "zzU", "zzV", "zzW", "zzY", zzihiVar2, "zzZ", zzihiVar2, "zzag", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", zzihiVar2, "zzai", "zzaj", "zzak", "zzal", "zzam", "zzap", "zzaq", "zzas", "zzat", zzazt.zza, "zzau", zzazy.zza, "zzar", "zzaw", zzayk.zza, "zzax", "zzay", "zzan", "zzao", "zzaz", zzihiVar2, "zzX", "zzF", "zzaA", zzihiVar2, "zzaB", "zzaC", zzazb.class, "zzaD", zzihiVar2, "zzaE", zzaym.class, "zzaF", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaO", "zzaP", "zzaR", "zzaS", "zzaT", "zzaU", "zzaV", zzayx.zza, "zzav", zzayo.zza, "zzaG", "zzaN", "zzaW", "zzaX", "zzaY", "zzaZ", "zzba", zzayz.zza, "zzaQ", "zzbb", "zzbc", "zzbm", "zzbn", "zzbo", zzihiVar2, "zzbp", zzihiVar2, "zzbq", zzayw.zza, "zzbr", "zzbj", "zzbk", "zzbl"});
        }
        if (iOrdinal == 3) {
            return new zzazk();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzayj(bArr);
    }

    public final boolean zze() {
        return (this.zzb & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0;
    }

    public final long zzg() {
        return this.zzaj;
    }

    public final long zzh() {
        return this.zzan;
    }

    public final boolean zzi() {
        return (this.zzd & 64) != 0;
    }

    public final zzbaa zzj() {
        zzbaa zzbaaVar = this.zzbj;
        return zzbaaVar == null ? zzbaa.zzh() : zzbaaVar;
    }

    public final /* synthetic */ void zzn(String str) {
        Objects.requireNonNull(str);
        this.zza |= 1;
        this.zze = str;
    }

    public final /* synthetic */ void zzo(String str) {
        Objects.requireNonNull(str);
        this.zza |= 2;
        this.zzf = str;
    }

    public final /* synthetic */ void zzp(long j) {
        this.zza |= 4;
        this.zzg = j;
    }

    public final /* synthetic */ void zzq(long j) {
        this.zza |= 16;
        this.zzi = j;
    }

    public final /* synthetic */ void zzr(long j) {
        this.zza |= 32;
        this.zzj = j;
    }

    public final /* synthetic */ void zzs(long j) {
        this.zza |= 1024;
        this.zzo = j;
    }

    public final /* synthetic */ void zzt(long j) {
        this.zza |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        this.zzp = j;
    }

    public final /* synthetic */ void zzu(long j) {
        this.zza |= 8192;
        this.zzv = j;
    }

    public final /* synthetic */ void zzv(long j) {
        this.zza |= 16384;
        this.zzw = j;
    }

    public final /* synthetic */ void zzw(long j) {
        this.zza |= 32768;
        this.zzx = j;
    }

    public final /* synthetic */ void zzx(long j) {
        this.zza |= 65536;
        this.zzy = j;
    }

    public final /* synthetic */ void zzy(long j) {
        this.zza |= 524288;
        this.zzB = j;
    }

    public final /* synthetic */ void zzz(long j) {
        this.zza |= ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
        this.zzC = j;
    }
}
