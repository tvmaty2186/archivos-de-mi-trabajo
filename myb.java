package defpackage;

import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdRequest;
import io.bidmachine.BannerAdSize;
import io.bidmachine.ContextProvider;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.ViewAd;
import io.bidmachine.ViewAdObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class myb extends ViewAd {
    @Override // io.bidmachine.BidMachineAd
    public final jd createAdObject(ContextProvider contextProvider, AdRequest adRequest, NetworkAdapter networkAdapter, md mdVar, AdProcessCallback adProcessCallback) {
        nc0 nc0Var = (nc0) adRequest;
        qra qraVarCreateBanner = networkAdapter.createBanner();
        if (qraVarCreateBanner == null) {
            return null;
        }
        ViewAdObject viewAdObject = new ViewAdObject(contextProvider, adProcessCallback, nc0Var, mdVar, qraVarCreateBanner);
        BannerAdSize bannerAdSize = ((gc0) nc0Var.getAdRequestParameters()).a;
        if (!bannerAdSize.getIsAdaptive()) {
            viewAdObject.setWidth(bannerAdSize.getWidth());
            viewAdObject.setHeight(bannerAdSize.getHeight());
            return viewAdObject;
        }
        viewAdObject.setWidthMeasureMode(ViewAdObject.MeasureMode.Match);
        viewAdObject.setWidth(mdVar.c.i(TJAdUnitConstants.String.WIDTH));
        viewAdObject.setHeight(mdVar.c.i(TJAdUnitConstants.String.HEIGHT));
        return viewAdObject;
    }
}
