package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1342Ug implements InterfaceC1087Jt {
    public final C1351Up A00;

    @Deprecated
    public final C9P A01;
    public final C1346Uk A02;
    public final C1111Kr A03;

    @Deprecated
    public final C1343Uh A04;
    public final C1339Ud A05;
    public final String A06;
    public static final C1342Ug A08 = new C1103Kj().A05();
    public static final InterfaceC1086Js<C1342Ug> A07 = new InterfaceC1086Js() { // from class: com.facebook.ads.redexgen.X.Uw
        @Override // com.facebook.ads.redexgen.X.InterfaceC1086Js
        public final InterfaceC1087Jt A7F(Bundle bundle) {
            return C1342Ug.A00(bundle);
        }
    };

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C1342Ug A00(Bundle bundle) {
        String str = (String) AbstractC1131Ln.A01(bundle.getString(A02(0), ""));
        Bundle bundle2 = bundle.getBundle(A02(1));
        C1346Uk c1346Uk = bundle2 == null ? C1346Uk.A07 : (C1346Uk) C1346Uk.A06.A7F(bundle2);
        Bundle bundle3 = bundle.getBundle(A02(2));
        C1339Ud c1339Ud = bundle3 == null ? C1339Ud.A0Z : (C1339Ud) C1339Ud.A0Y.A7F(bundle3);
        Bundle bundle4 = bundle.getBundle(A02(3));
        return new C1342Ug(str, bundle4 == null ? C9P.A00 : (C9P) C1351Up.A05.A7F(bundle4), null, c1346Uk, c1339Ud);
    }

    public C1342Ug(String str, C9P c9p, C1343Uh c1343Uh, C1346Uk c1346Uk, C1339Ud c1339Ud) {
        this.A06 = str;
        this.A03 = c1343Uh;
        this.A04 = c1343Uh;
        this.A02 = c1346Uk;
        this.A05 = c1339Ud;
        this.A00 = c9p;
        this.A01 = c9p;
    }

    public static String A02(int i2) {
        return Integer.toString(i2, 36);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1342Ug)) {
            return false;
        }
        C1342Ug c1342Ug = (C1342Ug) obj;
        if (N1.A1E(this.A06, c1342Ug.A06) && this.A00.equals(c1342Ug.A00) && N1.A1E(this.A03, c1342Ug.A03) && N1.A1E(this.A02, c1342Ug.A02) && N1.A1E(this.A05, c1342Ug.A05)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A06.hashCode();
        int i2 = result * 31;
        int result2 = this.A03 != null ? this.A03.hashCode() : 0;
        int result3 = (((i2 + result2) * 31) + this.A02.hashCode()) * 31;
        int result4 = this.A00.hashCode();
        return ((result3 + result4) * 31) + this.A05.hashCode();
    }
}
