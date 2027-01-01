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
public final class az8 extends FullScreenAd {
    public az8(Context context) {
        super(context, AdsType.Rewarded);
    }

    @Override // io.bidmachine.BidMachineAd
    public final jd createAdObject(ContextProvider contextProvider, AdRequest adRequest, NetworkAdapter networkAdapter, md mdVar, AdProcessCallback adProcessCallback) {
        ez8 ez8Var = (ez8) adRequest;
        sra sraVarCreateRewarded = networkAdapter.createRewarded();
        if (sraVarCreateRewarded == null) {
            return null;
        }
        return new FullScreenAdObject(contextProvider, adProcessCallback, ez8Var, mdVar, sraVarCreateRewarded);
    }
}
