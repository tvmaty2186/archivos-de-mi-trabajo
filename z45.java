package defpackage;

import android.content.Context;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdRequest;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.FullScreenAd;
import io.bidmachine.FullScreenAdObject;
import io.bidmachine.NetworkAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z45 extends FullScreenAd {
    public z45(Context context) {
        super(context, AdsType.Interstitial);
    }

    @Override // io.bidmachine.BidMachineAd
    public final jd createAdObject(ContextProvider contextProvider, AdRequest adRequest, NetworkAdapter networkAdapter, md mdVar, AdProcessCallback adProcessCallback) {
        f55 f55Var = (f55) adRequest;
        sra sraVarCreateInterstitial = networkAdapter.createInterstitial();
        if (sraVarCreateInterstitial == null) {
            return null;
        }
        return new FullScreenAdObject(contextProvider, adProcessCallback, f55Var, mdVar, sraVarCreateInterstitial);
    }
}
