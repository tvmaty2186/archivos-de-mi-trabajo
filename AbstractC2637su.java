package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2637su {
    public static String[] A00 = {"Zuis3dFKWAyxoNTgkpIE", "xaeF0afSb05NpBFMZ5xygIdSc7B6iwCw", "tuXcYJ8v14ziTOmKAzHuhsdlRoVHn9j3", "t24s4vz84wAveoI9BHe2QhUA3xE4dBfz", "sxf", "FI50G0VJnQuwXuJuDwYc", "5PWp6wjoKKugmK0LDuyHf4PGYw4BDMr1", "wj6JTnHM3e62Gsc5OAfcHrHHUCE"};

    public static EnumC2641sy A00(LA la) {
        if (la.A3S()) {
            EnumC2641sy enumC2641sy = EnumC2641sy.A02;
            if (A00[1].charAt(6) != 'f') {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[3] = "tsfNGtRVOFLkJYhvis7QgxjEl1sSvMPv";
            strArr[2] = "t2hZdq9OrhuvmGB4XIpOOaypxtzR7Pvs";
            return enumC2641sy;
        }
        EnumC2641sy enumC2641sy2 = EnumC2641sy.A03;
        if (A00[7].length() != 27) {
            A00[4] = "F1XyKLOJKpSOH2buCniO7rGUMGJZoF";
            return enumC2641sy2;
        }
        String[] strArr2 = A00;
        strArr2[5] = "7lXEsjF1B1e2sZ4OSZaa";
        strArr2[0] = "uqPXzMY2O0is65aO24e9";
        return enumC2641sy2;
    }

    public static void A01(LA la, EnumC2638sv enumC2638sv, C1027Hi c1027Hi) {
        if (la.A3O()) {
            c1027Hi.A0F().ABu(enumC2638sv.name().toLowerCase(Locale.US));
        }
        if (la.A3S()) {
            c1027Hi.A0F().ABi(enumC2638sv.name().toLowerCase(Locale.US));
        }
    }

    public static void A02(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        c1027Hi.A0F().ABk(enumC2638sv.name().toLowerCase(Locale.US));
    }

    public static void A03(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        c1027Hi.A0F().ABw(enumC2638sv.name().toLowerCase(Locale.US));
    }

    public static void A04(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        c1027Hi.A0F().ACx(enumC2638sv.name().toLowerCase(Locale.US));
    }

    public static void A05(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        A02(c1027Hi, enumC2638sv);
    }

    public static void A06(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        A03(c1027Hi, enumC2638sv);
    }

    public static void A07(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        A04(c1027Hi, enumC2638sv);
    }

    public static void A08(C2301nO c2301nO, C1027Hi c1027Hi, InterfaceC2528r9 interfaceC2528r9, LA la, EnumC2638sv enumC2638sv) {
        if (c2301nO != null) {
            c2301nO.A04(EnumC2300nN.A0A, null);
        }
        if (la.A3O()) {
            c1027Hi.A0F().ABv(enumC2638sv.name().toLowerCase(Locale.US));
        }
        if (la.A3S()) {
            c1027Hi.A0F().ABj(enumC2638sv.name().toLowerCase(Locale.US));
        }
        if (AbstractC1889gb.A00(c1027Hi.A02()).A0O(c1027Hi.A02(), true)) {
            if (interfaceC2528r9 != null) {
                String strA37 = la.A37();
                if (A00[1].charAt(6) != 'f') {
                    throw new RuntimeException();
                }
                A00[4] = "4g3IauLO4jVP";
                interfaceC2528r9.ABW(strA37, la.A35());
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(la.A35().A00())) {
            C2416pK.A0P(new C2416pK(), c1027Hi, AbstractC2420pP.A00(la.A35().A00()), la.A37());
        }
    }
}
