package defpackage;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.preload.PreloadCallbackV2;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.report.kissreport.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a55 extends PreloadCallbackV2 {
    public final /* synthetic */ c55 a;

    public a55(c55 c55Var) {
        this.a = c55Var;
    }

    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
    public final void onAdFailedToPreload(String str, AdError adError) {
        str.getClass();
        adError.getClass();
        c55.f407h.incrementAndGet();
        c55 c55Var = this.a;
        String str2 = c55Var.c;
        String str3 = c55Var.a;
        str2.getClass();
        str3.getClass();
        c.n1(lt8.a, "fail", 0, 20006, c55Var.a, null, null, null, null, null, null, adError.getMessage(), null, null, null, 0, null, null, "load_fail", null, null, null, null, null, null, null, null, 66976752);
    }

    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
    public final void onAdPreloaded(String str, ResponseInfo responseInfo) {
        str.getClass();
        c55.g.incrementAndGet();
        c55 c55Var = this.a;
        ug.b(c55Var.c, "interstitial_preload", c55Var.a, responseInfo);
        try {
            tg tgVarO = ofa.O(responseInfo);
            c.n1(lt8.a, "preload", 0, 20006, c55Var.a, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null, null, null, null, null, null, null, null, null, 0, null, responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, tgVarO.a, tgVarO.b, tgVarO.c, null, 37683168);
        } catch (Exception e) {
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC != null) {
                firebaseCrashlyticsC.recordException(e);
            }
            e.printStackTrace();
        }
    }

    @Override // com.google.android.gms.ads.preload.PreloadCallbackV2
    public final void onAdsExhausted(String str) {
        str.getClass();
    }
}
