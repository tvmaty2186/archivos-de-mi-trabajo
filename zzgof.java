package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.util.Hex;
import defpackage.jl5;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgof {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final zzioz zzd;
    private final zzgsw zze;

    public zzgof(Context context, SharedPreferences sharedPreferences, zzioz zziozVar, zzgsw zzgswVar) {
        this.zzc = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        zzgbj.zzd(dir2, true);
        this.zza = dir2;
        this.zzd = zziozVar;
        this.zze = zzgswVar;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(((zzbet) this.zzd.zzb()).zza()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        int iZza = ((zzbet) this.zzd.zzb()).zza();
        return jl5.j(new StringBuilder(String.valueOf(iZza).length() + 6), "FBAMTD", iZza);
    }

    private final String zzf() {
        int iZza = ((zzbet) this.zzd.zzb()).zza();
        return jl5.j(new StringBuilder(String.valueOf(iZza).length() + 6), "LATMTD", iZza);
    }

    public final boolean zza(zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        boolean z;
        String strZza = zzgilVar.zza().zza();
        if (!TextUtils.isEmpty(strZza) && bArr2.length != 0) {
            File file = this.zza;
            zzgbj.zze(file);
            file.mkdirs();
            File fileZzc = zzgbj.zzc(strZza, file);
            fileZzc.getClass();
            fileZzc.mkdirs();
            File fileZza = zzgbj.zza(strZza, "pcam.jar", file);
            fileZza.getClass();
            if (bArr == null || bArr.length <= 0 || zzgbj.zzb(fileZza, bArr)) {
                File fileZza2 = zzgbj.zza(strZza, "pcbc", file);
                fileZza2.getClass();
                if (zzgbj.zzb(fileZza2, bArr2)) {
                    String strZza2 = zzgilVar.zza().zza();
                    if (TextUtils.isEmpty(strZza2)) {
                        z = false;
                    } else {
                        File fileZza3 = zzgbj.zza(strZza2, "pcam.jar", file);
                        fileZza3.getClass();
                        File fileZza4 = zzgbj.zza(strZza2, "pcbc", file);
                        fileZza4.getClass();
                        File fileZza5 = zzgbj.zza(strZza2, "pcam.jar", zzd());
                        fileZza5.getClass();
                        File fileZza6 = zzgbj.zza(strZza2, "pcbc", zzd());
                        fileZza6.getClass();
                        if (fileZza3.exists() && !fileZza3.renameTo(fileZza5)) {
                            this.zze.zzb(15318);
                        } else if (fileZza4.exists() && fileZza4.renameTo(fileZza6)) {
                            zzgil zzgilVarZzc = zzc(1);
                            SharedPreferences.Editor editorEdit = this.zzc.edit();
                            if (zzgilVarZzc != null && !zzgilVar.zza().zza().equals(zzgilVarZzc.zza().zza())) {
                                editorEdit.putString(zze(), Hex.bytesToStringLowercase(zzgilVarZzc.zzaN()));
                            }
                            editorEdit.putString(zzf(), Hex.bytesToStringLowercase(zzgilVar.zzaN()));
                            if (editorEdit.commit()) {
                                z = true;
                            } else {
                                this.zze.zzb(15320);
                            }
                        } else {
                            this.zze.zzb(15319);
                        }
                        z = false;
                    }
                    HashSet hashSet = new HashSet();
                    zzgil zzgilVarZzc2 = zzc(1);
                    if (zzgilVarZzc2 != null) {
                        hashSet.add(zzgilVarZzc2.zza().zza());
                    }
                    zzgil zzgilVarZzc3 = zzc(2);
                    if (zzgilVarZzc3 != null) {
                        hashSet.add(zzgilVarZzc3.zza().zza());
                    }
                    File[] fileArrListFiles = zzd().listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            if (!hashSet.contains(name)) {
                                File fileZzc2 = zzgbj.zzc(name, zzd());
                                fileZzc2.getClass();
                                zzgbj.zze(fileZzc2);
                            }
                        }
                    }
                    return z;
                }
            }
        }
        this.zze.zzb(15316);
        return false;
    }

    public final zzgbh zzb(int i2) {
        zzgil zzgilVarZzc = zzc(1);
        if (zzgilVarZzc == null) {
            this.zze.zzb(15315);
            return null;
        }
        String strZza = zzgilVarZzc.zza().zza();
        File fileZza = zzgbj.zza(strZza, "pcam.jar", zzd());
        fileZza.getClass();
        if (!fileZza.exists()) {
            fileZza = zzgbj.zza(strZza, "pcam", zzd());
            fileZza.getClass();
        }
        File fileZza2 = zzgbj.zza(strZza, "pcopt", zzd());
        fileZza2.getClass();
        File fileZza3 = zzgbj.zza(strZza, "pcbc", zzd());
        fileZza3.getClass();
        return new zzgbh(zzgilVarZzc.zza(), fileZza, fileZza3, fileZza2);
    }

    public final zzgil zzc(int i2) {
        SharedPreferences sharedPreferences = this.zzc;
        String string = i2 == 1 ? sharedPreferences.getString(zzf(), null) : sharedPreferences.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzifx zzifxVar = zzifx.zza;
            zzgil zzgilVarZze = zzgil.zze(zzifx.zzt(bArrStringToBytes, 0, bArrStringToBytes.length));
            String strZza = zzgilVarZze.zza().zza();
            File fileZza = zzgbj.zza(strZza, "pcam.jar", zzd());
            if (fileZza == null) {
                throw null;
            }
            if (!fileZza.exists() && (fileZza = zzgbj.zza(strZza, "pcam", zzd())) == null) {
                throw null;
            }
            File fileZza2 = zzgbj.zza(strZza, "pcbc", zzd());
            if (fileZza2 == null) {
                throw null;
            }
            if (fileZza.exists() && fileZza2.exists()) {
                return zzgilVarZze;
            }
            return null;
        } catch (zzihu unused) {
            this.zze.zzb(15317);
        }
    }
}
