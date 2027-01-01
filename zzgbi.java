package com.google.android.gms.internal.ads;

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
/* JADX INFO: loaded from: classes6.dex */
public final class zzgbi {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzbet zzd;

    public zzgbi(@NonNull Context context, zzbet zzbetVar) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzgbj.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = zzbetVar;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd.zza()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        int iZza = this.zzd.zza();
        return jl5.j(new StringBuilder(String.valueOf(iZza).length() + 6), "FBAMTD", iZza);
    }

    private final String zzf() {
        int iZza = this.zzd.zza();
        return jl5.j(new StringBuilder(String.valueOf(iZza).length() + 6), "LATMTD", iZza);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    public final boolean zza(@NonNull zzbev zzbevVar, @Nullable zzgbo zzgboVar) {
        boolean z;
        String strZza = zzbevVar.zza().zza();
        byte[] bArrZzA = zzbevVar.zzb().zzA();
        byte[] bArrZzA2 = zzbevVar.zzc().zzA();
        if (!TextUtils.isEmpty(strZza) && bArrZzA2.length != 0) {
            File file = this.zza;
            zzgbj.zze(file);
            file.mkdirs();
            zzgbj.zzc(strZza, file).mkdirs();
            File fileZza = zzgbj.zza(strZza, "pcam.jar", file);
            if ((bArrZzA.length <= 0 || zzgbj.zzb(fileZza, bArrZzA)) && zzgbj.zzb(zzgbj.zza(strZza, "pcbc", file), bArrZzA2)) {
                File fileZza2 = zzgbj.zza(zzbevVar.zza().zza(), "pcam.jar", file);
                if (fileZza2.exists() && zzgboVar != null && !zzgboVar.zza(fileZza2)) {
                    return false;
                }
                String strZza2 = zzbevVar.zza().zza();
                if (TextUtils.isEmpty(strZza2)) {
                    z = false;
                } else {
                    File fileZza3 = zzgbj.zza(strZza2, "pcam.jar", file);
                    File fileZza4 = zzgbj.zza(strZza2, "pcbc", file);
                    File fileZza5 = zzgbj.zza(strZza2, "pcam.jar", zzd());
                    File fileZza6 = zzgbj.zza(strZza2, "pcbc", zzd());
                    if ((!fileZza3.exists() || fileZza3.renameTo(fileZza5)) && fileZza4.exists() && fileZza4.renameTo(fileZza6)) {
                        zzbfb zzbfbVarZzi = zzbfc.zzi();
                        zzbfbVarZzi.zza(zzbevVar.zza().zza());
                        zzbfbVarZzi.zzb(zzbevVar.zza().zzb());
                        zzbfbVarZzi.zzd(zzbevVar.zza().zzd());
                        zzbfbVarZzi.zze(zzbevVar.zza().zze());
                        zzbfbVarZzi.zzc(zzbevVar.zza().zzc());
                        zzbfc zzbfcVar = (zzbfc) zzbfbVarZzi.zzbu();
                        zzbfc zzbfcVarZzc = zzc(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzbfcVarZzc != null && !zzbfcVar.zza().equals(zzbfcVarZzc.zza())) {
                            editorEdit.putString(zze(), Hex.bytesToStringLowercase(zzbfcVarZzc.zzaN()));
                        }
                        editorEdit.putString(zzf(), Hex.bytesToStringLowercase(zzbfcVar.zzaN()));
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
                zzbfc zzbfcVarZzc2 = zzc(1);
                if (zzbfcVarZzc2 != null) {
                    hashSet.add(zzbfcVarZzc2.zza());
                }
                zzbfc zzbfcVarZzc3 = zzc(2);
                if (zzbfcVarZzc3 != null) {
                    hashSet.add(zzbfcVarZzc3.zza());
                }
                for (File file2 : zzd().listFiles()) {
                    String name = file2.getName();
                    if (!hashSet.contains(name)) {
                        zzgbj.zze(zzgbj.zzc(name, zzd()));
                    }
                }
                return z;
            }
        }
        return false;
    }

    @Nullable
    public final zzgbh zzb(int i2) {
        zzbfc zzbfcVarZzc = zzc(1);
        if (zzbfcVarZzc == null) {
            return null;
        }
        String strZza = zzbfcVarZzc.zza();
        File fileZza = zzgbj.zza(strZza, "pcam.jar", zzd());
        if (!fileZza.exists()) {
            fileZza = zzgbj.zza(strZza, "pcam", zzd());
        }
        return new zzgbh(zzbfcVarZzc, fileZza, zzgbj.zza(strZza, "pcbc", zzd()), zzgbj.zza(strZza, "pcopt", zzd()));
    }

    @Nullable
    public final zzbfc zzc(int i2) {
        SharedPreferences sharedPreferences = this.zzc;
        String string = i2 == 1 ? sharedPreferences.getString(zzf(), null) : sharedPreferences.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzifx zzifxVar = zzifx.zza;
            zzbfc zzbfcVarZzg = zzbfc.zzg(zzifx.zzt(bArrStringToBytes, 0, bArrStringToBytes.length));
            String strZza = zzbfcVarZzg.zza();
            File fileZza = zzgbj.zza(strZza, "pcam.jar", zzd());
            if (!fileZza.exists()) {
                fileZza = zzgbj.zza(strZza, "pcam", zzd());
            }
            File fileZza2 = zzgbj.zza(strZza, "pcbc", zzd());
            if (fileZza.exists() && fileZza2.exists()) {
                return zzbfcVarZzg;
            }
            return null;
        } catch (zzihu unused) {
        }
    }
}
