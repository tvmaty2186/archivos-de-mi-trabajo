package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import defpackage.wy4;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewg implements zzfdv {
    private final zzfdv zza;
    private final zzfmj zzb;
    private final Context zzc;
    private final zzcgh zzd;

    public zzewg(zzeyj zzeyjVar, zzfmj zzfmjVar, Context context, zzcgh zzcghVar) {
        this.zza = zzeyjVar;
        this.zzb = zzfmjVar;
        this.zzc = context;
        this.zzd = zzcghVar;
    }

    private static final int zzd(WindowInsets windowInsets, int i2) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i2);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    private static final int zze(int i2, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) Math.ceil(i2 / f);
    }

    private static final wy4 zzf(wy4 wy4Var, float f) {
        return f == 0.0f ? wy4.e : wy4.b((int) Math.ceil(wy4Var.a / f), (int) Math.ceil(wy4Var.b / f), (int) Math.ceil(wy4Var.c / f), (int) Math.ceil(wy4Var.d / f));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zzk(this.zza.zza(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzewf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((zzfee) obj);
            }
        }, zzcgv.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 7;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v7 com.google.android.gms.internal.ads.zzewh, still in use, count: 5, list:
          (r9v7 com.google.android.gms.internal.ads.zzewh) from 0x02fe: MOVE (r25v0 com.google.android.gms.internal.ads.zzewh) = (r9v7 com.google.android.gms.internal.ads.zzewh) (LINE:767)
          (r9v7 com.google.android.gms.internal.ads.zzewh) from 0x022a: MOVE (r25v3 com.google.android.gms.internal.ads.zzewh) = (r9v7 com.google.android.gms.internal.ads.zzewh) (LINE:555)
          (r9v7 com.google.android.gms.internal.ads.zzewh) from 0x02c6: MOVE (r25v6 com.google.android.gms.internal.ads.zzewh) = (r9v7 com.google.android.gms.internal.ads.zzewh) (LINE:711)
          (r9v7 com.google.android.gms.internal.ads.zzewh) from 0x0285: MOVE (r25v7 com.google.android.gms.internal.ads.zzewh) = (r9v7 com.google.android.gms.internal.ads.zzewh) (LINE:646)
          (r9v7 com.google.android.gms.internal.ads.zzewh) from 0x0190: MOVE (r25v8 com.google.android.gms.internal.ads.zzewh) = (r9v7 com.google.android.gms.internal.ads.zzewh) (LINE:401)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:468)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final com.google.android.gms.internal.ads.zzewh zzc(com.google.android.gms.internal.ads.zzfee r29) {
        /*
            Method dump skipped, instruction units count: 1002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzewg.zzc(com.google.android.gms.internal.ads.zzfee):com.google.android.gms.internal.ads.zzewh");
    }
}
