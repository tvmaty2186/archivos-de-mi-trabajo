package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.android.gms.internal.playcore_hsdp.zzb;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gfc extends zzb {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ IBinder c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dl4 f;
    public final /* synthetic */ Map g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ bhc f2861h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gfc(bhc bhcVar, String str, String str2, IBinder iBinder, int i2, int i3, dl4 dl4Var, Map map) {
        super("com.google.android.play.core.hsdp.protocol.IHpoaServiceListener");
        this.a = str;
        this.b = str2;
        this.c = iBinder;
        this.d = i2;
        this.e = i3;
        this.f = dl4Var;
        this.g = map;
        Objects.requireNonNull(bhcVar);
        this.f2861h = bhcVar;
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        final int i4 = 0;
        final int i5 = 1;
        if (i2 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
        zzc.zzb(parcel);
        int i6 = bundle.getInt("statusCode", 9270);
        if (i6 == 9281) {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
            return true;
        }
        String str = this.b;
        String str2 = this.a;
        final bhc bhcVar = this.f2861h;
        if (i6 == 9282) {
            Activity activity = bhcVar.b;
            String packageName = activity.getPackageName();
            Map map = this.g;
            Intent intentY0 = hya.y0(str2, str, packageName, map);
            intentY0.addFlags(536870912);
            if (activity.getPackageManager().resolveActivity(intentY0, 65536) != null) {
                activity.startActivityForResult(intentY0, 0);
                return true;
            }
            activity.startActivity(hya.x0(str2, str, map));
            return true;
        }
        dl4 dl4Var = this.f;
        switch (i6) {
            case 9271:
                Log.i("HpoaClientImpl", "HPOA session started");
                wbc wbcVar = bhcVar.a;
                if (wbcVar == null) {
                    Log.e("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                final Bundle bundleC = yz0.c("appId", str2, "callerId", str);
                bundleC.putBinder("windowToken", this.c);
                bundleC.putInt("clientWindowWidthPx", this.d);
                bundleC.putInt("clientWindowHeightPx", this.e);
                wbcVar.a(new Runnable() { // from class: lec
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i4;
                        Bundle bundle2 = bundleC;
                        bhc bhcVar2 = bhcVar;
                        switch (i7) {
                            case 0:
                                try {
                                    wbc wbcVar2 = bhcVar2.a;
                                    if (wbcVar2 == null) {
                                        throw null;
                                    }
                                    dcc dccVar = (dcc) wbcVar2.k;
                                    if (dccVar == null) {
                                        return;
                                    }
                                    o9c o9cVar = (o9c) dccVar;
                                    Parcel parcelZza = o9cVar.zza();
                                    zzc.zzc(parcelZza, bundle2);
                                    o9cVar.zzb(2, parcelZza);
                                    return;
                                } catch (RemoteException e) {
                                    Log.e("HpoaClientImpl", "Failed to call hpoaService.show", e);
                                    return;
                                }
                            default:
                                try {
                                    wbc wbcVar3 = bhcVar2.a;
                                    if (wbcVar3 == null) {
                                        throw null;
                                    }
                                    dcc dccVar2 = (dcc) wbcVar3.k;
                                    if (dccVar2 == null) {
                                        return;
                                    }
                                    o9c o9cVar2 = (o9c) dccVar2;
                                    Parcel parcelZza2 = o9cVar2.zza();
                                    zzc.zzc(parcelZza2, bundle2);
                                    o9cVar2.zzb(3, parcelZza2);
                                    return;
                                } catch (RemoteException e2) {
                                    Log.e("HpoaClientImpl", "Failed to call hpoaService.endSession", e2);
                                    return;
                                }
                        }
                    }
                });
                return true;
            case 9272:
                Log.i("HpoaClientImpl", "HPOA session ended");
                wbc wbcVar2 = bhcVar.a;
                if (wbcVar2 != null) {
                    wbcVar2.c(new nbc(wbcVar2, 0));
                }
                return true;
            case 9273:
                Log.i("HpoaClientImpl", "HPOA UI to be added");
                return true;
            case 9274:
                Log.i("HpoaClientImpl", "HPOA UI attached");
                dl4Var.onAffordanceStarted();
                return true;
            case 9275:
                Log.i("HpoaClientImpl", "HPOA UI to be removed");
                return true;
            case 9276:
                Log.i("HpoaClientImpl", "HPOA UI detached");
                dl4Var.onAffordanceEnded();
                return true;
            case 9277:
                Log.i("HpoaClientImpl", "HPOA service requests to be disconnected");
                wbc wbcVar3 = bhcVar.a;
                if (wbcVar3 == null) {
                    Log.e("HpoaClientImpl", "HPOA service is not available");
                    return true;
                }
                final Bundle bundleC2 = yz0.c("appId", str2, "callerId", str);
                wbcVar3.a(new Runnable() { // from class: lec
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = i5;
                        Bundle bundle2 = bundleC2;
                        bhc bhcVar2 = bhcVar;
                        switch (i7) {
                            case 0:
                                try {
                                    wbc wbcVar4 = bhcVar2.a;
                                    if (wbcVar4 == null) {
                                        throw null;
                                    }
                                    dcc dccVar = (dcc) wbcVar4.k;
                                    if (dccVar == null) {
                                        return;
                                    }
                                    o9c o9cVar = (o9c) dccVar;
                                    Parcel parcelZza = o9cVar.zza();
                                    zzc.zzc(parcelZza, bundle2);
                                    o9cVar.zzb(2, parcelZza);
                                    return;
                                } catch (RemoteException e) {
                                    Log.e("HpoaClientImpl", "Failed to call hpoaService.show", e);
                                    return;
                                }
                            default:
                                try {
                                    wbc wbcVar5 = bhcVar2.a;
                                    if (wbcVar5 == null) {
                                        throw null;
                                    }
                                    dcc dccVar2 = (dcc) wbcVar5.k;
                                    if (dccVar2 == null) {
                                        return;
                                    }
                                    o9c o9cVar2 = (o9c) dccVar2;
                                    Parcel parcelZza2 = o9cVar2.zza();
                                    zzc.zzc(parcelZza2, bundle2);
                                    o9cVar2.zzb(3, parcelZza2);
                                    return;
                                } catch (RemoteException e2) {
                                    Log.e("HpoaClientImpl", "Failed to call hpoaService.endSession", e2);
                                    return;
                                }
                        }
                    }
                });
                return true;
            default:
                Log.e("HpoaClientImpl", "HPOA error: " + i6);
                Bundle bundle2 = new Bundle();
                if (i6 == 9278) {
                    bundle2.putString(ErrorResponseData.JSON_ERROR_MESSAGE, "HPOA internal error");
                } else if (i6 == 9279) {
                    bundle2.putString(ErrorResponseData.JSON_ERROR_MESSAGE, "HPOA authentication error");
                } else if (i6 == 9280) {
                    bundle2.putString(ErrorResponseData.JSON_ERROR_MESSAGE, "HPOA invalid parameter");
                } else {
                    bundle2.putString(ErrorResponseData.JSON_ERROR_MESSAGE, "HPOA unknown error");
                }
                dl4Var.onError(bundle2);
                wbc wbcVar4 = bhcVar.a;
                if (wbcVar4 != null) {
                    wbcVar4.c(new nbc(wbcVar4, 0));
                    return true;
                }
                return true;
        }
    }
}
