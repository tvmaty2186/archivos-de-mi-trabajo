package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.android.gms.internal.playcore_hsdp.zzb;
import com.google.android.gms.internal.playcore_hsdp.zzc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class x9c extends zzb {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ eac b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9c(eac eacVar) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServiceListener");
        this.c = eacVar;
        this.b = eacVar;
    }

    @Override // com.google.android.gms.internal.playcore_hsdp.zzb
    public final boolean zza(int i2, Parcel parcel, Parcel parcel2, int i3) {
        final int i4 = 1;
        final int i5 = 0;
        switch (this.a) {
            case 0:
                if (i2 != 1) {
                    if (i2 != 2) {
                        return false;
                    }
                    zzc.zzb(parcel);
                    wbc wbcVar = this.b.b;
                    wbcVar.getClass();
                    wbcVar.c(new nbc(wbcVar, 0));
                    return true;
                }
                Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                el4 el4Var = (el4) this.c;
                int i6 = bundle.getInt("hsdpPrewarmStatusCode", 1);
                bundle.containsKey("hsdpPrewarmStatusCode");
                String string = bundle.getString(ErrorResponseData.JSON_ERROR_MESSAGE, "");
                if (i6 == 2) {
                    return true;
                }
                if (i6 == 6) {
                    el4Var.onCompleted(new Bundle());
                    return true;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt(ErrorResponseData.JSON_ERROR_CODE, i6);
                bundle2.putString(ErrorResponseData.JSON_ERROR_MESSAGE, string);
                el4Var.onError(bundle2);
                return true;
            default:
                if (i2 != 1) {
                    if (i2 != 2) {
                        return false;
                    }
                    zzc.zzb(parcel);
                    wbc wbcVar2 = this.b.b;
                    wbcVar2.getClass();
                    wbcVar2.c(new nbc(wbcVar2, 0));
                    return true;
                }
                Bundle bundle3 = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                eac eacVar = (eac) this.c;
                int i7 = bundle3.getInt("hsdpStatusCode", 1);
                bundle3.containsKey("hsdpStatusCode");
                final String string2 = bundle3.getString("targetPackage", "");
                if (Log.isLoggable("HsdpClientImpl", 4)) {
                    Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + i7 + " for target package: " + string2);
                }
                if (string2.isEmpty()) {
                    Log.e("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
                    return true;
                }
                switch (i7) {
                    case 1:
                        eac.b(eacVar, string2, 4, new ara(this, string2, i7, bundle3.getString(ErrorResponseData.JSON_ERROR_MESSAGE, "HSDP service unknown status"), 1));
                        return true;
                    case 2:
                    default:
                        return true;
                    case 3:
                        eac.b(eacVar, string2, 2, null);
                        return true;
                    case 4:
                        eac.b(eacVar, string2, 3, null);
                        return true;
                    case 5:
                        eac.b(eacVar, string2, 4, new Runnable(this) { // from class: aac
                            public final /* synthetic */ x9c b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i5;
                                String str = string2;
                                x9c x9cVar = this.b;
                                switch (i8) {
                                    case 0:
                                        ((eac) x9cVar.c).c.remove(str);
                                        break;
                                    default:
                                        ((eac) x9cVar.c).c.remove(str);
                                        break;
                                }
                            }
                        });
                        return true;
                    case 6:
                        eac.b(eacVar, string2, 4, new ara(this, string2, i7, bundle3.getString(ErrorResponseData.JSON_ERROR_MESSAGE, "HSDP service error"), 1));
                        return true;
                    case 7:
                        eac.b(eacVar, string2, 5, new Runnable(this) { // from class: aac
                            public final /* synthetic */ x9c b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i8 = i4;
                                String str = string2;
                                x9c x9cVar = this.b;
                                switch (i8) {
                                    case 0:
                                        ((eac) x9cVar.c).c.remove(str);
                                        break;
                                    default:
                                        ((eac) x9cVar.c).c.remove(str);
                                        break;
                                }
                            }
                        });
                        return true;
                    case 8:
                        eac.b(eacVar, string2, 4, new ara(this, string2, i7, bundle3.getString(ErrorResponseData.JSON_ERROR_MESSAGE, "HSDP service cancelled"), 1));
                        return true;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9c(eac eacVar, el4 el4Var) {
        super("com.google.android.play.core.hsdp.protocol.IHsdpServicePrewarmListener");
        this.c = el4Var;
        this.b = eacVar;
    }
}
