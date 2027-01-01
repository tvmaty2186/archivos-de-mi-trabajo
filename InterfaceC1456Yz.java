package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public interface InterfaceC1456Yz {
    public static final InterfaceC1456Yz A00 = new InterfaceC1456Yz() { // from class: com.facebook.ads.redexgen.X.Q7
        @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
        public final InterfaceC1452Yv[] A5w() {
            return AbstractC1455Yy.A00();
        }

        @Override // com.facebook.ads.redexgen.X.InterfaceC1456Yz
        public final /* synthetic */ InterfaceC1452Yv[] A5x(Uri uri, Map map) {
            return AbstractC1455Yy.A01(this, uri, map);
        }
    };

    InterfaceC1452Yv[] A5w();

    InterfaceC1452Yv[] A5x(Uri uri, Map<String, List<String>> map);
}
