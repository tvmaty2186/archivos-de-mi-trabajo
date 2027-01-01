package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0939Dx extends AbstractC2676tX {
    public static byte[] A01;
    public final /* synthetic */ C1314Tb A00;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{5, 24, 15, 0, 12, 8, 2, 62, 18, 5, 10, 62, 13, 0, 24, 4, 19, 62, 2, 14, 15, 21, 4, 15, 21, 62, 9, 4, 8, 6, 9, 21, 12, 17, 6, 9, 5, 1, 11, 55, 27, 12, 3, 55, 4, 9, 17, 13, 26, 55, 11, 7, 6, 28, 13, 6, 28, 55, 31, 1, 12, 28, 0};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int dynamicWebViewWidth = getDynamicWebViewWidth();
        int dynamicWebViewHeight = getDynamicWebViewHeight();
        if (dynamicWebViewWidth <= 0 || dynamicWebViewHeight <= 0) {
            super.onMeasure(i2, i3);
            return;
        }
        float f = dynamicWebViewWidth / dynamicWebViewHeight;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            height = Integer.MAX_VALUE;
            width = viewGroup.getWidth() != 0 ? viewGroup.getWidth() : Integer.MAX_VALUE;
            if (viewGroup.getHeight() != 0) {
                height = viewGroup.getHeight();
            }
        }
        int iA00 = A00(dynamicWebViewWidth, width, i2);
        int iA01 = A00(dynamicWebViewHeight, height, i3);
        if ((z2 || z) && Math.abs((iA00 / iA01) - f) > 1.0E-7d) {
            boolean z3 = false;
            if (z2) {
                iA01 = (int) (iA00 / f);
                z3 = true;
            }
            if (!z3 && z) {
                iA00 = (int) (iA01 * f);
            }
        }
        setMeasuredDimension(iA00, iA01);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0939Dx(C1314Tb c1314Tb, C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A00 = c1314Tb;
        getSettings().setAllowFileAccess(true);
        setBackgroundColor(0);
    }

    private int A00(int i2, int i3, int i4) {
        int specMode = View.MeasureSpec.getMode(i4);
        int result = View.MeasureSpec.getSize(i4);
        switch (specMode) {
            case Integer.MIN_VALUE:
                return Math.min(Math.min(i2, result), i3);
            case 0:
                return Math.min(i2, i3);
            case 1073741824:
                return result;
            default:
                return i2;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2676tX
    public final WebChromeClient A0G() {
        return new C2271mu(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2676tX
    public final WebViewClient A0H() {
        return new C1958hl(this.A00);
    }

    private int getDynamicWebViewHeight() {
        return this.A00.A0E.A1x().optInt(A01(0, 32, 19));
    }

    private int getDynamicWebViewWidth() {
        return this.A00.A0E.A1x().optInt(A01(32, 31, 26));
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.A00.A04 != null) {
            this.A00.A04.AHL(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
