package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1356Uu {
    public static String[] A04 = {"0vX", "6NY9hrINV0Z5FlYuF4FI3UvdvbDoQp5r", "EDbrjiPnPeOJCpHUSCdz4kDKdyaM7EAX", "SRvChzoAelcCw1", "1EOpazjw38zi", "4Y8ngmqa57FSPe", "1cMpp1AjuI7QRMLTBGOGdi01Kt1oNo6X", "RzlHtD1JWpQymBpZHQSfPfdlRM"};
    public final int A00;
    public final C1271Rk A01;
    public final long A02;
    public final CopyOnWriteArrayList<C1355Ut> A03;

    public C1356Uu() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public C1356Uu(CopyOnWriteArrayList<C1355Ut> copyOnWriteArrayList, int i2, C1271Rk c1271Rk, long j) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i2;
        this.A01 = c1271Rk;
        this.A02 = j;
    }

    private long A00(long j) {
        long jA0P = N1.A0P(j);
        if (jA0P == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long mediaTimeMs = this.A02;
        return mediaTimeMs + jA0P;
    }

    @MetaExoPlayerCustomization
    private final void A01(final Uc uc, final C1340Ue c1340Ue, final int i2) {
        for (C1355Ut c1355Ut : this.A03) {
            final InterfaceC1357Uv interfaceC1357Uv = c1355Ut.A01;
            N1.A1B(c1355Ut.A00, new Runnable() { // from class: com.facebook.ads.redexgen.X.Uq
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final C1356Uu A02(int i2, C1271Rk c1271Rk, long j) {
        return new C1356Uu(this.A03, i2, c1271Rk, j);
    }

    public final void A03(int i2, VC vc, int i3, Object obj, long j) {
        A0C(new C1340Ue(1, i2, vc, i3, obj, A00(j), C.TIME_UNSET));
    }

    public final void A04(Handler handler, InterfaceC1357Uv interfaceC1357Uv) {
        AbstractC1131Ln.A01(handler);
        AbstractC1131Ln.A01(interfaceC1357Uv);
        this.A03.add(new C1355Ut(handler, interfaceC1357Uv));
    }

    public final void A05(Uc uc, int i2, int i3, VC vc, int i4, Object obj, long j, long j2) {
        A09(uc, new C1340Ue(i2, i3, vc, i4, obj, A00(j), A00(j2)));
    }

    @MetaExoPlayerCustomization
    public final void A06(Uc uc, int i2, int i3, VC vc, int i4, Object obj, long j, long j2, int i5) {
        A01(uc, new C1340Ue(i2, i3, vc, i4, obj, A00(j), A00(j2)), i5);
    }

    public final void A07(Uc uc, int i2, int i3, VC vc, int i4, Object obj, long j, long j2, IOException iOException, boolean z) {
        A0A(uc, new C1340Ue(i2, i3, vc, i4, obj, A00(j), A00(j2)), iOException, z);
    }

    public final void A08(@MetaExoPlayerCustomization Uc uc, @MetaExoPlayerCustomization int i2, int i3, VC vc, int i4, Object obj, long j, long j2, Object obj2, Object obj3) {
        A0B(uc, new C1340Ue(i2, i3, vc, i4, obj, A00(j), A00(j2)), obj2, obj3);
    }

    public final void A09(final Uc uc, final C1340Ue c1340Ue) {
        for (C1355Ut c1355Ut : this.A03) {
            final InterfaceC1357Uv listener = c1355Ut.A01;
            N1.A1B(c1355Ut.A00, new Runnable() { // from class: com.facebook.ads.redexgen.X.Ur
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0E(listener, uc, c1340Ue);
                }
            });
        }
    }

    public final void A0A(final Uc uc, final C1340Ue c1340Ue, final IOException iOException, final boolean z) {
        Iterator<C1355Ut> it = this.A03.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A04[7].length() == 31) {
                throw new RuntimeException();
            }
            A04[2] = "oz6jN72mrVEJ84jwVsa80JdmUq2TtNhX";
            if (zHasNext) {
                C1355Ut next = it.next();
                final InterfaceC1357Uv interfaceC1357Uv = next.A01;
                N1.A1B(next.A00, new Runnable() { // from class: com.facebook.ads.redexgen.X.Um
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A02.A0F(interfaceC1357Uv, uc, c1340Ue, iOException, z);
                    }
                });
            } else {
                return;
            }
        }
    }

    public final void A0B(@MetaExoPlayerCustomization final Uc uc, @MetaExoPlayerCustomization final C1340Ue c1340Ue, final Object obj, final Object obj2) {
        for (C1355Ut c1355Ut : this.A03) {
            final InterfaceC1357Uv interfaceC1357Uv = c1355Ut.A01;
            N1.A1B(c1355Ut.A00, new Runnable() { // from class: com.facebook.ads.redexgen.X.Un
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0G(interfaceC1357Uv, uc, c1340Ue, obj, obj2);
                }
            });
        }
    }

    public final void A0C(final C1340Ue c1340Ue) {
        Iterator<C1355Ut> it = this.A03.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A04[4].length() == 10) {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[5] = "BPCliZ27Ak36vG";
            strArr[3] = "8XLyG4rB5BmC3z";
            if (zHasNext) {
                C1355Ut next = it.next();
                final InterfaceC1357Uv listener = next.A01;
                N1.A1B(next.A00, new Runnable() { // from class: com.facebook.ads.redexgen.X.Uo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A01.A0H(listener, c1340Ue);
                    }
                });
            } else {
                return;
            }
        }
    }

    public final void A0D(InterfaceC1357Uv interfaceC1357Uv) {
        for (C1355Ut listenerAndHandler : this.A03) {
            if (listenerAndHandler.A01 == interfaceC1357Uv) {
                this.A03.remove(listenerAndHandler);
            }
        }
    }

    public final /* synthetic */ void A0E(InterfaceC1357Uv interfaceC1357Uv, Uc uc, C1340Ue c1340Ue) {
        interfaceC1357Uv.AFe(this.A00, this.A01, uc, c1340Ue);
    }

    public final /* synthetic */ void A0F(InterfaceC1357Uv interfaceC1357Uv, Uc uc, C1340Ue c1340Ue, IOException iOException, boolean z) {
        interfaceC1357Uv.AFj(this.A00, this.A01, uc, c1340Ue, iOException, z);
    }

    public final /* synthetic */ void A0G(InterfaceC1357Uv interfaceC1357Uv, Uc uc, C1340Ue c1340Ue, Object obj, Object obj2) {
        interfaceC1357Uv.AFg(this.A00, this.A01, uc, c1340Ue, obj, obj2);
    }

    public final /* synthetic */ void A0H(InterfaceC1357Uv interfaceC1357Uv, C1340Ue c1340Ue) {
        interfaceC1357Uv.AEm(this.A00, this.A01, c1340Ue);
    }
}
