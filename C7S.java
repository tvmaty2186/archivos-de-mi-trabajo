package com.facebook.ads.redexgen.X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C7S extends AbstractC1045Ia {
    public static TimeInterpolator A0B;
    public static String[] A0C = {"K3xavpXOVVnTPS8V8FmisIpuez1NdmFn", "QjoCrUVtXYT15qNhmppxWCsnlOvXMRWn", "HVYav4KnfeU3lAWSFDiSVAYelCZD7hW1", "SKhwmHHGUoQzTLK2kw5WKB1efbL3jYLm", "aZpNXGptJoOcjVlsPlgA0RFw1bcc4fI1", "y8DDj9eTKGlZyxtiH83YwnquX80t2qUq", "Eqht3urb", "PkOCx2w9GPXTa0iGANdHxOJetOGxrMw0"};
    public ArrayList<AbstractC2047jE> A0A = new ArrayList<>();
    public ArrayList<AbstractC2047jE> A07 = new ArrayList<>();
    public ArrayList<C2003iU> A09 = new ArrayList<>();
    public ArrayList<C2002iT> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC2047jE>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C2003iU>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C2002iT>> A03 = new ArrayList<>();
    public ArrayList<AbstractC2047jE> A00 = new ArrayList<>();
    public ArrayList<AbstractC2047jE> A04 = new ArrayList<>();
    public ArrayList<AbstractC2047jE> A06 = new ArrayList<>();
    public ArrayList<AbstractC2047jE> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final void A0H() {
        for (int size = this.A09.size() - 1; size >= 0; size--) {
            C2003iU c2003iU = this.A09.get(size);
            View view = c2003iU.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0U(c2003iU.A04);
            this.A09.remove(size);
        }
        for (int size2 = this.A0A.size() - 1; size2 >= 0; size2--) {
            A0V(this.A0A.get(size2));
            this.A0A.remove(size2);
        }
        for (int size3 = this.A07.size() - 1; size3 >= 0; size3--) {
            AbstractC2047jE abstractC2047jE = this.A07.get(size3);
            abstractC2047jE.A0H.setAlpha(1.0f);
            A0T(abstractC2047jE);
            this.A07.remove(size3);
        }
        for (int size4 = this.A08.size() - 1; size4 >= 0; size4--) {
            A00(this.A08.get(size4));
        }
        this.A08.clear();
        if (A0M()) {
            for (int size5 = this.A05.size() - 1; size5 >= 0; size5--) {
                ArrayList<C2003iU> arrayList = this.A05.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    C2003iU c2003iU2 = arrayList.get(size6);
                    View view2 = c2003iU2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0U(c2003iU2.A04);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.A05.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.A01.size() - 1; size7 >= 0; size7--) {
                ArrayList<AbstractC2047jE> arrayList2 = this.A01.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    AbstractC2047jE abstractC2047jE2 = arrayList2.get(size8);
                    abstractC2047jE2.A0H.setAlpha(1.0f);
                    A0T(abstractC2047jE2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.A01.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.A03.size() - 1; size9 >= 0; size9--) {
                ArrayList<C2002iT> arrayList3 = this.A03.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    A00(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.A03.remove(arrayList3);
                    }
                }
            }
            A03(this.A06);
            A03(this.A04);
            A03(this.A00);
            A03(this.A02);
            A0G();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final void A0I() {
        boolean z = !this.A0A.isEmpty();
        boolean z2 = !this.A09.isEmpty();
        boolean z3 = !this.A08.isEmpty();
        boolean z4 = !this.A07.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<AbstractC2047jE> it = this.A0A.iterator();
            while (it.hasNext()) {
                A01(it.next());
            }
            this.A0A.clear();
            if (z2) {
                ArrayList<C2003iU> arrayList = new ArrayList<>();
                arrayList.addAll(this.A09);
                this.A05.add(arrayList);
                this.A09.clear();
                RunnableC1994iL runnableC1994iL = new RunnableC1994iL(this, arrayList);
                if (z) {
                    AbstractC1949hb.A0E(arrayList.get(0).A04.A0H, runnableC1994iL, A0D());
                } else {
                    runnableC1994iL.run();
                }
            }
            if (z3) {
                ArrayList<C2002iT> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.A08);
                this.A03.add(arrayList2);
                this.A08.clear();
                RunnableC1995iM runnableC1995iM = new RunnableC1995iM(this, arrayList2);
                if (z) {
                    AbstractC1949hb.A0E(arrayList2.get(0).A05.A0H, runnableC1995iM, A0D());
                } else {
                    runnableC1995iM.run();
                }
            }
            if (z4) {
                ArrayList<AbstractC2047jE> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.A07);
                this.A01.add(arrayList3);
                this.A07.clear();
                RunnableC1996iN runnableC1996iN = new RunnableC1996iN(this, arrayList3);
                if (!z && !z2 && !z3) {
                    runnableC1996iN.run();
                    return;
                }
                if (A0C[0].charAt(3) == 'S') {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[4] = "oGS3g0YSOogxL8fDiPQ9wWzcLRV8E0qu";
                strArr[3] = "UwBhVdK7HoWqzQqehBBKiWd5H5AJwN9O";
                AbstractC1949hb.A0E(arrayList3.get(0).A0H, runnableC1996iN, Math.max(z2 ? A0C() : 0L, z3 ? A0B() : 0L) + (z ? A0D() : 0L));
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC1045Ia
    public final boolean A0Z(AbstractC2047jE abstractC2047jE, int i2, int i3, int i4, int i5) {
        View view = abstractC2047jE.A0H;
        int translationX = i2 + ((int) abstractC2047jE.A0H.getTranslationX());
        int translationY = i3 + ((int) abstractC2047jE.A0H.getTranslationY());
        A02(abstractC2047jE);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            A0U(abstractC2047jE);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.A09.add(new C2003iU(abstractC2047jE, translationX, translationY, i4, i5));
        return true;
    }

    private void A00(C2002iT c2002iT) {
        if (c2002iT.A05 != null) {
            A05(c2002iT, c2002iT.A05);
        }
        if (c2002iT.A04 != null) {
            A05(c2002iT, c2002iT.A04);
        }
    }

    private void A01(AbstractC2047jE abstractC2047jE) {
        View view = abstractC2047jE.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A06.add(abstractC2047jE);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.setDuration(A0D());
        animation.alpha(0.0f).setListener(new C1997iO(this, abstractC2047jE, viewPropertyAnimatorAnimate, view)).start();
    }

    private void A02(AbstractC2047jE abstractC2047jE) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC2047jE.A0H.animate().setInterpolator(A0B);
        A0L(abstractC2047jE);
    }

    private final void A03(List<AbstractC2047jE> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A04(List<C2002iT> list, AbstractC2047jE abstractC2047jE) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C2002iT changeInfo = list.get(size);
            if (A05(changeInfo, abstractC2047jE) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A05(C2002iT c2002iT, AbstractC2047jE abstractC2047jE) {
        boolean z = false;
        if (c2002iT.A04 == abstractC2047jE) {
            c2002iT.A04 = null;
        } else if (c2002iT.A05 == abstractC2047jE) {
            c2002iT.A05 = null;
            z = true;
        } else {
            return false;
        }
        abstractC2047jE.A0H.setAlpha(1.0f);
        abstractC2047jE.A0H.setTranslationX(0.0f);
        abstractC2047jE.A0H.setTranslationY(0.0f);
        A0W(abstractC2047jE, z);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final void A0L(AbstractC2047jE abstractC2047jE) {
        View view = abstractC2047jE.A0H;
        view.animate().cancel();
        for (int i2 = this.A09.size() - 1; i2 >= 0; i2--) {
            if (this.A09.get(i2).A04 == abstractC2047jE) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0U(abstractC2047jE);
                this.A09.remove(i2);
            }
        }
        A04(this.A08, abstractC2047jE);
        if (this.A0A.remove(abstractC2047jE)) {
            view.setAlpha(1.0f);
            A0V(abstractC2047jE);
        }
        if (this.A07.remove(abstractC2047jE)) {
            view.setAlpha(1.0f);
            A0T(abstractC2047jE);
        }
        for (int i3 = this.A03.size() - 1; i3 >= 0; i3--) {
            ArrayList<C2002iT> arrayList = this.A03.get(i3);
            A04(arrayList, abstractC2047jE);
            if (arrayList.isEmpty()) {
                this.A03.remove(i3);
            }
        }
        for (int j = this.A05.size() - 1; j >= 0; j--) {
            ArrayList<C2003iU> arrayList2 = this.A05.get(j);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                if (arrayList2.get(size).A04 == abstractC2047jE) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    String[] strArr = A0C;
                    String str = strArr[4];
                    String str2 = strArr[3];
                    int i4 = str.charAt(9);
                    if (i4 == str2.charAt(9)) {
                        A0C[1] = "ZnQkkSK02m4qlFQsfXGc8k1uWyp7aRL1";
                        A0U(abstractC2047jE);
                        arrayList2.remove(size);
                        if (!arrayList2.isEmpty()) {
                            break;
                        }
                        this.A05.remove(j);
                        break;
                    }
                    throw new RuntimeException();
                }
            }
        }
        int size2 = this.A01.size();
        if (A0C[0].charAt(3) == 'S') {
            throw new RuntimeException();
        }
        A0C[7] = "NHib0yCpDtVNZGbvtAXjIsv6RzrfBwwf";
        for (int i5 = size2 - 1; i5 >= 0; i5--) {
            ArrayList<AbstractC2047jE> arrayList3 = this.A01.get(i5);
            if (arrayList3.remove(abstractC2047jE)) {
                view.setAlpha(1.0f);
                A0T(abstractC2047jE);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(i5);
                }
            }
        }
        this.A06.remove(abstractC2047jE);
        this.A00.remove(abstractC2047jE);
        this.A02.remove(abstractC2047jE);
        this.A04.remove(abstractC2047jE);
        A0b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba A[RETURN, SYNTHETIC] */
    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0M() {
        ArrayList<ArrayList<C2002iT>> arrayList;
        if (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty()) {
            boolean zIsEmpty = this.A04.isEmpty();
            String[] strArr = A0C;
            if (strArr[2].charAt(18) != strArr[5].charAt(18)) {
                String[] strArr2 = A0C;
                strArr2[4] = "HATKbuX1ioRbKjbJza4uRkbMkwnilInw";
                strArr2[3] = "55W5G9gSwoJRpeM2nuMk9rdzPBhIsXI5";
                if (zIsEmpty && this.A06.isEmpty()) {
                    boolean zIsEmpty2 = this.A00.isEmpty();
                    String[] strArr3 = A0C;
                    if (strArr3[2].charAt(18) != strArr3[5].charAt(18)) {
                        A0C[7] = "PBqWGImhwZdo7IXQpaNFK9QlBHxMp4wk";
                        if (zIsEmpty2) {
                            if (this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty()) {
                                arrayList = this.A03;
                                if (A0C[7].charAt(30) != 'w') {
                                    throw new RuntimeException();
                                }
                                A0C[7] = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK";
                                if (!arrayList.isEmpty()) {
                                    return false;
                                }
                            }
                        }
                    } else if (zIsEmpty2) {
                        if (this.A02.isEmpty()) {
                            arrayList = this.A03;
                            if (A0C[7].charAt(30) != 'w') {
                                throw new RuntimeException();
                            }
                            A0C[7] = "80rjjAfjuSoUPBYOWBOUrC4mhnJBtDwK";
                            if (!arrayList.isEmpty()) {
                                return false;
                            }
                        }
                    }
                }
            } else {
                throw new RuntimeException();
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2025is
    public final boolean A0S(AbstractC2047jE abstractC2047jE, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0S(abstractC2047jE, payloads);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1045Ia
    public final boolean A0X(AbstractC2047jE abstractC2047jE) {
        A02(abstractC2047jE);
        abstractC2047jE.A0H.setAlpha(0.0f);
        this.A07.add(abstractC2047jE);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1045Ia
    public final boolean A0Y(AbstractC2047jE abstractC2047jE) {
        A02(abstractC2047jE);
        this.A0A.add(abstractC2047jE);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1045Ia
    public final boolean A0a(AbstractC2047jE abstractC2047jE, AbstractC2047jE abstractC2047jE2, int i2, int i3, int i4, int i5) {
        if (abstractC2047jE == abstractC2047jE2) {
            return A0Z(abstractC2047jE, i2, i3, i4, i5);
        }
        float translationX = abstractC2047jE.A0H.getTranslationX();
        float translationY = abstractC2047jE.A0H.getTranslationY();
        float prevTranslationY = abstractC2047jE.A0H.getAlpha();
        A02(abstractC2047jE);
        float prevTranslationX = i4 - i2;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i5 - i3;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC2047jE.A0H.setTranslationX(translationX);
        abstractC2047jE.A0H.setTranslationY(translationY);
        abstractC2047jE.A0H.setAlpha(prevTranslationY);
        if (abstractC2047jE2 != null) {
            A02(abstractC2047jE2);
            float prevTranslationX3 = -deltaY;
            abstractC2047jE2.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC2047jE2.A0H.setTranslationY(prevTranslationX4);
            abstractC2047jE2.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C2002iT(abstractC2047jE, abstractC2047jE2, i2, i3, i4, i5));
        return true;
    }

    public final void A0b() {
        if (!A0M()) {
            A0G();
        }
    }

    public final void A0c(C2002iT c2002iT) {
        View view;
        AbstractC2047jE holder = c2002iT.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC2047jE holder2 = c2002iT.A04;
        View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A0B());
            this.A02.add(c2002iT.A05);
            oldViewAnim.translationX(c2002iT.A02 - c2002iT.A00);
            oldViewAnim.translationY(c2002iT.A03 - c2002iT.A01);
            oldViewAnim.alpha(0.0f).setListener(new C2000iR(this, c2002iT, oldViewAnim, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A02.add(c2002iT.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(A0B()).alpha(1.0f).setListener(new C2001iS(this, c2002iT, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public final void A0d(AbstractC2047jE abstractC2047jE) {
        View view = abstractC2047jE.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A00.add(abstractC2047jE);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A0A());
        animation.setListener(new C1998iP(this, abstractC2047jE, view, viewPropertyAnimatorAnimate)).start();
    }

    public final void A0e(AbstractC2047jE abstractC2047jE, int i2, int i3, int i4, int i5) {
        View view = abstractC2047jE.A0H;
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i7 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A04.add(abstractC2047jE);
        viewPropertyAnimatorAnimate.setDuration(A0C()).setListener(new C1999iQ(this, abstractC2047jE, i6, view, i7, viewPropertyAnimatorAnimate)).start();
    }
}
