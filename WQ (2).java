package com.facebook.ads.redexgen.X;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class WQ implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ WR A00;
    public final /* synthetic */ C08088h A01;

    public WQ(WR wr, C08088h c08088h) {
        this.A00 = wr;
        this.A01 = c08088h;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        this.A01.A0L();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        this.A01.A0L();
    }
}
