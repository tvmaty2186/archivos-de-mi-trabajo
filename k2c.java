package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k2c extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AdSize f3456i;
    public AdManagerAdView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k2c(a64 a64Var, AdsFormat adsFormat, d64 d64Var, AdSize adSize, int i2) {
        super(a64Var, adsFormat, d64Var);
        this.f3455h = i2;
        this.f3456i = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void b() {
        switch (this.f3455h) {
            case 0:
                AdManagerAdView adManagerAdView = this.j;
                if (adManagerAdView != null) {
                    adManagerAdView.destroy();
                    this.j = null;
                }
                break;
            case 1:
                AdManagerAdView adManagerAdView2 = this.j;
                if (adManagerAdView2 != null) {
                    adManagerAdView2.destroy();
                    this.j = null;
                }
                break;
            default:
                AdManagerAdView adManagerAdView3 = this.j;
                if (adManagerAdView3 != null) {
                    adManagerAdView3.destroy();
                    this.j = null;
                }
                break;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.f
    public final void d(Context context, z54 z54Var) {
        int i2 = this.f3455h;
        a64 a64Var = this.b;
        AdSize adSize = this.f3456i;
        d64 d64Var = this.d;
        switch (i2) {
            case 0:
                AdManagerAdView adManagerAdView = new AdManagerAdView(context);
                this.j = adManagerAdView;
                adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                this.j.setAdUnitId(d64Var.a);
                this.j.setAdListener(new cv6(6, this, z54Var));
                this.j.setAdSize(adSize);
                this.j.loadAd(ezb.a(a64Var, d64Var));
                break;
            case 1:
                AdManagerAdView adManagerAdView2 = new AdManagerAdView(context);
                this.j = adManagerAdView2;
                adManagerAdView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                this.j.setAdUnitId(d64Var.a);
                this.j.setAdListener(new cv6(4, this, z54Var));
                this.j.setAdSize(adSize);
                this.j.loadAd(fzb.a(a64Var, d64Var));
                break;
            default:
                AdManagerAdView adManagerAdView3 = new AdManagerAdView(context);
                this.j = adManagerAdView3;
                adManagerAdView3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                this.j.setAdUnitId(d64Var.a);
                this.j.setAdListener(new cv6(5, this, z54Var));
                this.j.setAdSize(adSize);
                this.j.loadAd(iyb.a(a64Var, d64Var));
                break;
        }
    }
}
