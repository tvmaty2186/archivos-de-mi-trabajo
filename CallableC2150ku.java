package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ku, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2150ku implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C2155kz A01;

    public CallableC2150ku(C2155kz c2155kz, C2151kv c2151kv) {
        this.A01 = c2155kz;
        new Handler(Looper.getMainLooper()).post(new C1030Hl(this, c2155kz, c2151kv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C2151kv c2151kv) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1631cP c1631cPA06 = C1631cP.A06(this.A01.A04.A02());
        Uri uriA00 = AbstractC2420pP.A00(c2151kv.A08);
        long jA0Q = c2151kv.A00;
        if (jA0Q == -1) {
            jA0Q = C2272mv.A0Q(this.A01.A04);
        }
        c1631cPA06.A0I(uriA00, new C1029Hk(this, c2151kv, jA0Q, jCurrentTimeMillis), jA0Q);
    }
}
