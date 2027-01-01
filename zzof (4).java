package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Hex;
import defpackage.jl5;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzof {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final int zzd;

    public zzof(@NonNull Context context, int i2) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzog.zzd(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzog.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = i2;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        int i2 = this.zzd - 1;
        return jl5.j(new StringBuilder(String.valueOf(i2).length() + 6), "FBAMTD", i2);
    }

    private final String zzf() {
        int i2 = this.zzd - 1;
        return jl5.j(new StringBuilder(String.valueOf(i2).length() + 6), "LATMTD", i2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    public final boolean zza(@NonNull zzko zzkoVar, @Nullable zzol zzolVar) {
        boolean z;
        String strZza = zzkoVar.zza().zza();
        byte[] bArrZzq = zzkoVar.zzb().zzq();
        byte[] bArrZzq2 = zzkoVar.zzc().zzq();
        if (!TextUtils.isEmpty(strZza) && bArrZzq2 != null && bArrZzq2.length != 0) {
            File file = this.zza;
            zzog.zze(file);
            file.mkdirs();
            zzog.zzc(strZza, file).mkdirs();
            File fileZza = zzog.zza(strZza, "pcam.jar", file);
            if ((bArrZzq == null || bArrZzq.length <= 0 || zzog.zzb(fileZza, bArrZzq)) && zzog.zzb(zzog.zza(strZza, "pcbc", file), bArrZzq2)) {
                File fileZza2 = zzog.zza(zzkoVar.zza().zza(), "pcam.jar", file);
                if (fileZza2.exists() && zzolVar != null && !zzolVar.zza(fileZza2)) {
                    return false;
                }
                String strZza2 = zzkoVar.zza().zza();
                if (TextUtils.isEmpty(strZza2)) {
                    z = false;
                } else {
                    File fileZza3 = zzog.zza(strZza2, "pcam.jar", file);
                    File fileZza4 = zzog.zza(strZza2, "pcbc", file);
                    File fileZza5 = zzog.zza(strZza2, "pcam.jar", zzd());
                    File fileZza6 = zzog.zza(strZza2, "pcbc", zzd());
                    if ((!fileZza3.exists() || fileZza3.renameTo(fileZza5)) && fileZza4.exists() && fileZza4.renameTo(fileZza6)) {
                        zzkp zzkpVarZzh = zzkq.zzh();
                        zzkpVarZzh.zza(zzkoVar.zza().zza());
                        zzkpVarZzh.zzb(zzkoVar.zza().zzb());
                        zzkpVarZzh.zzd(zzkoVar.zza().zzd());
                        zzkpVarZzh.zze(zzkoVar.zza().zze());
                        zzkpVarZzh.zzc(zzkoVar.zza().zzc());
                        zzkq zzkqVar = (zzkq) zzkpVarZzh.zzal();
                        zzkq zzkqVarZzc = zzc(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzkqVarZzc != null && !zzkqVar.zza().equals(zzkqVarZzc.zza())) {
                            editorEdit.putString(zze(), Hex.bytesToStringLowercase(zzkqVarZzc.zzaq()));
                        }
                        editorEdit.putString(zzf(), Hex.bytesToStringLowercase(zzkqVar.zzaq()));
                        if (editorEdit.commit()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                HashSet hashSet = new HashSet();
                zzkq zzkqVarZzc2 = zzc(1);
                if (zzkqVarZzc2 != null) {
                    hashSet.add(zzkqVarZzc2.zza());
                }
                zzkq zzkqVarZzc3 = zzc(2);
                if (zzkqVarZzc3 != null) {
                    hashSet.add(zzkqVarZzc3.zza());
                }
                for (File file2 : zzd().listFiles()) {
                    String name = file2.getName();
                    if (!hashSet.contains(name)) {
                        zzog.zze(zzog.zzc(name, zzd()));
                    }
                }
                return z;
            }
        }
        return false;
    }

    @Nullable
    public final zzoe zzb(int i2) {
        zzkq zzkqVarZzc = zzc(1);
        if (zzkqVarZzc == null) {
            return null;
        }
        String strZza = zzkqVarZzc.zza();
        File fileZza = zzog.zza(strZza, "pcam.jar", zzd());
        if (!fileZza.exists()) {
            fileZza = zzog.zza(strZza, "pcam", zzd());
        }
        return new zzoe(zzkqVarZzc, fileZza, zzog.zza(strZza, "pcbc", zzd()), zzog.zza(strZza, "pcopt", zzd()));
    }

    @Nullable
    public final zzkq zzc(int i2) {
        SharedPreferences sharedPreferences = this.zzc;
        String string = i2 == 1 ? sharedPreferences.getString(zzf(), null) : sharedPreferences.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzabt zzabtVar = zzabt.zzb;
            zzkq zzkqVarZzf = zzkq.zzf(zzabt.zzn(bArrStringToBytes, 0, bArrStringToBytes.length));
            String strZza = zzkqVarZzf.zza();
            File fileZza = zzog.zza(strZza, "pcam.jar", zzd());
            if (!fileZza.exists()) {
                fileZza = zzog.zza(strZza, "pcam", zzd());
            }
            File fileZza2 = zzog.zza(strZza, "pcbc", zzd());
            if (fileZza.exists() && fileZza2.exists()) {
                return zzkqVarZzf;
            }
            return null;
        } catch (zzadd unused) {
        }
    }
}
