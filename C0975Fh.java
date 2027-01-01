package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0975Fh implements InterfaceC2438ph {
    public static String[] A02 = {"loUGRX1wFwfO8pi8DgxPrGsPJe85sO42", "t9Fx4", "3oarn8HbUVUj6u6EULIVhfy23k9jn", "", "MOoTM", "MayuUyWiOMYLrKJeDUJbe9Zh46", "X9niQtR04keYRbnSLMpJZHmvyyUcrdIf", "5gFPyDfRsmHweMwy7A1yA2IFiPZ"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC0974Fg A01;

    public C0975Fh(AbstractC0974Fg abstractC0974Fg, int i2) {
        this.A01 = abstractC0974Fg;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2438ph
    public final void AET() {
        this.A01.A05 = false;
        this.A01.A0h();
        this.A01.A0H.setToolbarActionMode(this.A01.getCloseButtonStyle());
        if (this.A01.A09) {
            C1883gV c1883gV = this.A01.A08;
            if (A02[2].length() == 15) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[7] = "KtnVXPQG8pyake3V1oVxr2XzOzf";
            strArr[3] = "";
            if (c1883gV != null) {
                this.A01.A08.A06();
                this.A01.A0C.A5C(new FG().A7L());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2438ph
    public final void AGb(float f) {
        this.A01.A0H.setProgress(100.0f * (1.0f - (f / this.A00)));
    }
}
