package com.facebook.ads.redexgen.X;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2004iV implements Comparator<C2005iW> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C2005iW c2005iW, C2005iW c2005iW2) {
        if ((c2005iW.A03 == null) != (c2005iW2.A03 == null)) {
            return c2005iW.A03 == null ? 1 : -1;
        }
        if (c2005iW.A04 != c2005iW2.A04) {
            return c2005iW.A04 ? -1 : 1;
        }
        int i2 = c2005iW2.A02 - c2005iW.A02;
        if (i2 != 0) {
            return i2;
        }
        int i3 = c2005iW.A00;
        int deltaViewVelocity = c2005iW2.A00;
        int i4 = i3 - deltaViewVelocity;
        if (i4 != 0) {
            return i4;
        }
        return 0;
    }
}
