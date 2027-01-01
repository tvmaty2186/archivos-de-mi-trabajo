package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.mbridge.msdk.mbbid.out.BidResponsed;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pzb extends d1c {
    public final s6c a;
    public final TaskCompletionSource b;
    public final /* synthetic */ qzb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzb(qzb qzbVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.c = qzbVar;
        this.a = new s6c("OnRequestIntegrityTokenCallback");
        this.b = taskCompletionSource;
    }

    @Override // defpackage.d1c
    public final boolean F(int i2, Parcel parcel) {
        if (i2 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) i2c.a(parcel);
        i2c.b(parcel);
        qzb qzbVar = this.c;
        mzb mzbVar = qzbVar.e;
        TaskCompletionSource taskCompletionSource = this.b;
        mzbVar.c(taskCompletionSource);
        this.a.b("onRequestIntegrityToken", new Object[0]);
        qzbVar.d.getClass();
        int i3 = bundle.getInt("error");
        IntegrityServiceException integrityServiceException = i3 == 0 ? null : new IntegrityServiceException(i3, null);
        if (integrityServiceException != null) {
            taskCompletionSource.trySetException(integrityServiceException);
            return true;
        }
        String string = bundle.getString(BidResponsed.KEY_TOKEN);
        if (string == null) {
            taskCompletionSource.trySetException(new IntegrityServiceException(-100, null));
            return true;
        }
        bundle.getLong("request.token.sid");
        ij6.j(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("IntegrityDialogWrapper");
        taskCompletionSource.trySetResult(new uzb(string));
        return true;
    }
}
