package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ba extends z9 {
    public final /* synthetic */ int a;

    @Override // defpackage.z9
    public final Intent a(Context context, Object obj) {
        switch (this.a) {
            case 0:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) obj;
                intentSenderRequest.getClass();
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                intentPutExtra.getClass();
                return intentPutExtra;
            default:
                Intent intent = (Intent) obj;
                intent.getClass();
                return intent;
        }
    }

    @Override // defpackage.z9
    public final Object c(int i2, Intent intent) {
        switch (this.a) {
            case 0:
                return new ActivityResult(i2, intent);
            default:
                Pair pairCreate = Pair.create(Integer.valueOf(i2), intent);
                pairCreate.getClass();
                return pairCreate;
        }
    }
}
