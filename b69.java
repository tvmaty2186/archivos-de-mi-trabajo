package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b69 extends yzb {
    public final /* synthetic */ int t;
    public static final b69 u = new b69(0);
    public static final b69 v = new b69(1);
    public static final b69 w = new b69(2);
    public static final b69 x = new b69(3);
    public static final b69 y = new b69(4);
    public static final b69 z = new b69(5);
    public static final b69 A = new b69(6);
    public static final b69 B = new b69(7);
    public static final b69 C = new b69(8);
    public static final b69 D = new b69(9);

    public /* synthetic */ b69(int i2) {
        this.t = i2;
    }

    public final String toString() {
        switch (this.t) {
            case 0:
                return "start_inside";
            case 1:
                return TtmlNode.CENTER;
            case 2:
                return "center_crop";
            case 3:
                return "center_inside";
            case 4:
                return "fit_bottom_start";
            case 5:
                return "fit_center";
            case 6:
                return "fit_end";
            case 7:
                return "fit_start";
            case 8:
                return "fit_xy";
            default:
                return "focus_crop";
        }
    }

    @Override // defpackage.yzb
    public final void x(Matrix matrix, Rect rect, int i2, int i3, float f, float f2, float f3, float f4) {
        float fWidth;
        float f5;
        float fMax;
        float fMax2;
        switch (this.t) {
            case 0:
                matrix.getClass();
                rect.getClass();
                float fMin = Math.min(f3, f4);
                float f6 = fMin <= 1.0f ? fMin : 1.0f;
                float f7 = rect.left;
                float f8 = rect.top;
                matrix.setScale(f6, f6);
                matrix.postTranslate(Math.round(f7), Math.round(f8));
                break;
            case 1:
                matrix.setTranslate((int) (((rect.width() - i2) * 0.5f) + rect.left + 0.5f), (int) (((rect.height() - i3) * 0.5f) + rect.top + 0.5f));
                break;
            case 2:
                if (f4 > f3) {
                    fWidth = ((rect.width() - (i2 * f4)) * 0.5f) + rect.left;
                    f5 = rect.top;
                    f3 = f4;
                } else {
                    float f9 = rect.left;
                    float fHeight = ((rect.height() - (i3 * f3)) * 0.5f) + rect.top;
                    fWidth = f9;
                    f5 = fHeight;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (fWidth + 0.5f), (int) (f5 + 0.5f));
                break;
            case 3:
                float fMin2 = Math.min(Math.min(f3, f4), 1.0f);
                float fWidth2 = ((rect.width() - (i2 * fMin2)) * 0.5f) + rect.left;
                float fHeight2 = ((rect.height() - (i3 * fMin2)) * 0.5f) + rect.top;
                matrix.setScale(fMin2, fMin2);
                matrix.postTranslate((int) (fWidth2 + 0.5f), (int) (fHeight2 + 0.5f));
                break;
            case 4:
                float fMin3 = Math.min(f3, f4);
                float f10 = rect.left;
                float fHeight3 = (rect.height() - (i3 * fMin3)) + rect.top;
                matrix.setScale(fMin3, fMin3);
                matrix.postTranslate((int) (f10 + 0.5f), (int) (fHeight3 + 0.5f));
                break;
            case 5:
                float fMin4 = Math.min(f3, f4);
                float fWidth3 = ((rect.width() - (i2 * fMin4)) * 0.5f) + rect.left;
                float fHeight4 = ((rect.height() - (i3 * fMin4)) * 0.5f) + rect.top;
                matrix.setScale(fMin4, fMin4);
                matrix.postTranslate((int) (fWidth3 + 0.5f), (int) (fHeight4 + 0.5f));
                break;
            case 6:
                float fMin5 = Math.min(f3, f4);
                float fWidth4 = (rect.width() - (i2 * fMin5)) + rect.left;
                float fHeight5 = (rect.height() - (i3 * fMin5)) + rect.top;
                matrix.setScale(fMin5, fMin5);
                matrix.postTranslate((int) (fWidth4 + 0.5f), (int) (fHeight5 + 0.5f));
                break;
            case 7:
                float fMin6 = Math.min(f3, f4);
                float f11 = rect.left;
                float f12 = rect.top;
                matrix.setScale(fMin6, fMin6);
                matrix.postTranslate((int) (f11 + 0.5f), (int) (f12 + 0.5f));
                break;
            case 8:
                float f13 = rect.left;
                float f14 = rect.top;
                matrix.setScale(f3, f4);
                matrix.postTranslate((int) (f13 + 0.5f), (int) (f14 + 0.5f));
                break;
            default:
                if (f4 > f3) {
                    float f15 = i2 * f4;
                    fMax = Math.max(Math.min((rect.width() * 0.5f) - (f * f15), 0.0f), rect.width() - f15) + rect.left;
                    fMax2 = rect.top;
                    f3 = f4;
                } else {
                    fMax = rect.left;
                    float f16 = i3 * f3;
                    fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f2 * f16), 0.0f), rect.height() - f16) + rect.top;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (fMax + 0.5f), (int) (fMax2 + 0.5f));
                break;
        }
    }
}
