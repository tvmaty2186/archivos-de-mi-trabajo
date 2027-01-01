package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l1c extends d1c implements IInterface {
    public final TaskCompletionSource a;
    public final /* synthetic */ n1c b;
    public final /* synthetic */ int c;
    public final s6c d;
    public final /* synthetic */ n1c e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l1c(n1c n1cVar, TaskCompletionSource taskCompletionSource, int i2) {
        this(n1cVar, taskCompletionSource, (byte) 0);
        this.c = i2;
        switch (i2) {
            case 1:
                this.e = n1cVar;
                this(n1cVar, taskCompletionSource, (byte) 0);
                this.d = new s6c("OnWarmUpIntegrityTokenCallback");
                break;
            default:
                this.e = n1cVar;
                this.d = new s6c("OnRequestIntegrityTokenCallback");
                break;
        }
    }

    @Override // defpackage.d1c
    public final boolean F(int i2, Parcel parcel) {
        n1c n1cVar = this.e;
        s6c s6cVar = this.d;
        int i3 = this.c;
        TaskCompletionSource taskCompletionSource = this.a;
        if (i2 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) i2c.a(parcel);
            i2c.b(parcel);
            switch (i3) {
                case 1:
                    H(bundle);
                    s6cVar.b("onWarmUpExpressIntegrityToken", new Object[0]);
                    ApiException apiExceptionA = n1cVar.d.a(bundle);
                    if (apiExceptionA != null) {
                        taskCompletionSource.trySetException(apiExceptionA);
                        return true;
                    }
                    taskCompletionSource.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
                    return true;
                default:
                    H(bundle);
                    return true;
            }
        }
        if (i2 != 3) {
            n1c n1cVar2 = this.b;
            if (i2 == 4) {
                Parcelable.Creator creator2 = Bundle.CREATOR;
                i2c.b(parcel);
                n1cVar2.e.c(taskCompletionSource);
                return true;
            }
            if (i2 != 5) {
                return false;
            }
            Parcelable.Creator creator3 = Bundle.CREATOR;
            i2c.b(parcel);
            n1cVar2.e.c(taskCompletionSource);
            return true;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) i2c.a(parcel);
        i2c.b(parcel);
        switch (i3) {
            case 0:
                G(bundle2);
                s6cVar.b("onRequestExpressIntegrityToken", new Object[0]);
                ApiException apiExceptionA2 = n1cVar.d.a(bundle2);
                if (apiExceptionA2 != null) {
                    taskCompletionSource.trySetException(apiExceptionA2);
                    return true;
                }
                bundle2.getLong("request.token.sid");
                ij6.j(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
                String string = bundle2.getString(BidResponsed.KEY_TOKEN);
                if (string != null) {
                    taskCompletionSource.trySetResult(new p1c(string));
                    return true;
                }
                j2b.o("Null token");
                return true;
            default:
                G(bundle2);
                return true;
        }
    }

    public final void G(Bundle bundle) {
        this.b.e.c(this.a);
    }

    public final void H(Bundle bundle) {
        this.b.e.c(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1c(n1c n1cVar, TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.b = n1cVar;
        this.a = taskCompletionSource;
    }
}
