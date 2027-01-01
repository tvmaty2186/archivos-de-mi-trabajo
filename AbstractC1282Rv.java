package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1282Rv implements InterfaceC1345Uj {
    public Looper A00;
    public Timeline A01;
    public QD A02;
    public final ArrayList<InterfaceC1344Ui> A05 = new ArrayList<>(1);
    public final HashSet<InterfaceC1344Ui> A06 = new HashSet<>(1);
    public final C1356Uu A04 = new C1356Uu();
    public final C1276Rp A03 = new C1276Rp();

    public abstract void A09();

    public abstract void A0A(InterfaceC1177Ni interfaceC1177Ni);

    public final QD A00() {
        return (QD) AbstractC1131Ln.A02(this.A02);
    }

    public final C1276Rp A01(C1271Rk c1271Rk) {
        return this.A03.A00(0, c1271Rk);
    }

    public final C1356Uu A02(C1271Rk c1271Rk) {
        return this.A04.A02(0, c1271Rk, 0L);
    }

    public void A03() {
    }

    public void A04() {
    }

    public final void A05(Timeline timeline) {
        this.A01 = timeline;
        Iterator<InterfaceC1344Ui> it = this.A05.iterator();
        while (it.hasNext()) {
            it.next().AH8(this, timeline);
        }
    }

    public final void A06(InterfaceC1344Ui interfaceC1344Ui) {
        boolean z = !this.A06.isEmpty();
        this.A06.remove(interfaceC1344Ui);
        if (z) {
            boolean wasEnabled = this.A06.isEmpty();
            if (wasEnabled) {
                A03();
            }
        }
    }

    public final void A07(InterfaceC1344Ui interfaceC1344Ui) {
        AbstractC1131Ln.A01(this.A00);
        boolean zIsEmpty = this.A06.isEmpty();
        this.A06.add(interfaceC1344Ui);
        if (zIsEmpty) {
            A04();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    public final void A08(InterfaceC1344Ui interfaceC1344Ui, InterfaceC1177Ni interfaceC1177Ni, QD qd) {
        boolean z;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.A00;
        if (looper != null) {
            Looper looper2 = this.A00;
            if (looper2 == looperMyLooper) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        AbstractC1131Ln.A07(z);
        this.A02 = qd;
        Timeline timeline = this.A01;
        this.A05.add(interfaceC1344Ui);
        Looper looper3 = this.A00;
        if (looper3 == null) {
            this.A00 = looperMyLooper;
            this.A06.add(interfaceC1344Ui);
            A0A(interfaceC1177Ni);
        } else {
            if (timeline == null) {
                return;
            }
            A07(interfaceC1344Ui);
            interfaceC1344Ui.AH8(this, timeline);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void A4P(Handler handler, InterfaceC1357Uv interfaceC1357Uv) {
        AbstractC1131Ln.A01(handler);
        AbstractC1131Ln.A01(interfaceC1357Uv);
        this.A04.A04(handler, interfaceC1357Uv);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void AIK(InterfaceC1344Ui interfaceC1344Ui, InterfaceC1177Ni interfaceC1177Ni) {
        A08(interfaceC1344Ui, interfaceC1177Ni, QD.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void AIz(InterfaceC1344Ui interfaceC1344Ui) {
        this.A05.remove(interfaceC1344Ui);
        if (this.A05.isEmpty()) {
            this.A00 = null;
            this.A01 = null;
            this.A02 = null;
            this.A06.clear();
            A09();
            return;
        }
        A06(interfaceC1344Ui);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void AJj(InterfaceC1357Uv interfaceC1357Uv) {
        this.A04.A0D(interfaceC1357Uv);
    }
}
