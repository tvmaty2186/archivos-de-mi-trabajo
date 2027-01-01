package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.manager.k;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wg {
    public static final oya c = new oya(4);
    public static volatile wg d;
    public final ConsentInformation a;
    public xw5 b;

    public wg(Context context) {
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(context);
        consentInformation.getClass();
        this.a = consentInformation;
    }

    public final void a(Activity activity, String str, String str2, boolean z, Function0 function0, Function0 function1) {
        activity.getClass();
        str2.getClass();
        if (k.k.r().getAdvert_cmp_pop_switch()) {
            AdFromChannel adFromChannel = c.a;
            if (!c.i() || z) {
                wg wgVar = d;
                if (wgVar != null && wgVar.a.canRequestAds()) {
                    zy5.a.f("Admob GDPR", "AdvertCmpPopSwitch is true, canRequestAds is true");
                    function0.invoke();
                    return;
                }
                xw5 xw5Var = new xw5(activity);
                this.b = xw5Var;
                xw5Var.show();
                if (function1 != null) {
                    function1.invoke();
                }
                c(activity, new j(6, this, function0));
                return;
            }
        }
        function0.invoke();
    }

    public final void b(AppCompatActivity appCompatActivity, String str, String str2, ai3 ai3Var) {
        str.getClass();
        str2.getClass();
        if (!k.k.r().getAdvert_cmp_pop_switch()) {
            ai3Var.invoke();
            return;
        }
        wg wgVar = d;
        if (wgVar != null && wgVar.a.canRequestAds()) {
            zy5.a.f("Admob GDPR", "AdvertCmpPopSwitch is true, canRequestAds is true");
            ai3Var.invoke();
        } else {
            xw5 xw5Var = new xw5(appCompatActivity);
            this.b = xw5Var;
            xw5Var.q();
            c(appCompatActivity, new j(7, this, ai3Var));
        }
    }

    public final void c(Activity activity, j jVar) {
        zy5.a.f("Admob GDPR", "gatherConsent()");
        this.a.requestConsentInfoUpdate(activity, new ConsentRequestParameters.Builder().build(), new cd(activity, 1, this, jVar), new zc(8, this, jVar));
    }
}
