package defpackage;

import com.cms.ad.sdk.api.ump.UmpManager;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vg implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vg(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
    public final void onConsentFormDismissed(FormError formError) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                wg wgVar = (wg) obj2;
                j jVar = (j) obj;
                try {
                    zy5 zy5Var = zy5.a;
                    ConsentInformation consentInformation = wgVar.a;
                    zy5Var.e("Admob GDPR", "consentStatus=" + (consentInformation != null ? Integer.valueOf(consentInformation.getConsentStatus()) : null));
                    jVar.k(formError);
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                UmpManager.loadAndShowConsentFormIfRequired$lambda$1$0((UmpManager) obj2, (UmpManager.OnConsentGatheringCompleteListener) obj, formError);
                break;
        }
    }
}
