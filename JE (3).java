package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class JE implements InterfaceC1980i7 {
    public final /* synthetic */ C7T A00;
    public final /* synthetic */ C1975i2 A01;

    public JE(C7T c7t, C1975i2 c1975i2) {
        this.A00 = c7t;
        this.A01 = c1975i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1980i7
    public final Object A5p(int i2) {
        C1973i0 compatInfo = this.A01.A00(i2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1980i7
    public final List<Object> A77(String str, int i2) {
        List<C1973i0> listA03 = this.A01.A03(str, i2);
        if (listA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = listA03.size();
        for (int i3 = 0; i3 < infoCount; i3++) {
            arrayList.add(listA03.get(i3).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1980i7
    public final Object A78(int i2) {
        C1973i0 compatInfo = this.A01.A01(i2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1980i7
    public final boolean AI8(int i2, int i3, Bundle bundle) {
        return this.A01.A04(i2, i3, bundle);
    }
}
