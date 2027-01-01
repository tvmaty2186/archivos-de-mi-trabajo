package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.text.Cue;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1318Tf implements InterfaceC1087Jt {
    public final long A00;

    @MetaExoPlayerCustomization
    public final List<C1320Th> A01;
    public static final C1318Tf A03 = new C1318Tf(XR.A01(), 0);
    public static final String A04 = N1.A0h(0);
    public static final String A05 = N1.A0h(1);
    public static final InterfaceC1086Js<C1318Tf> A02 = new InterfaceC1086Js() { // from class: com.facebook.ads.redexgen.X.Tg
        @Override // com.facebook.ads.redexgen.X.InterfaceC1086Js
        public final InterfaceC1087Jt A7F(Bundle bundle) {
            return C1318Tf.A00(bundle);
        }
    };

    @MetaExoPlayerCustomization
    public C1318Tf(List<C1320Th> list, long j) {
        this.A01 = XR.A03((C1320Th[]) list.toArray(new C1320Th[0]));
        this.A00 = j;
    }

    public static final C1318Tf A00(Bundle bundle) {
        List listA01;
        List<Cue> cues = bundle.getParcelableArrayList(A04);
        if (cues == null) {
            listA01 = XR.A01();
        } else {
            listA01 = C1137Lt.A01(C1320Th.A0I, cues);
        }
        return new C1318Tf(listA01, bundle.getLong(A05));
    }
}
