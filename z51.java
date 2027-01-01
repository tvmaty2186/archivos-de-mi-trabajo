package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.credentials.b;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.e;
import com.facebook.soloader.u;
import com.facebook.soloader.z;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z51 implements yo8, zzg {
    public final Context a;

    public z51(Context context) {
        context.getClass();
        this.a = context;
    }

    public static lw1 a(z51 z51Var) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            b bVar = new b(z51Var.a);
            b bVar2 = bVar.isAvailableOnDevice() ? bVar : null;
            return bVar2 == null ? z51Var.b() : bVar2;
        }
        if (i2 <= 33) {
            return z51Var.b();
        }
        return null;
    }

    public lw1 b() throws PackageManager.NameNotFoundException {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List listQ0 = CollectionsKt.q0(arrayList);
        if (listQ0.isEmpty()) {
            return null;
        }
        Iterator it = listQ0.iterator();
        lw1 lw1Var = null;
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                objNewInstance.getClass();
                lw1 lw1Var2 = (lw1) objNewInstance;
                if (!lw1Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (lw1Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    lw1Var = lw1Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return lw1Var;
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.a.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            Log.e("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (u uVar : uVarArr) {
            if (uVar instanceof com.facebook.soloader.b) {
                com.facebook.soloader.b bVar = (com.facebook.soloader.b) uVar;
                try {
                    for (z zVar : bVar.f()) {
                        if (!new File(file, zVar.a).exists()) {
                            arrayList.add(zVar.a);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Log.e("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                        bVar.d(0);
                        break;
                    }
                    Log.e("SoLoader", "No libraries missing from " + file);
                    return false;
                } catch (Exception e) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/app failure ", e);
                    return false;
                }
            }
        }
        for (u uVar2 : uVarArr) {
            if ((uVar2 instanceof e) && !(uVar2 instanceof com.facebook.soloader.b)) {
                e eVar = (e) uVar2;
                eVar.b = 1 | eVar.b;
            }
        }
        Log.e("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzg
    public Object zza() {
        return qhc.f0(this.a, HsdpDeepLinkServiceFactory.createHsdpServiceIntent());
    }

    public /* synthetic */ z51(Context context, boolean z) {
        this.a = context;
    }
}
