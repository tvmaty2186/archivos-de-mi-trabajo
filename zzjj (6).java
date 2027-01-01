package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjj extends zzkj {
    private static final zzkk zzh = new zzkk();
    private final zzaa zzi;
    private final Context zzj;
    private final zzgl zzk;

    public zzjj(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, Context context, zzt zztVar, zzaa zzaaVar, zzgl zzglVar) {
        super(zzivVar, "yYlfo3JOLIfvdgBq3U3deu0pC6YiXdEdqGnVULE/KCllAkaO/XSsVQU+sKDN/uG0", "5ZNtOO3srzHnbl5PLlxEIuHlg0l+6HDun864hT7P5ko=", zzadVar, i2, 27);
        this.zzj = context;
        this.zzi = zzaaVar;
        this.zzk = zzglVar;
    }

    private final zzgi zzc() throws IllegalAccessException, InvocationTargetException {
        int iZzb;
        String str;
        if (((Boolean) zzld.zzc().zzc(zzlv.zzq)).booleanValue()) {
            iZzb = ((Integer) zzld.zzc().zzc(zzlv.zzs)).intValue();
        } else {
            iZzb = this.zzi.zzb();
        }
        zzgi zzgiVar = new zzgi((String) this.zze.invoke(null, this.zzj, Boolean.FALSE, ""));
        zzgl zzglVar = this.zzk;
        if (zzglVar == null || zzglVar.zza() == null) {
            str = "E";
        } else {
            try {
                str = (String) zzglVar.zza().get(iZzb, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        zzgiVar.zza = str;
        return zzgiVar;
    }

    private final String zzd() {
        try {
            zziv zzivVar = this.zza;
            if (zzivVar.zzm() != null) {
                zzivVar.zzm().get();
            }
            zzba zzbaVarZzl = zzivVar.zzl();
            if (zzbaVarZzl == null || !zzbaVarZzl.zza()) {
                return null;
            }
            return zzbaVarZzl.zzb();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int i2;
        zzgi zzgiVarZzc;
        zzgi zzgiVar;
        zzkk zzkkVar = zzh;
        Context context = this.zzj;
        AtomicReference atomicReferenceZza = zzkkVar.zza(context.getPackageName());
        synchronized (atomicReferenceZza) {
            try {
                zzgi zzgiVar2 = (zzgi) atomicReferenceZza.get();
                if (zzgiVar2 == null || zziy.zzc(zzgiVar2.zza) || zzgiVar2.zza.equals("E") || zzgiVar2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    if (zziy.zzc(null)) {
                        zziy.zzc(null);
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    if (this.zzk != null) {
                        zzgiVarZzc = zzc();
                    } else {
                        boolean z = false;
                        if (i2 == 3 && !this.zzi.zza()) {
                            z = true;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Boolean bool = (Boolean) zzld.zzc().zzc(zzlv.zze);
                        String strZzb = ((Boolean) zzld.zzc().zzc(zzlv.zzd)).booleanValue() ? zzb() : null;
                        if (bool.booleanValue() && this.zza.zzi() && zziy.zzc(strZzb)) {
                            strZzb = zzd();
                        }
                        zzgi zzgiVar3 = new zzgi((String) this.zze.invoke(null, context, boolValueOf, strZzb));
                        String str = zzgiVar3.zza;
                        if (zziy.zzc(str) || str.equals("E")) {
                            int i3 = i2 - 1;
                            if (i3 == 3) {
                                String strZzd = zzd();
                                if (!zziy.zzc(strZzd)) {
                                    zzgiVar3.zza = strZzd;
                                }
                            } else if (i3 == 4) {
                                throw null;
                            }
                        }
                        zzgiVarZzc = zzgiVar3;
                    }
                    atomicReferenceZza.set(zzgiVarZzc);
                }
                zzgiVar = (zzgi) atomicReferenceZza.get();
            } catch (Throwable th) {
                throw th;
            }
        }
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            if (zzgiVar != null) {
                try {
                    zzadVar.zzo(zzgiVar.zza);
                    zzadVar.zzu(zzgiVar.zzb);
                    zzadVar.zzt(zzgiVar.zzc);
                    zzadVar.zzD(zzgiVar.zzd);
                    zzadVar.zzE(zzgiVar.zze);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final String zzb() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            byte[] bArrZzb = zziy.zzb((String) zzld.zzc().zzc(zzlv.zzf));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrZzb)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zziy.zzb((String) zzld.zzc().zzc(zzlv.zzg)))));
            }
            Context context = this.zzj;
            return zzkm.zza(context, context.getPackageName(), arrayList, this.zza.zzd());
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}
