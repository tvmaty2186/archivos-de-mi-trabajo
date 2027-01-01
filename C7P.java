package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.config.ExtrasKt;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C7P extends IY {
    public static String[] A02 = {"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", ExtrasKt.KISS_TYPE_COMIC_STR, "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};
    public AbstractC2013ig A00;
    public AbstractC2013ig A01;

    private int A00(AbstractC2029iw abstractC2029iw, View view, AbstractC2013ig abstractC2013ig) {
        int containerCenter;
        int iA0G = abstractC2013ig.A0G(view) + (abstractC2013ig.A0E(view) / 2);
        if (abstractC2029iw.A2s()) {
            int iA0B = abstractC2013ig.A0B();
            int childCenter = abstractC2013ig.A0C();
            containerCenter = iA0B + (childCenter / 2);
        } else {
            int childCenter2 = abstractC2013ig.A06();
            containerCenter = childCenter2 / 2;
        }
        return iA0G - containerCenter;
    }

    private View A01(AbstractC2029iw abstractC2029iw, AbstractC2013ig abstractC2013ig) {
        int childCenter;
        int iA1T = abstractC2029iw.A1T();
        if (iA1T == 0) {
            return null;
        }
        View view = null;
        if (abstractC2029iw.A2s()) {
            int iA0B = abstractC2013ig.A0B();
            int iA0C = abstractC2013ig.A0C();
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
            int childCount = iA0C / 2;
            childCenter = iA0B + childCount;
        } else {
            int childCount2 = abstractC2013ig.A06();
            childCenter = childCount2 / 2;
        }
        int i2 = Integer.MAX_VALUE;
        for (int absClosest = 0; absClosest < iA1T; absClosest++) {
            View viewA20 = abstractC2029iw.A20(absClosest);
            int iA0G = abstractC2013ig.A0G(viewA20);
            int childCount3 = abstractC2013ig.A0E(viewA20);
            int childCount4 = Math.abs((iA0G + (childCount3 / 2)) - childCenter);
            if (childCount4 < i2) {
                i2 = childCount4;
                view = viewA20;
            }
        }
        return view;
    }

    private View A02(AbstractC2029iw abstractC2029iw, AbstractC2013ig abstractC2013ig) {
        int iA1T = abstractC2029iw.A1T();
        if (iA1T == 0) {
            return null;
        }
        View closestChild = null;
        int childStart = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iA1T; i2++) {
            View viewA20 = abstractC2029iw.A20(i2);
            int childCount = abstractC2013ig.A0G(viewA20);
            if (childCount < childStart) {
                childStart = childCount;
                if (A02[3].length() != 1) {
                    throw new RuntimeException();
                }
                A02[3] = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                closestChild = viewA20;
            }
        }
        return closestChild;
    }

    private AbstractC2013ig A03(AbstractC2029iw abstractC2029iw) {
        if (this.A00 == null || this.A00.A02 != abstractC2029iw) {
            this.A00 = AbstractC2013ig.A00(abstractC2029iw);
        }
        return this.A00;
    }

    private AbstractC2013ig A04(AbstractC2029iw abstractC2029iw) {
        if (this.A01 == null || this.A01.A02 != abstractC2029iw) {
            this.A01 = AbstractC2013ig.A01(abstractC2029iw);
        }
        return this.A01;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.X.IY
    public final int A0C(AbstractC2029iw abstractC2029iw, int i2, int i3) {
        int centerPosition;
        boolean reverseLayout;
        int iA1W = abstractC2029iw.A1W();
        if (iA1W == 0) {
            return -1;
        }
        View viewA02 = null;
        if (abstractC2029iw.A2w()) {
            viewA02 = A02(abstractC2029iw, A04(abstractC2029iw));
        } else if (abstractC2029iw.A2v()) {
            AbstractC2013ig abstractC2013igA03 = A03(abstractC2029iw);
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo";
            viewA02 = A02(abstractC2029iw, abstractC2013igA03);
        }
        if (viewA02 == null || (centerPosition = abstractC2029iw.A1o(viewA02)) == -1) {
            return -1;
        }
        if (abstractC2029iw.A2v()) {
            reverseLayout = i2 > 0;
        } else {
            reverseLayout = i3 > 0;
        }
        boolean z = false;
        if (abstractC2029iw instanceof InterfaceC2041j8) {
            int itemCount = iA1W - 1;
            PointF pointFA5f = ((InterfaceC2041j8) abstractC2029iw).A5f(itemCount);
            if (A02[3].length() != 1) {
                String[] strArr = A02;
                strArr[6] = "yuw4mNpzW34AqVSRehlxNeo";
                strArr[2] = "wkUUhZpWZ02e";
                if (pointFA5f != null) {
                    z = pointFA5f.x >= 0.0f || pointFA5f.y < 0.0f;
                }
            } else {
                A02[0] = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU";
                if (pointFA5f != null) {
                    z = pointFA5f.x >= 0.0f || pointFA5f.y < 0.0f;
                }
            }
        }
        if (z) {
            return reverseLayout ? centerPosition - 1 : centerPosition;
        }
        return reverseLayout ? centerPosition + 1 : centerPosition;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final View A0D(AbstractC2029iw abstractC2029iw) {
        if (abstractC2029iw.A2w()) {
            return A01(abstractC2029iw, A04(abstractC2029iw));
        }
        if (abstractC2029iw.A2v()) {
            return A01(abstractC2029iw, A03(abstractC2029iw));
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final J5 A0E(AbstractC2029iw abstractC2029iw) {
        if (!(abstractC2029iw instanceof InterfaceC2041j8)) {
            return null;
        }
        final Context context = super.A00.getContext();
        return new J5(context) { // from class: com.facebook.ads.redexgen.X.7Q
            @Override // com.facebook.ads.redexgen.X.J5, com.facebook.ads.redexgen.X.AbstractC2042j9
            public final void A0L(View view, C2044jB c2044jB, C2040j7 c2040j7) {
                int[] iArrA0H = this.A00.A0H(((IY) this.A00).A00.getLayoutManager(), view);
                if (iArrA0H != null) {
                    int time = iArrA0H[0];
                    int dy = iArrA0H[1];
                    int dx = A0S(Math.max(Math.abs(time), Math.abs(dy)));
                    if (dx > 0) {
                        c2040j7.A04(time, dy, dx, ((J5) this).A04);
                    }
                }
            }

            @Override // com.facebook.ads.redexgen.X.J5
            public final float A0P(DisplayMetrics displayMetrics) {
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // com.facebook.ads.redexgen.X.J5
            public final int A0R(int i2) {
                return Math.min(100, super.A0R(i2));
            }
        };
    }

    @Override // com.facebook.ads.redexgen.X.IY
    public final int[] A0H(AbstractC2029iw abstractC2029iw, View view) {
        int[] iArr = new int[2];
        if (abstractC2029iw.A2v()) {
            iArr[0] = A00(abstractC2029iw, view, A03(abstractC2029iw));
        } else {
            iArr[0] = 0;
        }
        boolean zA2w = abstractC2029iw.A2w();
        String[] strArr = A02;
        if (strArr[1].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (zA2w) {
            iArr[1] = A00(abstractC2029iw, view, A04(abstractC2029iw));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
