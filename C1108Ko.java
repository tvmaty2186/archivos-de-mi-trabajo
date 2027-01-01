package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ko, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1108Ko implements InterfaceC2119kO {
    public static String[] A05 = {"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    public final /* synthetic */ LA A00;
    public final /* synthetic */ InterfaceC1836fk A01;
    public final /* synthetic */ C1837fl A02;
    public final /* synthetic */ C1027Hi A03;
    public final /* synthetic */ boolean A04;

    public C1108Ko(C1837fl c1837fl, C1027Hi c1027Hi, boolean z, LA la, InterfaceC1836fk interfaceC1836fk) {
        this.A02 = c1837fl;
        this.A03 = c1027Hi;
        this.A04 = z;
        this.A00 = la;
        this.A01 = interfaceC1836fk;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2119kO
    public final void ADt() {
        if (C2272mv.A1q(this.A03) && this.A04) {
            this.A02.A02.add(M1.A01(this.A03, this.A00, 1, new C1110Kq(this)));
            return;
        }
        InterfaceC1836fk interfaceC1836fk = this.A01;
        if (A05[2].length() != 19) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[5] = "X6BBoGIR5wPjpoFUlFYz";
        strArr[3] = "SlUPa0nBeexeGnx3tyWk";
        interfaceC1836fk.ADl();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2119kO
    public final void ADu() {
        this.A01.ADk(AdError.CACHE_ERROR);
    }
}
