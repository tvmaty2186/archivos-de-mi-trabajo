package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.internal.p000authapi.zbc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c9c extends zbb implements IInterface {
    public final /* synthetic */ int a;
    public final /* synthetic */ f9c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9c(f9c f9cVar, int i2) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
        this.a = i2;
        this.b = f9cVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i2, Parcel parcel, Parcel parcel2, int i3) {
        f9c f9cVar = this.b;
        int i4 = this.a;
        switch (i2) {
            case 101:
                zbc.zbb(parcel);
                cp.g();
                return false;
            case 102:
                Status status = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                switch (i4) {
                    case 0:
                        ((d9c) f9cVar).setResult(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                switch (i4) {
                    case 1:
                        ((e9c) f9cVar).setResult(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
