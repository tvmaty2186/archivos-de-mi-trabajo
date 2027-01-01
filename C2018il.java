package com.facebook.ads.redexgen.X;

import android.database.Observable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2018il extends Observable<AbstractC2019im> {
    public final void A00() {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2019im) this.mObservers.get(size)).A01();
        }
    }

    public final void A01(int i2, int i3) {
        A02(i2, i3, null);
    }

    public final void A02(int i2, int i3, Object obj) {
        for (int size = this.mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC2019im) this.mObservers.get(size)).A02(i2, i3, obj);
        }
    }
}
