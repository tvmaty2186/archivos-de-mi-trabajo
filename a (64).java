package io.bidmachine;

import android.content.Context;
import defpackage.az5;
import defpackage.de;
import defpackage.eb0;
import io.bidmachine.protobuf.ResponsePayload;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ AdRequest b;

    public a(AdRequest adRequest, Context context) {
        this.b = adRequest;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdRequest<?, ?, ?> adRequest = this.b;
        try {
            adRequest.cancel();
            adRequest.unsubscribeTimeOut();
            AdResponse adResponse = adRequest.adResponse;
            if (adResponse != null) {
                adResponse.detachAdRequest(adRequest);
                adRequest.adResponse = null;
            }
            ((AdRequest) adRequest).isApiRequestCanceled.set(false);
            ((AdRequest) adRequest).isApiRequestCompleted.set(false);
            adRequest.subscribeTimeOut();
            adRequest.log(new de(0));
            ((AdRequest) adRequest).trackingObject.eventStart(TrackEventType.AuctionRequest);
            ResponsePayload bidPayload = ((AdRequest) adRequest).adRequestParameters.getBidPayload();
            if (bidPayload != null) {
                adRequest.processBidPayload(bidPayload);
            } else {
                adRequest.processRequestObject(this.a);
            }
        } catch (Throwable th) {
            az5.i(th);
            adRequest.processRequestFail(eb0.e("Exception loading ad request", th));
        }
    }
}
