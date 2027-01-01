package defpackage;

import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.core.integrity.IntegrityTokenRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class izb implements IntegrityManager {
    public final qzb a;

    public izb(qzb qzbVar) {
        this.a = qzbVar;
    }

    @Override // com.google.android.play.core.integrity.IntegrityManager
    public final Task requestIntegrityToken(IntegrityTokenRequest integrityTokenRequest) {
        qzb qzbVar = this.a;
        mzb mzbVar = qzbVar.e;
        if (mzbVar == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        if (ozb.a(qzbVar.c) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.b(), 10);
            Long lA = integrityTokenRequest.a();
            qzbVar.a.b("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            nzb nzbVar = new nzb(qzbVar, taskCompletionSource, bArrDecode, lA, taskCompletionSource, integrityTokenRequest);
            mzbVar.a().post(new h7c(mzbVar, nzbVar.d(), taskCompletionSource, nzbVar));
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e) {
            return Tasks.forException(new IntegrityServiceException(-13, e));
        }
    }
}
