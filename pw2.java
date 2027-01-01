package defpackage;

import com.explorestack.protobuf.adcom.Ad;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class pw2 extends md {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw2(Ad ad) {
        super(ad);
        ad.getClass();
        lb0.R(this.b, ad.getDisplay().getEventList());
    }

    @Override // defpackage.md
    public boolean b() {
        Object obj = ((ConcurrentHashMap) a()).get("creativeAdm");
        return (obj instanceof CharSequence) && ((CharSequence) obj).length() > 0;
    }
}
