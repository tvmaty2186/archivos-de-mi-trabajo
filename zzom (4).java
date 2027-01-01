package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Hex;
import com.mbridge.msdk.MBridgeConstans;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzom {
    private static final Object zzf = new Object();
    private final Context zza;
    private final SharedPreferences zzb;
    private final String zzc;
    private final zznv zzd;
    private boolean zze;

    public zzom(@NonNull Context context, @NonNull int i2, @NonNull zznv zznvVar, boolean z) {
        this.zze = false;
        this.zza = context;
        this.zzc = Integer.toString(i2 - 1);
        this.zzb = context.getSharedPreferences("pcvmspf", 0);
        this.zzd = zznvVar;
        this.zze = z;
    }

    private final File zze(@NonNull String str) {
        return new File(new File(this.zza.getDir("pccache", 0), this.zzc), str);
    }

    private final String zzf() {
        return "FBAMTD".concat(String.valueOf(this.zzc));
    }

    private final String zzg() {
        return "LATMTD".concat(String.valueOf(this.zzc));
    }

    private static String zzh(@NonNull zzko zzkoVar) {
        zzkp zzkpVarZzh = zzkq.zzh();
        zzkpVarZzh.zza(zzkoVar.zza().zza());
        zzkpVarZzh.zzb(zzkoVar.zza().zzb());
        zzkpVarZzh.zzd(zzkoVar.zza().zzd());
        zzkpVarZzh.zze(zzkoVar.zza().zze());
        zzkpVarZzh.zzc(zzkoVar.zza().zzc());
        return Hex.bytesToStringLowercase(((zzkq) zzkpVarZzh.zzal()).zzaq());
    }

    private final void zzi(int i2, long j) {
        this.zzd.zza(i2, j);
    }

    private final void zzj(int i2, long j, String str) {
        this.zzd.zzb(i2, j, str);
    }

    @Nullable
    private final zzkq zzk(int i2) {
        SharedPreferences sharedPreferences = this.zzb;
        String string = i2 == 1 ? sharedPreferences.getString(zzg(), null) : sharedPreferences.getString(zzf(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrStringToBytes = Hex.stringToBytes(string);
            zzabt zzabtVar = zzabt.zzb;
            return zzkq.zzg(zzabt.zzn(bArrStringToBytes, 0, bArrStringToBytes.length), this.zze ? zzace.zza() : zzace.zzb());
        } catch (zzadd unused) {
            return null;
        } catch (NullPointerException unused2) {
            zzi(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            zzi(2032, jCurrentTimeMillis);
            return null;
        }
    }

    public final boolean zza(@NonNull zzko zzkoVar, @Nullable zzol zzolVar) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zzf) {
            try {
                zzkq zzkqVarZzk = zzk(1);
                String strZza = zzkoVar.zza().zza();
                if (zzkqVarZzk != null && zzkqVarZzk.zza().equals(strZza)) {
                    zzi(4014, jCurrentTimeMillis);
                    return false;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File fileZze = zze(strZza);
                if (fileZze.exists()) {
                    String str = true != fileZze.isDirectory() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1";
                    String str2 = true != fileZze.isFile() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1";
                    z = false;
                    StringBuilder sb = new StringBuilder(7);
                    sb.append("d:");
                    sb.append(str);
                    sb.append(",f:");
                    sb.append(str2);
                    zzj(4023, jCurrentTimeMillis2, sb.toString());
                    zzi(4015, jCurrentTimeMillis2);
                } else {
                    z = false;
                    if (!fileZze.mkdirs()) {
                        zzj(4024, jCurrentTimeMillis2, "cw:".concat(true != fileZze.canWrite() ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1"));
                        zzi(4015, jCurrentTimeMillis2);
                        return false;
                    }
                }
                File fileZze2 = zze(strZza);
                File file = new File(fileZze2, "pcam.jar");
                File file2 = new File(fileZze2, "pcbc");
                if (!zzog.zzb(file, zzkoVar.zzb().zzq())) {
                    zzi(4016, jCurrentTimeMillis);
                    return z;
                }
                if (!zzog.zzb(file2, zzkoVar.zzc().zzq())) {
                    zzi(4017, jCurrentTimeMillis);
                    return z;
                }
                if (zzolVar != null && !zzolVar.zza(file)) {
                    zzi(4018, jCurrentTimeMillis);
                    zzog.zze(fileZze2);
                    return z;
                }
                String strZzh = zzh(zzkoVar);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                SharedPreferences sharedPreferences = this.zzb;
                String string = sharedPreferences.getString(zzg(), null);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(zzg(), strZzh);
                if (string != null) {
                    editorEdit.putString(zzf(), string);
                }
                if (!editorEdit.commit()) {
                    zzi(4019, jCurrentTimeMillis3);
                    return z;
                }
                HashSet hashSet = new HashSet();
                zzkq zzkqVarZzk2 = zzk(1);
                if (zzkqVarZzk2 != null) {
                    hashSet.add(zzkqVarZzk2.zza());
                }
                zzkq zzkqVarZzk3 = zzk(2);
                if (zzkqVarZzk3 != null) {
                    hashSet.add(zzkqVarZzk3.zza());
                }
                boolean z2 = z;
                File[] fileArrListFiles = new File(this.zza.getDir("pccache", z2 ? 1 : 0), this.zzc).listFiles();
                int length = fileArrListFiles.length;
                for (int i2 = z2 ? 1 : 0; i2 < length; i2++) {
                    File file3 = fileArrListFiles[i2];
                    if (!hashSet.contains(file3.getName())) {
                        zzog.zze(file3);
                    }
                }
                zzi(5014, jCurrentTimeMillis);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzb(@NonNull zzko zzkoVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zzf) {
            try {
                if (!zzog.zzb(new File(zze(zzkoVar.zza().zza()), "pcbc"), zzkoVar.zzc().zzq())) {
                    zzi(4020, jCurrentTimeMillis);
                    return false;
                }
                String strZzh = zzh(zzkoVar);
                SharedPreferences.Editor editorEdit = this.zzb.edit();
                editorEdit.putString(zzg(), strZzh);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    zzi(5015, jCurrentTimeMillis);
                } else {
                    zzi(4021, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final zzoe zzc(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zzf) {
            try {
                zzkq zzkqVarZzk = zzk(1);
                if (zzkqVarZzk == null) {
                    zzi(4022, jCurrentTimeMillis);
                    return null;
                }
                File fileZze = zze(zzkqVarZzk.zza());
                File file = new File(fileZze, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileZze, "pcam");
                }
                File file2 = new File(fileZze, "pcbc");
                File file3 = new File(fileZze, "pcopt");
                zzi(5016, jCurrentTimeMillis);
                return new zzoe(zzkqVarZzk, file, file2, file3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean zzd(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zzf) {
            try {
                zzkq zzkqVarZzk = zzk(1);
                if (zzkqVarZzk == null) {
                    zzi(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileZze = zze(zzkqVarZzk.zza());
                if (!new File(fileZze, "pcam.jar").exists()) {
                    zzi(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileZze, "pcbc").exists()) {
                    zzi(5019, jCurrentTimeMillis);
                    return true;
                }
                zzi(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
