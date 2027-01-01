package defpackage;

import com.cms.ad.sdk.api.ump.UmpManager;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.newleaf.app.android.victor.profile.setting.v2.SettingGroupActivityV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ig9 implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ int a;

    public /* synthetic */ ig9(int i2) {
        this.a = i2;
    }

    @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
    public final void onConsentFormDismissed(FormError formError) {
        switch (this.a) {
            case 0:
                int i2 = SettingGroupActivityV2.H;
                break;
            default:
                UmpManager.showPrivacyOptionsFormWithPrivacyOptions$lambda$0(formError);
                break;
        }
    }
}
