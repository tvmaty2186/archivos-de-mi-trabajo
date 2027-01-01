package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1276Rp {
    public final int A00;
    public final C1271Rk A01;
    public final CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> A02;

    public C1276Rp() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public C1276Rp(CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers, int i2, C1271Rk c1271Rk) {
        this.A02 = listenerAndHandlers;
        this.A00 = i2;
        this.A01 = c1271Rk;
    }

    public final C1276Rp A00(int i2, C1271Rk c1271Rk) {
        return new C1276Rp(this.A02, i2, c1271Rk);
    }
}
