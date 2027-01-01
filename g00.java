package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class g00 {
    public static final int a = Color.parseColor("#B4FFFFFF");
    public static final int b;
    public static final IabElementStyle c;
    public static final IabElementStyle d;
    public static final IabElementStyle e;
    public static final IabElementStyle f;
    public static final IabElementStyle g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final IabElementStyle f2815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final IabElementStyle f2816i;
    public static final IabElementStyle j;
    public static final IabElementStyle k;
    public static final IabElementStyle l;
    public static final IabElementStyle m;
    public static final IabElementStyle n;
    public static final IabElementStyle o;

    static {
        Color.parseColor("#5c000000");
        b = Color.parseColor("#52000000");
        IabElementStyle iabElementStyle = new IabElementStyle();
        c = iabElementStyle;
        iabElementStyle.setHorizontalPosition(5);
        iabElementStyle.setVerticalPosition(48);
        Float fValueOf = Float.valueOf(2.0f);
        iabElementStyle.setStrokeWidth(fValueOf);
        iabElementStyle.setStyle("cross");
        iabElementStyle.setMargin(8, 8, 8, 8);
        Float fValueOf2 = Float.valueOf(30.0f);
        iabElementStyle.setWidth(fValueOf2);
        iabElementStyle.setHeight(fValueOf2);
        Float fValueOf3 = Float.valueOf(3.0f);
        iabElementStyle.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle2 = new IabElementStyle();
        iabElementStyle2.setHorizontalPosition(5);
        iabElementStyle2.setVerticalPosition(48);
        iabElementStyle2.setStrokeWidth(fValueOf);
        iabElementStyle2.setStyle("skip");
        iabElementStyle2.setMargin(8, 8, 8, 8);
        iabElementStyle2.setWidth(fValueOf2);
        iabElementStyle2.setHeight(fValueOf2);
        iabElementStyle2.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle3 = new IabElementStyle();
        f = iabElementStyle3;
        iabElementStyle3.setHorizontalPosition(5);
        iabElementStyle3.setVerticalPosition(48);
        iabElementStyle3.setStrokeWidth(fValueOf);
        iabElementStyle3.setStyle("circular");
        iabElementStyle3.setMargin(8, 8, 8, 8);
        iabElementStyle3.setWidth(fValueOf2);
        iabElementStyle3.setHeight(fValueOf2);
        iabElementStyle3.setFontStyle(1);
        iabElementStyle3.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle4 = new IabElementStyle();
        g = iabElementStyle4;
        iabElementStyle4.setHorizontalPosition(5);
        iabElementStyle4.setVerticalPosition(48);
        Float fValueOf4 = Float.valueOf(16.0f);
        iabElementStyle4.setFontSize(fValueOf4);
        iabElementStyle4.setStrokeWidth(fValueOf);
        iabElementStyle4.setPadding(12, 2, 12, 2);
        iabElementStyle4.setContent("%1.0f%");
        iabElementStyle4.setStyle("text");
        iabElementStyle4.setMargin(8, 8, 8, 8);
        iabElementStyle4.setFontStyle(1);
        iabElementStyle4.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle5 = new IabElementStyle();
        e = iabElementStyle5;
        iabElementStyle5.setHorizontalPosition(3);
        iabElementStyle5.setVerticalPosition(48);
        iabElementStyle5.setStrokeWidth(fValueOf);
        iabElementStyle5.setMargin(8, 8, 8, 8);
        iabElementStyle5.setWidth(fValueOf2);
        iabElementStyle5.setHeight(fValueOf2);
        iabElementStyle5.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle6 = new IabElementStyle();
        d = iabElementStyle6;
        iabElementStyle6.setHorizontalPosition(17);
        iabElementStyle6.setVerticalPosition(48);
        iabElementStyle6.setStrokeWidth(fValueOf);
        iabElementStyle6.setMargin(8, 8, 8, 8);
        iabElementStyle6.setWidth(fValueOf2);
        iabElementStyle6.setHeight(fValueOf2);
        iabElementStyle6.setVisible(Boolean.FALSE);
        iabElementStyle6.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle7 = new IabElementStyle();
        l = iabElementStyle7;
        iabElementStyle7.setHorizontalPosition(17);
        iabElementStyle7.setVerticalPosition(80);
        iabElementStyle7.setFillColor(0);
        iabElementStyle7.setStrokeWidth(fValueOf3);
        iabElementStyle7.setWidth(-1);
        iabElementStyle7.setHeight(3);
        iabElementStyle7.setStyle("linear");
        iabElementStyle7.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle8 = new IabElementStyle();
        k = iabElementStyle8;
        iabElementStyle8.setHorizontalPosition(17);
        iabElementStyle8.setVerticalPosition(80);
        iabElementStyle8.setFontSize(fValueOf4);
        iabElementStyle8.setStrokeWidth(fValueOf);
        iabElementStyle8.setPadding(12, 2, 12, 2);
        iabElementStyle8.setContent("%1.0f%");
        iabElementStyle8.setStyle("text");
        iabElementStyle8.setMargin(3, 3, 3, 3);
        iabElementStyle8.setFontStyle(1);
        iabElementStyle8.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle9 = new IabElementStyle();
        m = iabElementStyle9;
        iabElementStyle9.setHorizontalPosition(17);
        iabElementStyle9.setVerticalPosition(80);
        iabElementStyle9.setStrokeWidth(fValueOf);
        iabElementStyle9.setOutlined(Boolean.TRUE);
        iabElementStyle9.setStyle("circular");
        iabElementStyle9.setMargin(8, 8, 8, 8);
        iabElementStyle9.setWidth(fValueOf2);
        iabElementStyle9.setHeight(fValueOf2);
        iabElementStyle9.setFontStyle(1);
        iabElementStyle9.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle10 = new IabElementStyle();
        f2815h = iabElementStyle10;
        iabElementStyle10.setHorizontalPosition(5);
        iabElementStyle10.setVerticalPosition(80);
        iabElementStyle10.setFontSize(fValueOf4);
        iabElementStyle10.setStrokeWidth(fValueOf);
        iabElementStyle10.setPadding(16, 6, 16, 6);
        iabElementStyle10.setStyle("text");
        iabElementStyle10.setMargin(3, 3, 3, 3);
        iabElementStyle10.setFontStyle(1);
        iabElementStyle10.setHideAfter(fValueOf3);
        IabElementStyle iabElementStyle11 = new IabElementStyle();
        f2816i = iabElementStyle11;
        iabElementStyle11.setHorizontalPosition(17);
        iabElementStyle11.setVerticalPosition(80);
        iabElementStyle11.setFillColor(0);
        iabElementStyle11.setMargin(3, 3, 3, 3);
        IabElementStyle iabElementStyle12 = new IabElementStyle(iabElementStyle11);
        j = iabElementStyle12;
        iabElementStyle12.setMargin(0, 0, 0, 0);
        IabElementStyle iabElementStyle13 = new IabElementStyle();
        n = iabElementStyle13;
        iabElementStyle13.setHorizontalPosition(1);
        iabElementStyle13.setVerticalPosition(16);
        iabElementStyle13.setPadding(8, 8, 8, 8);
        iabElementStyle13.setStrokeWidth(fValueOf3);
        iabElementStyle13.setWidth(48);
        iabElementStyle13.setHeight(48);
        IabElementStyle iabElementStyle14 = new IabElementStyle();
        o = iabElementStyle14;
        iabElementStyle14.setHorizontalPosition(3);
        iabElementStyle14.setVerticalPosition(48);
        iabElementStyle14.setFillColor(-16777216);
        iabElementStyle14.setStyle("fullscreen");
    }

    public static Bitmap a(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static IabElementStyle b(IabElementStyle iabElementStyle) {
        IabElementStyle iabElementStyle2 = c;
        if (iabElementStyle == null || !("crossfill".equals(iabElementStyle.getStyle()) || "skipfill".equals(iabElementStyle.getStyle()))) {
            return iabElementStyle2;
        }
        IabElementStyle iabElementStyle3 = new IabElementStyle();
        iabElementStyle3.setOutlined(Boolean.TRUE);
        return iabElementStyle2.copyWith(iabElementStyle3);
    }
}
