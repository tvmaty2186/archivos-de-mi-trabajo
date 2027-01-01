package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhtl extends zzihc implements zziij {
    private static final zzhtl zzd;
    private int zza;
    private zzhtp zzb;
    private zzhvc zzc;

    static {
        zzhtl zzhtlVar = new zzhtl();
        zzd = zzhtlVar;
        zzihc.zzbv(zzhtl.class, zzhtlVar);
    }

    private zzhtl() {
    }

    public static zzhtl zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhtl) zzihc.zzbU(zzd, zzifxVar, zzigmVar);
    }

    public static zzhtk zzd() {
        return (zzhtk) zzd.zzbn();
    }

    public final zzhtp zza() {
        zzhtp zzhtpVar = this.zzb;
        return zzhtpVar == null ? zzhtp.zzd() : zzhtpVar;
    }

    public final zzhvc zzb() {
        zzhvc zzhvcVar = this.zzc;
        return zzhvcVar == null ? zzhvc.zzg() : zzhvcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhtl();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhtk(bArr);
    }

    public final /* synthetic */ void zze(zzhtp zzhtpVar) {
        Objects.requireNonNull(zzhtpVar);
        this.zzb = zzhtpVar;
        this.zza |= 1;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final /* synthetic */ void zzg(zzhvc zzhvcVar) {
        Objects.requireNonNull(zzhvcVar);
        this.zzc = zzhvcVar;
        this.zza |= 2;
    }
}
