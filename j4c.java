package defpackage;

import android.text.TextUtils;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.AdsType;
import io.bidmachine.CreativeFormat;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j4c implements w10 {
    public final String a;
    public final String b;
    public final double c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f3366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CreativeFormat f3367i;
    public final HashMap j;

    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    public j4c(AdsType adsType, Response.Seatbid seatbid, Response.Seatbid.Bid bid, Ad ad, NetworkAdapter networkAdapter, AdExtension adExtension) {
        CreativeFormat creativeFormat;
        Map<String, String> clientParamsMap;
        this.a = bid.getId();
        this.b = seatbid.getSeat();
        this.c = bid.getPrice();
        this.d = bid.getDeal();
        this.e = ad.getId();
        this.f = bid.getCid();
        if (ad.getAdomainCount() > 0) {
        }
        HashMap map = new HashMap();
        if (adExtension != null) {
            try {
                map.putAll(adExtension.getCustomParamsMap());
            } catch (Exception unused) {
            }
        }
        this.j = map;
        this.g = networkAdapter.getKey();
        HeaderBiddingAd headerBiddingAdObtainHeaderBiddingAd = adsType.obtainHeaderBiddingAd(ad);
        HashMap map2 = new HashMap();
        if (headerBiddingAdObtainHeaderBiddingAd != null && (clientParamsMap = headerBiddingAdObtainHeaderBiddingAd.getClientParamsMap()) != null) {
            map2.putAll(clientParamsMap);
        }
        this.f3366h = map2;
        if (ad.hasDisplay()) {
            Ad.Display display = ad.getDisplay();
            if (display.hasBanner() || !TextUtils.isEmpty(display.getAdm())) {
                creativeFormat = CreativeFormat.Banner;
            } else if (display.hasNative()) {
                creativeFormat = CreativeFormat.Native;
            } else {
                creativeFormat = null;
            }
        } else if (ad.hasVideo()) {
            creativeFormat = CreativeFormat.Video;
        } else {
            creativeFormat = null;
        }
        this.f3367i = creativeFormat;
    }

    public final String toString() {
        return "id=" + this.a + ", demandSource=" + this.b + ", price=" + this.c + ", creativeId=" + this.e + ", cid=" + this.f;
    }
}
