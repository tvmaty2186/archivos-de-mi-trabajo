package io.bidmachine;

import defpackage.a91;
import defpackage.ak0;
import defpackage.eb0;
import defpackage.j4c;
import defpackage.rya;
import defpackage.zj0;
import io.bidmachine.util.SystemComponent;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g extends SimpleAdProcessCallback {
    public AdCridThreadHandler a;
    public final /* synthetic */ BidMachineAd b;

    public g(BidMachineAd bidMachineAd) {
        this.b = bidMachineAd;
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processClickVerified(SystemComponent systemComponent, a91 a91Var) {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() > BidMachineAd.d.d.ordinal()) {
            return;
        }
        bidMachineAd.log("processClickVerified");
        rya.l(new ak0(this, 2));
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processClosed() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() <= BidMachineAd.d.d.ordinal() && bidMachineAd.isCloseTracked.compareAndSet(false, true)) {
            bidMachineAd.log("processClosed (" + bidMachineAd.isFinishTracked.get() + ")");
            rya.l(new Runnable() { // from class: io.bidmachine.f
                @Override // java.lang.Runnable
                public final void run() {
                    BidMachineAd bidMachineAd2 = this.a.b;
                    AdListener adListener = bidMachineAd2.listener;
                    if (adListener != null && (adListener instanceof AdFullScreenListener)) {
                        bidMachineAd2.log("notify AdClosed");
                        ((AdFullScreenListener) adListener).onAdClosed(bidMachineAd2, bidMachineAd2.isFinishTracked.get());
                    }
                    if (bidMachineAd2.isDuplicateShowDisabled()) {
                        bidMachineAd2.log("duplicate showing is disabled, starting destroy internally");
                        bidMachineAd2.destroy();
                    }
                }
            });
        }
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processDestroy() {
        BidMachineAd bidMachineAd = this.b;
        bidMachineAd.log("destroy requested");
        bidMachineAd.currentState = BidMachineAd.d.f;
        AdResponse adResponse = bidMachineAd.getAdResponse();
        if (adResponse != null) {
            adResponse.removeCallback(this);
        }
        bidMachineAd.destroyAdRequest();
        AdCridThreadHandler adCridThreadHandler = this.a;
        if (adCridThreadHandler != null) {
            adCridThreadHandler.destroy();
        }
        this.a = null;
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processExpired() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() > BidMachineAd.d.d.ordinal()) {
            return;
        }
        bidMachineAd.log("processExpired");
        bidMachineAd.currentState = BidMachineAd.d.g;
        rya.l(new ak0(this, 4));
        AdCridThreadHandler adCridThreadHandler = this.a;
        if (adCridThreadHandler != null) {
            adCridThreadHandler.destroy();
        }
        this.a = null;
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processFillAd() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() > BidMachineAd.d.d.ordinal()) {
            return;
        }
        bidMachineAd.log("processFillAd");
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processFinished() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() <= BidMachineAd.d.d.ordinal() && bidMachineAd.isFinishTracked.compareAndSet(false, true)) {
            bidMachineAd.log("processFinished");
            rya.l(new ak0(this, 3));
        }
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processLoadFail(eb0 eb0Var) {
        BidMachineAd bidMachineAd = this.b;
        bidMachineAd.log("processLoadFail - " + eb0Var);
        bidMachineAd.currentState = BidMachineAd.d.e;
        rya.l(new zj0(this, eb0Var, 1));
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processLoadSuccess() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() > BidMachineAd.d.c.ordinal()) {
            return;
        }
        bidMachineAd.log("processLoadSuccess");
        bidMachineAd.currentState = BidMachineAd.d.d;
        rya.l(new ak0(this, 0));
        AdResponse adResponse = bidMachineAd.getAdResponse();
        if (adResponse != null) {
            AdCridThreadHandler adCridThreadHandler = this.a;
            if (adCridThreadHandler != null) {
                adCridThreadHandler.destroy();
            }
            if (adResponse.isCridMonitoringEnabled) {
                this.a = new AdCridThreadHandler(((j4c) adResponse.getAuctionResult()).e);
            }
        }
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processShowFail(eb0 eb0Var) {
        this.b.log("processShowFail - " + eb0Var);
        rya.l(new zj0(this, eb0Var, 0));
    }

    @Override // io.bidmachine.SimpleAdProcessCallback, io.bidmachine.AdProcessCallback
    public final void processShown() {
        BidMachineAd bidMachineAd = this.b;
        if (bidMachineAd.currentState.ordinal() > BidMachineAd.d.d.ordinal()) {
            return;
        }
        bidMachineAd.log("processShown");
        rya.l(new ak0(this, 1));
    }
}
