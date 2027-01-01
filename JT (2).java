package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JT implements InterfaceC1901go {
    private C1902gp A00(InterfaceC1900gn interfaceC1900gn) {
        return (C1902gp) interfaceC1900gn.A7o();
    }

    public final void A01(InterfaceC1900gn interfaceC1900gn) {
        if (!interfaceC1900gn.AA4()) {
            interfaceC1900gn.AL3(0, 0, 0, 0);
            return;
        }
        float fA94 = A94(interfaceC1900gn);
        float fA9U = A9U(interfaceC1900gn);
        float elevation = AbstractC1904gr.A00(fA94, fA9U, interfaceC1900gn.A9T());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = AbstractC1904gr.A01(fA94, fA9U, interfaceC1900gn.A9T());
        int iCeil = (int) Math.ceil(elevation2);
        interfaceC1900gn.AL3(vPadding, iCeil, vPadding, iCeil);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final ColorStateList A7b(InterfaceC1900gn interfaceC1900gn) {
        return A00(interfaceC1900gn).A05();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final float A8W(InterfaceC1900gn interfaceC1900gn) {
        return interfaceC1900gn.A7p().getElevation();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final float A94(InterfaceC1900gn interfaceC1900gn) {
        return A00(interfaceC1900gn).A03();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final float A9A(InterfaceC1900gn interfaceC1900gn) {
        return A9U(interfaceC1900gn) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final float A9B(InterfaceC1900gn interfaceC1900gn) {
        return A9U(interfaceC1900gn) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final float A9U(InterfaceC1900gn interfaceC1900gn) {
        return A00(interfaceC1900gn).A04();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AAs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AAu(InterfaceC1900gn interfaceC1900gn, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C1902gp background = new C1902gp(colorStateList, f);
        interfaceC1900gn.AKc(background);
        View view = interfaceC1900gn.A7p();
        view.setClipToOutline(true);
        view.setElevation(f2);
        AKp(interfaceC1900gn, f3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AEQ(InterfaceC1900gn interfaceC1900gn) {
        AKp(interfaceC1900gn, A94(interfaceC1900gn));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AGY(InterfaceC1900gn interfaceC1900gn) {
        AKp(interfaceC1900gn, A94(interfaceC1900gn));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AKb(InterfaceC1900gn interfaceC1900gn, ColorStateList colorStateList) {
        A00(interfaceC1900gn).A08(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AKh(InterfaceC1900gn interfaceC1900gn, float f) {
        interfaceC1900gn.A7p().setElevation(f);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AKp(InterfaceC1900gn interfaceC1900gn, float f) {
        A00(interfaceC1900gn).A07(f, interfaceC1900gn.AA4(), interfaceC1900gn.A9T());
        A01(interfaceC1900gn);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1901go
    public final void AL1(InterfaceC1900gn interfaceC1900gn, float f) {
        A00(interfaceC1900gn).A06(f);
    }
}
