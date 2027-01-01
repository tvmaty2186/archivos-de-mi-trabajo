package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2164lA extends ContextWrapper {
    public final InterfaceC2166lC A00;
    public final AtomicReference<String> A01;

    public C2164lA(Context context, InterfaceC2166lC interfaceC2166lC) {
        super(context.getApplicationContext());
        this.A01 = new AtomicReference<>();
        this.A00 = interfaceC2166lC;
    }

    public final InterfaceC1713dj A00(C2164lA c2164lA) {
        return this.A00.A8n(c2164lA);
    }

    public final InterfaceC2159l3 A01() {
        return this.A00.A7r();
    }

    public final C1026Hh A02() {
        return this.A00.A9c(this);
    }

    public final InterfaceC2165lB A03() {
        return this.A00.A7e(this);
    }

    public final InterfaceC2167lD A04() {
        return this.A00.A8Y(this);
    }

    public final InterfaceC2169lF A05() {
        return this.A00.A9b(this);
    }

    public final InterfaceC2170lG A06() {
        return this.A00.A9s();
    }

    public final InterfaceC2181lR A07() {
        return this.A00.A8M(this);
    }

    public final InterfaceC2194le A08() {
        return this.A00.A8O(this);
    }

    public final C2225mA A09() {
        return this.A00.A9j();
    }

    public final InterfaceC2293nG A0A() {
        return this.A00.A7N(A02());
    }

    public final InterfaceC2305nS A0B() {
        return this.A00.A9d(A02());
    }

    public final String A0C() {
        return this.A01.get();
    }

    public final void A0D(String str) {
        this.A01.set(str);
    }
}
