package defpackage;

import android.content.SharedPreferences;
import com.applovin.impl.a;
import com.applovin.impl.e1;
import com.applovin.impl.h6;
import com.applovin.impl.j5;
import com.applovin.impl.k6;
import com.applovin.impl.l6;
import com.applovin.impl.mediation.h;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.b;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.mbridge.msdk.config.component.common.network.connect.socket.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.view.XBannerAtViewPager2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.xbanner.XBannerViewPager;
import com.tapjoy.c0;
import com.tapjoy.internal.c2;
import com.vungle.ads.internal.load.i;
import com.vungle.ads.internal.ui.view.g;
import io.bidmachine.InitializationCallback;
import io.bidmachine.ads.networks.gam_dynamic.f;
import io.bidmachine.protobuf.Waterfall;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iub implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iub(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        j45 j45Var = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                jub jubVar = (jub) obj;
                jubVar.a.getAction();
                jubVar.b.trySetResult(null);
                break;
            case 1:
                pq pqVar = (pq) obj;
                ((m29) pqVar.d).n(new eya(pqVar, 10));
                break;
            case 2:
                int i3 = XBannerAtViewPager2.f;
                XBannerViewPager viewPager = ((XBannerAtViewPager2) obj).getViewPager();
                if (viewPager != null) {
                    try {
                        viewPager.setImportantForAccessibility(2);
                        Class<? super Object> superclass = viewPager.getClass().getSuperclass();
                        if (superclass != null) {
                            Field declaredField = superclass.getDeclaredField("mFirstLayout");
                            declaredField.setAccessible(true);
                            declaredField.set(viewPager, Boolean.FALSE);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 3:
                int i4 = XSlidingTabLayout2.m0;
                ((XSlidingTabLayout2) obj).e();
                break;
            case 4:
                cv6 cv6Var = (cv6) obj;
                jyb jybVar = (jyb) cv6Var.b;
                AdManagerAdView adManagerAdView = jybVar.l;
                if (adManagerAdView != null) {
                    Waterfall.Result.EstimatedPrice estimatedPriceC = g3c.c(adManagerAdView, new String[]{"zza", "zzj", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"});
                    ResponseInfo responseInfo = adManagerAdView.getResponseInfo();
                    String string = responseInfo != null ? responseInfo.toString() : null;
                    if (estimatedPriceC != null || string != null) {
                        j45Var = new j45(estimatedPriceC, string);
                    }
                }
                jybVar.e(j45Var);
                ((f) cv6Var.c).b(jybVar, j45Var);
                break;
            case 5:
                cv6 cv6Var2 = (cv6) obj;
                kyb kybVar = (kyb) cv6Var2.b;
                AdManagerAdView adManagerAdView2 = kybVar.l;
                if (adManagerAdView2 != null) {
                    Waterfall.Result.EstimatedPrice estimatedPriceC2 = h3c.c(adManagerAdView2, new String[]{"zza", "zzj", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"});
                    ResponseInfo responseInfo2 = adManagerAdView2.getResponseInfo();
                    String string2 = responseInfo2 != null ? responseInfo2.toString() : null;
                    if (estimatedPriceC2 != null || string2 != null) {
                        j45Var = new j45(estimatedPriceC2, string2);
                    }
                }
                kybVar.e(j45Var);
                ((f) cv6Var2.c).b(kybVar, j45Var);
                break;
            case 6:
                cv6 cv6Var3 = (cv6) obj;
                lyb lybVar = (lyb) cv6Var3.b;
                AdManagerAdView adManagerAdView3 = lybVar.l;
                if (adManagerAdView3 != null) {
                    Waterfall.Result.EstimatedPrice estimatedPriceC3 = i3c.c(adManagerAdView3, new String[]{"zza", "zzj", "zza", "a", "a", CampaignEx.JSON_KEY_AD_K, "ae"});
                    ResponseInfo responseInfo3 = adManagerAdView3.getResponseInfo();
                    String string3 = responseInfo3 != null ? responseInfo3.toString() : null;
                    if (estimatedPriceC3 != null || string3 != null) {
                        j45Var = new j45(estimatedPriceC3, string3);
                    }
                }
                lybVar.e(j45Var);
                ((f) cv6Var3.c).b(lybVar, j45Var);
                break;
            case 7:
                ((b) obj).c();
                break;
            case 8:
                ((com.mbridge.msdk.config.component.info.provider.subprovider.b) obj).f();
                break;
            case 9:
                ((com.mbridge.msdk.config.component.status.b) obj).c();
                break;
            case 10:
                ((com.applovin.impl.sdk.network.b) obj).e();
                break;
            case 11:
                ((c) obj).c();
                break;
            case 12:
                ((com.mbridge.msdk.config.component.common.network.retry.c) obj).b();
                break;
            case 13:
                com.vungle.ads.internal.omsdk.c.a((com.vungle.ads.internal.omsdk.c) obj);
                break;
            case 14:
                ((c0) obj).a();
                break;
            case 15:
                ((c2) obj).b();
                break;
            case 16:
                ((a) obj).b();
                break;
            case 17:
                ((e1) obj).notifyDataSetChanged();
                break;
            case 18:
                ((com.mbridge.msdk.config.dynamic.utils.f) obj).b();
                break;
            case 19:
                ((SharedPreferences.Editor) obj).commit();
                break;
            case 20:
                g.a((g) obj);
                break;
            case 21:
                ((com.applovin.impl.sdk.g) obj).i();
                break;
            case 22:
                ((h) obj).l();
                break;
            case 23:
                ((h6) obj).e();
                break;
            case 24:
                i.i((i) obj);
                break;
            case 25:
                ((j5) obj).c();
                break;
            case 26:
                ((InitializationCallback) obj).onInitialized();
                break;
            case 27:
                ((k6) obj).e();
                break;
            case 28:
                ((l6) obj).e();
                break;
            default:
                ((r5) obj).e();
                break;
        }
    }
}
