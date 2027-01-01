package defpackage;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class t0c {
    public static HeaderBiddingAd a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Any any = (Any) it.next();
            if (any.is(HeaderBiddingAd.class)) {
                try {
                    return (HeaderBiddingAd) any.unpack(HeaderBiddingAd.class);
                } catch (InvalidProtocolBufferException e) {
                    az5.i(e);
                }
            }
        }
        return null;
    }

    public static HeaderBiddingAd b(Ad ad) {
        HeaderBiddingAd headerBiddingAdA = null;
        if (ad.hasDisplay()) {
            Ad.Display display = ad.getDisplay();
            headerBiddingAdA = display.hasBanner() ? a(display.getBanner().getExtProtoList()) : null;
            if (headerBiddingAdA == null && display.hasNative()) {
                headerBiddingAdA = a(display.getNative().getExtProtoList());
            }
        }
        return (headerBiddingAdA == null && ad.hasVideo()) ? a(ad.getVideo().getExtProtoList()) : headerBiddingAdA;
    }
}
