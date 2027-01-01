package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2393ov {
    public static String[] A01 = {"vWOWhJ9TqiA1ty478f", "MWb8A3Nd6tPLcAimCp0hVAmYX6QHiaZm", "Xd3YBUkiMhOleC4V056rVyOXhinwtSii", "tT8mJINbcEXXPPmKiWyTepfA0JHaFg93", "WoudJsrKOqRuVhNYSdRTZjqc00A0B3WY", "YTheXaZSxrm1KPF5Yd", "huHeChgRkwF7QVPgKoMeW6tLhEc13T9K", "ASVM8zHOtJrSOKsDwpZwweqDqvgS8KFW"};
    public static final ThreadLocal<C2393ov> A02 = new ThreadLocal<>();
    public final C2376oe A00 = new C2376oe();

    public static C2376oe A00() {
        return A02().A00;
    }

    public static C2376oe A01(C2392ou c2392ou) {
        C2376oe currentStackTraces = new C2376oe(A00());
        currentStackTraces.add(c2392ou);
        return currentStackTraces;
    }

    public static C2393ov A02() {
        C2393ov c2393ov = A02.get();
        String[] strArr = A01;
        if (strArr[6].charAt(1) == strArr[2].charAt(1)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "JnfSkSuIf6osqUQGv4Nkh0Vi2QZsQFPV";
        strArr2[4] = "e9u3CRl6fKpCeCDR9nRPR0cml03xK1Bs";
        if (c2393ov == null) {
            C2393ov c2393ov2 = new C2393ov();
            A02.set(c2393ov2);
            return c2393ov2;
        }
        return c2393ov;
    }

    public static void A03(AbstractRunnableC2388oq abstractRunnableC2388oq) {
        C2376oe c2376oeA06 = abstractRunnableC2388oq.A06();
        if (c2376oeA06 != null) {
            C2376oe createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.addAll(c2376oeA06);
        }
    }

    public static void A04(AbstractRunnableC2388oq abstractRunnableC2388oq) {
        C2376oe c2376oeA06 = abstractRunnableC2388oq.A06();
        if (c2376oeA06 != null) {
            C2376oe createRunnableAsyncStackTrace = A02().A00;
            createRunnableAsyncStackTrace.removeAll(c2376oeA06);
        }
    }
}
