package defpackage;

import android.content.Context;
import com.applovin.mediation.adapters.vungle.BuildConfig;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pkb implements InitializationListener {
    public static final pkb c = new pkb();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ArrayList b = new ArrayList();

    public pkb() {
        VungleAds.setIntegrationName(AppLovinMediationProvider.ADMOB, BuildConfig.VERSION_NAME.replace('.', '_'));
    }

    public static void b(RequestConfiguration requestConfiguration) {
        boolean z = jna.b0() && requestConfiguration.getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD;
        if (requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1 || z) {
            VunglePrivacySettings.setCOPPAStatus(true);
        } else if (requestConfiguration.getTagForChildDirectedTreatment() == 0 || requestConfiguration.getTagForUnderAgeOfConsent() == 0) {
            VunglePrivacySettings.setCOPPAStatus(false);
        }
    }

    public final void a(String str, Context context, okb okbVar) {
        VungleAds.Companion companion = VungleAds.INSTANCE;
        if (companion.isInitialized()) {
            okbVar.a();
            return;
        }
        boolean andSet = this.a.getAndSet(true);
        ArrayList arrayList = this.b;
        if (andSet) {
            arrayList.add(okbVar);
            return;
        }
        b(MobileAds.getRequestConfiguration());
        context.getClass();
        str.getClass();
        companion.init(context, str, this);
        arrayList.add(okbVar);
    }

    @Override // com.vungle.ads.InitializationListener
    public final void onError(VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((okb) obj).b(adError);
        }
        arrayList.clear();
        this.a.set(false);
    }

    @Override // com.vungle.ads.InitializationListener
    public final void onSuccess() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((okb) obj).a();
        }
        arrayList.clear();
        this.a.set(false);
    }
}
