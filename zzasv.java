package com.google.android.gms.internal.ads;

import android.app.sdksandbox.sdkprovider.SdkSandboxController;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.j2b;
import defpackage.nt0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzasv extends zzast {
    private int zza = 0;
    private final Context zzb;
    private final String zzc;

    @Nullable
    private zzbfk zzd;

    @Nullable
    private ServiceConnection zze;

    public zzasv(@NonNull Context context) {
        this.zzb = context.getApplicationContext();
        String packageName = (nt0.b() && SdkExtensions.getExtensionVersion(34) >= 8 && Process.isSdkSandbox()) ? ((SdkSandboxController) context.getSystemService(SdkSandboxController.class)).getClientPackageName() : context.getPackageName();
        this.zzc = packageName;
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final boolean zza() {
        return (this.zza != 2 || this.zzd == null || this.zze == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final void zzb(@NonNull zzasw zzaswVar) {
        ServiceInfo serviceInfo;
        if (zza()) {
            zzasy.zza("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            zzaswVar.zza(0);
            return;
        }
        int i2 = this.zza;
        if (i2 == 1) {
            zzasy.zzb("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            zzaswVar.zza(3);
            return;
        }
        if (i2 == 3) {
            zzasy.zzb("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            zzaswVar.zza(3);
            return;
        }
        zzasy.zza("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.zzb;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.zza = 0;
            zzasy.zza("InstallReferrerClient", "Install Referrer service unavailable on device.");
            zzaswVar.zza(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    zzasu zzasuVar = new zzasu(this, zzaswVar, null);
                    this.zze = zzasuVar;
                    try {
                        if (this.zzb.bindService(intent2, zzasuVar, 1)) {
                            zzasy.zza("InstallReferrerClient", "Service was bonded successfully.");
                            return;
                        }
                        zzasy.zzb("InstallReferrerClient", "Connection to service is blocked.");
                        this.zza = 0;
                        zzaswVar.zza(1);
                        return;
                    } catch (SecurityException unused) {
                        zzasy.zzb("InstallReferrerClient", "No permission to connect to service.");
                        this.zza = 0;
                        zzaswVar.zza(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        zzasy.zzb("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.zza = 0;
        zzaswVar.zza(2);
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final void zzc() {
        this.zza = 3;
        if (this.zze != null) {
            zzasy.zza("InstallReferrerClient", "Unbinding from service.");
            this.zzb.unbindService(this.zze);
            this.zze = null;
        }
        this.zzd = null;
    }

    @Override // com.google.android.gms.internal.ads.zzast
    public final zzasx zzd() throws RemoteException {
        if (!zza()) {
            j2b.h("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString(CampaignEx.JSON_KEY_PACKAGE_NAME, this.zzc);
        try {
            return new zzasx(this.zzd.zze(bundle));
        } catch (RemoteException e) {
            zzasy.zzb("InstallReferrerClient", "RemoteException getting install referrer information");
            this.zza = 0;
            throw e;
        }
    }

    public final /* synthetic */ void zze(int i2) {
        this.zza = i2;
    }

    public final /* synthetic */ void zzf(zzbfk zzbfkVar) {
        this.zzd = zzbfkVar;
    }
}
