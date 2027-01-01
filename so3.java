package defpackage;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class so3 implements OnSuccessListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ so3(FirebaseMessaging firebaseMessaging, int i2) {
        this.a = i2;
        this.b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z;
        int i2 = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (i2) {
            case 0:
                tfa tfaVar = (tfa) obj;
                if (!firebaseMessaging.e.b() || tfaVar.f4194h.a() == null) {
                    return;
                }
                synchronized (tfaVar) {
                    z = tfaVar.g;
                }
                if (z) {
                    return;
                }
                tfaVar.f(0L);
                return;
            default:
                CloudMessage cloudMessage = (CloudMessage) obj;
                if (cloudMessage != null) {
                    l8c.q(cloudMessage.getIntent());
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
