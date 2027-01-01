package com.google.android.gms.internal.ads;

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
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdf extends zzbee {
    private static final zzbef zzh = new zzbef();
    private final zzayc zzi;
    private final Context zzj;
    private final zzbal zzk;

    public zzbdf(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, Context context, zzaxv zzaxvVar, zzayc zzaycVar, zzbal zzbalVar) {
        super(zzbcrVar, "5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", zzayjVar, i2, 27);
        this.zzj = context;
        this.zzi = zzaycVar;
        this.zzk = zzbalVar;
    }

    private final zzbai zzc() throws IllegalAccessException, InvocationTargetException {
        String str;
        zzbji zzbjiVar = zzbjr.zzdN;
        int iZzb = (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue() <= 0 || ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue() >= this.zzi.zzb()) ? this.zzi.zzb() : ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).intValue();
        zzbai zzbaiVar = new zzbai((String) this.zze.invoke(null, this.zzj, Boolean.FALSE, ""));
        zzbal zzbalVar = this.zzk;
        if (zzbalVar == null || zzbalVar.zza() == null) {
            str = "E";
        } else {
            try {
                str = (String) zzbalVar.zza().get(iZzb, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        zzbaiVar.zza = str;
        return zzbaiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzbai zzbaiVarZzc;
        zzbai zzbaiVar;
        Context context = this.zzj;
        AtomicReference atomicReferenceZza = zzh.zza(context.getPackageName());
        synchronized (atomicReferenceZza) {
            try {
                zzbai zzbaiVar2 = (zzbai) atomicReferenceZza.get();
                if (zzbaiVar2 == null || zzbcu.zzc(zzbaiVar2.zza) || zzbaiVar2.zza.equals("E") || zzbaiVar2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    if (this.zzk != null) {
                        zzbaiVarZzc = zzc();
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(!this.zzi.zza());
                        Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdy);
                        String strZzb = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdx)).booleanValue() ? zzb() : null;
                        if (bool.booleanValue()) {
                            zzbcr zzbcrVar = this.zza;
                            if (zzbcrVar.zzi() && zzbcu.zzc(strZzb)) {
                                try {
                                    if (zzbcrVar.zzm() != null) {
                                        zzbcrVar.zzm().get();
                                    }
                                    zzazk zzazkVarZzl = zzbcrVar.zzl();
                                    strZzb = (zzazkVarZzl == null || !zzazkVarZzl.zzc()) ? null : zzazkVarZzl.zzd();
                                } catch (InterruptedException | ExecutionException unused) {
                                }
                            }
                        }
                        zzbai zzbaiVar3 = new zzbai((String) this.zze.invoke(null, context, boolValueOf, strZzb));
                        String str = zzbaiVar3.zza;
                        if (!zzbcu.zzc(str)) {
                            str.equals("E");
                        }
                        zzbaiVarZzc = zzbaiVar3;
                    }
                    atomicReferenceZza.set(zzbaiVarZzc);
                }
                zzbaiVar = (zzbai) atomicReferenceZza.get();
            } catch (Throwable th) {
                throw th;
            }
        }
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            if (zzbaiVar != null) {
                try {
                    zzayjVar.zzo(zzbaiVar.zza);
                    zzayjVar.zzu(zzbaiVar.zzb);
                    zzayjVar.zzt(zzbaiVar.zzc);
                    zzayjVar.zzD(zzbaiVar.zzd);
                    zzayjVar.zzE(zzbaiVar.zze);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final String zzb() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            byte[] bArrZzb = zzbcu.zzb((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdz));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrZzb)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzbcu.zzb((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdA)))));
            }
            Context context = this.zzj;
            return zzbeh.zza(context, context.getPackageName(), arrayList, this.zza.zzd());
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}
