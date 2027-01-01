package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.AdError;
import com.vungle.ads.AdConfig;
import com.vungle.ads.RewardedAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zkb implements okb {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AdConfig c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ alb f;

    public zkb(alb albVar, Context context, String str, AdConfig adConfig, String str2, String str3) {
        this.f = albVar;
        this.a = context;
        this.b = str;
        this.c = adConfig;
        this.d = str2;
        this.e = str3;
    }

    @Override // defpackage.okb
    public final void a() {
        alb albVar = this.f;
        albVar.e.getClass();
        Context context = this.a;
        context.getClass();
        String str = this.b;
        str.getClass();
        RewardedAd rewardedAd = new RewardedAd(context, str, this.c);
        albVar.c = rewardedAd;
        rewardedAd.setAdListener(albVar);
        albVar.c.setAdapterAdFormat("VungleRtbRewardedAd");
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            albVar.c.setUserId(str2);
        }
        albVar.c.load(this.e);
    }

    @Override // defpackage.okb
    public final void b(AdError adError) {
        adError.toString();
        this.f.a.onFailure(adError);
    }
}
