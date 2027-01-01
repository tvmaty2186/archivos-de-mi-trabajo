package com.tapjoy.internal;

import android.os.SystemClock;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyLog;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements Observer, TJPlacementListener {
    public final g2 a;
    public volatile boolean b;
    public TJPlacement c;
    public final /* synthetic */ l0 d;

    public k0(l0 l0Var) {
        g2 g2Var = new g2(10000L);
        this.d = l0Var;
        this.a = g2Var;
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                g2 g2Var = this.a;
                g2Var.getClass();
                try {
                    if (SystemClock.elapsedRealtime() - g2Var.b <= g2Var.a) {
                        if (!TapjoyConnectCore.getInstance().isConnected()) {
                            o oVar = p.a;
                            oVar.addObserver(this);
                            if (!TapjoyConnectCore.getInstance().isConnected()) {
                                return;
                            } else {
                                oVar.deleteObserver(this);
                            }
                        }
                        TJPlacement tJPlacement = this.c;
                        if (tJPlacement == null) {
                            if (!this.d.a()) {
                                a("Cannot request");
                                return;
                            }
                            TJPlacement tJPlacementA = this.d.a(TapjoyConnectCore.getInstance().getContext(), this);
                            this.c = tJPlacementA;
                            tJPlacementA.requestContent();
                            return;
                        }
                        if (tJPlacement.isContentReady()) {
                            this.d.getClass();
                            if (TapjoyConnectCore.getInstance().isViewOpen()) {
                                o oVar2 = p.d;
                                oVar2.addObserver(this);
                                if (TapjoyConnectCore.getInstance().isViewOpen()) {
                                    return;
                                } else {
                                    oVar2.deleteObserver(this);
                                }
                            }
                            this.c.showContent();
                            a(null);
                            return;
                        }
                        return;
                    }
                } catch (NullPointerException unused) {
                }
                a("Timed out");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentReady(TJPlacement tJPlacement) {
        a();
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        a(tJError.message);
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        a();
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentDismiss(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentShow(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestSuccess(TJPlacement tJPlacement) {
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
    }

    public final void a(String str) {
        synchronized (this) {
            try {
                String strB = this.d.b();
                if (str == null) {
                    TapjoyLog.d("Placement " + strB + " is presented now");
                } else {
                    TapjoyLog.d("Cannot show placement " + strB + " now (" + str + ")");
                }
                this.b = true;
                this.c = null;
                p.a.deleteObserver(this);
                p.d.deleteObserver(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d.a(this);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i2) {
    }
}
