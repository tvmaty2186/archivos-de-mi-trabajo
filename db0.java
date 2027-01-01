package defpackage;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.AdResponse;
import io.bidmachine.NetworkAdUnitManager;
import io.bidmachine.NetworkAdapter;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class db0 {
    public static void a(AdRequestParameters adRequestParameters, NetworkAdUnitManager networkAdUnitManager, Response response, ab0 ab0Var) {
        if (response == null || response.getSeatbidCount() == 0) {
            ab0Var.k(eb0.d("Response"));
            return;
        }
        Response.Seatbid seatbid = response.getSeatbid(0);
        if (seatbid == null || seatbid.getBidCount() == 0) {
            ab0Var.k(eb0.d("Seatbid"));
            return;
        }
        Response.Seatbid.Bid bid = seatbid.getBid(0);
        if (bid == null) {
            ab0Var.k(eb0.d("Bid"));
            return;
        }
        Any media = bid.getMedia();
        if (media == null) {
            ab0Var.k(eb0.d("Media"));
            return;
        }
        if (!media.is(Ad.class)) {
            ab0Var.k(eb0.b("Media not valid"));
            return;
        }
        try {
            Ad ad = (Ad) media.unpack(Ad.class);
            if (ad == null) {
                ab0Var.k(eb0.d("Ad"));
                return;
            }
            NetworkAdapter networkAdapterFindNetworkAdapter = adRequestParameters.getAdsType().findNetworkAdapter(ad);
            if (networkAdapterFindNetworkAdapter == null) {
                ab0Var.k(eb0.d("NetworkAdapter"));
            } else {
                ab0Var.l(new AdResponse(adRequestParameters, networkAdUnitManager, response, seatbid, bid, ad, networkAdapterFindNetworkAdapter));
            }
        } catch (Throwable th) {
            az5.i(th);
            ab0Var.k(eb0.e("Failed to process response", th));
        }
    }
}
