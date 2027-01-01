package io.bidmachine.analytics.internal.G;

import defpackage.l2c;
import defpackage.m96;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[io.bidmachine.analytics.internal.p008g.a.values().length];
            try {
                iArr[io.bidmachine.analytics.internal.p008g.a.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.p008g.a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.p008g.a.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.p008g.a.NATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[io.bidmachine.analytics.internal.p008g.g.values().length];
            try {
                iArr2[io.bidmachine.analytics.internal.p008g.g.PRECISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[io.bidmachine.analytics.internal.p008g.g.ESTIMATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final long a(io.bidmachine.analytics.internal.p008g.c cVar) {
        return (cVar.c() - (cVar.c() % 1000)) - m96.d(cVar.d() * 1.0E12f);
    }

    public static final io.bidmachine.analytics.internal.G.a b(io.bidmachine.analytics.internal.p008g.c cVar) {
        return new io.bidmachine.analytics.internal.G.a(cVar.b(), cVar.f(), io.bidmachine.analytics.internal.I.g.a(new Date(cVar.c())), a(cVar.a()), a(cVar), a(cVar.e()));
    }

    private static final int a(io.bidmachine.analytics.internal.p008g.a aVar) {
        int i2 = a.$EnumSwitchMapping$0[aVar.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    if (i2 == 4) {
                        return 4;
                    }
                    l2c.g();
                    return 0;
                }
            }
        }
        return i3;
    }

    private static final int a(io.bidmachine.analytics.internal.p008g.g gVar) {
        int i2 = a.$EnumSwitchMapping$1[gVar.ordinal()];
        if (i2 == 1) {
            return 1;
        }
        if (i2 == 2) {
            return 2;
        }
        l2c.g();
        return 0;
    }
}
