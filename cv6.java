package defpackage;

import android.os.Handler;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzd;
import com.google.android.gms.ads.formats.zze;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.internal.ads.zzbny;
import com.newleaf.app.android.victor.player.ad.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cv6 extends AdListener implements zzg, zze, zzd {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public cv6(c cVar, String str) {
        this.a = 0;
        this.b = str;
        this.c = cVar;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                super.onAdClicked();
                c cVar = (c) obj;
                zu6 zu6Var = (zu6) cVar.d().get((String) obj2);
                Object obj3 = zu6Var != null ? zu6Var.a : null;
                NativeAd nativeAd = obj3 instanceof NativeAd ? (NativeAd) obj3 : null;
                ResponseInfo responseInfo = nativeAd != null ? nativeAd.getResponseInfo() : null;
                c.i(cVar, "click", (String) obj2, cVar.a.K(), responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, 496);
                break;
            case 1:
                k45 k45VarC = ((kyb) obj2).c();
                if (k45VarC != null) {
                    ((p54) k45VarC).a();
                }
                break;
            case 2:
                k45 k45VarC2 = ((lyb) obj2).c();
                if (k45VarC2 != null) {
                    ((p54) k45VarC2).a();
                }
                break;
            case 3:
                k45 k45VarC3 = ((jyb) obj2).c();
                if (k45VarC3 != null) {
                    ((p54) k45VarC3).a();
                }
                break;
            case 4:
                o45 o45VarC = ((k2c) obj2).c();
                if (o45VarC != null) {
                    ((q54) o45VarC).a();
                }
                break;
            case 5:
                o45 o45VarC2 = ((k2c) obj2).c();
                if (o45VarC2 != null) {
                    ((q54) o45VarC2).a();
                }
                break;
            case 6:
                o45 o45VarC3 = ((k2c) obj2).c();
                if (o45VarC3 != null) {
                    ((q54) o45VarC3).a();
                }
                break;
            default:
                ((MediationNativeListener) obj).onAdClicked((AbstractAdViewAdapter) obj2);
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdClosed() {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            case 7:
                ((MediationNativeListener) this.c).onAdClosed((AbstractAdViewAdapter) this.b);
                break;
            default:
                super.onAdClosed();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                loadAdError.getClass();
                super.onAdFailedToLoad(loadAdError);
                String str = (String) obj2;
                ug.a("NativeAdManager", "native", str, loadAdError);
                int code = loadAdError.getCode();
                String message = loadAdError.getMessage();
                StringBuilder sbL = v10.l(code, "onNativeFail ", str, " error : ", ", message = ");
                sbL.append(message);
                rv.C("NativeAdManager", sbL.toString());
                c cVar = (c) obj;
                c.i(cVar, "fail", (String) obj2, cVar.a.K(), null, loadAdError.getMessage(), null, null, null, null, null, 1000);
                bv6 bv6Var = (bv6) cVar.e().get(str);
                if (bv6Var != null && bv6Var.b < 3 && bv6Var.c == null) {
                    bv6Var.c = new av6(cVar, str);
                    Handler handler = (Handler) cVar.l.getValue();
                    av6 av6Var = bv6Var.c;
                    av6Var.getClass();
                    handler.postDelayed(av6Var, 10000L);
                    break;
                }
                break;
            case 1:
                ((kyb) obj2).g(new yrb(6, this, loadAdError));
                break;
            case 2:
                ((lyb) obj2).g(new yrb(7, this, loadAdError));
                break;
            case 3:
                ((jyb) obj2).g(new yrb(9, this, loadAdError));
                break;
            case 4:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            case 5:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            case 6:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            default:
                ((MediationNativeListener) obj).onAdFailedToLoad((AbstractAdViewAdapter) obj2, loadAdError);
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdImpression() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                k45 k45VarC = ((kyb) obj).c();
                if (k45VarC != null) {
                    ((p54) k45VarC).b();
                }
                break;
            case 2:
                k45 k45VarC2 = ((lyb) obj).c();
                if (k45VarC2 != null) {
                    ((p54) k45VarC2).b();
                }
                break;
            case 3:
                k45 k45VarC3 = ((jyb) obj).c();
                if (k45VarC3 != null) {
                    ((p54) k45VarC3).b();
                }
                break;
            case 4:
                o45 o45VarC = ((k2c) obj).c();
                if (o45VarC != null) {
                    ((q54) o45VarC).b();
                }
                break;
            case 5:
                o45 o45VarC2 = ((k2c) obj).c();
                if (o45VarC2 != null) {
                    ((q54) o45VarC2).b();
                }
                break;
            case 6:
                o45 o45VarC3 = ((k2c) obj).c();
                if (o45VarC3 != null) {
                    ((q54) o45VarC3).b();
                }
                break;
            case 7:
                ((MediationNativeListener) this.c).onAdImpression((AbstractAdViewAdapter) obj);
                break;
            default:
                super.onAdImpression();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdLoaded() {
        switch (this.a) {
            case 1:
                ((kyb) this.b).g(new iub(this, 5));
                break;
            case 2:
                ((lyb) this.b).g(new iub(this, 6));
                break;
            case 3:
                ((jyb) this.b).g(new iub(this, 4));
                break;
            case 4:
                ((k2c) this.b).e();
                ((z54) this.c).b();
                break;
            case 5:
                ((k2c) this.b).e();
                ((z54) this.c).b();
                break;
            case 6:
                ((k2c) this.b).e();
                ((z54) this.c).b();
                break;
            case 7:
                break;
            default:
                super.onAdLoaded();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public void onAdOpened() {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            case 7:
                ((MediationNativeListener) this.c).onAdOpened((AbstractAdViewAdapter) this.b);
                break;
            default:
                super.onAdOpened();
                break;
        }
    }

    @Override // com.google.android.gms.ads.formats.zzg
    public void zza(UnifiedNativeAd unifiedNativeAd) {
        v9c v9cVar = new v9c();
        v9cVar.setHeadline(unifiedNativeAd.zza());
        v9cVar.setImages(unifiedNativeAd.zzb());
        v9cVar.setBody(unifiedNativeAd.zzc());
        v9cVar.setIcon(unifiedNativeAd.zzd());
        v9cVar.setCallToAction(unifiedNativeAd.zze());
        v9cVar.setAdvertiser(unifiedNativeAd.zzf());
        v9cVar.setStarRating(unifiedNativeAd.zzg());
        v9cVar.setStore(unifiedNativeAd.zzh());
        v9cVar.setPrice(unifiedNativeAd.zzi());
        v9cVar.zzb(unifiedNativeAd.zzk());
        v9cVar.setOverrideImpressionRecording(true);
        v9cVar.setOverrideClickHandling(true);
        v9cVar.zza(unifiedNativeAd.zzj());
        ((MediationNativeListener) this.c).onAdLoaded((AbstractAdViewAdapter) this.b, v9cVar);
    }

    @Override // com.google.android.gms.ads.formats.zze
    public void zzb(zzbny zzbnyVar) {
        ((MediationNativeListener) this.c).zzc((AbstractAdViewAdapter) this.b, zzbnyVar);
    }

    @Override // com.google.android.gms.ads.formats.zzd
    public void zzc(zzbny zzbnyVar, String str) {
        ((MediationNativeListener) this.c).zzd((AbstractAdViewAdapter) this.b, zzbnyVar, str);
    }

    public /* synthetic */ cv6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    private final void k() {
    }

    private final void l() {
    }

    private final void m() {
    }
}
