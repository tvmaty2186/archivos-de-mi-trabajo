package defpackage;

import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class g4b {
    public static void a(View view, Rect rect, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int iWidth = rect.width();
            layoutParams2.width = iWidth >= 1 ? iWidth : 1;
            int i3 = rect.left;
            layoutParams2.leftMargin = i3;
            layoutParams2.setMarginStart(i3);
            layoutParams2.addRule(3, 0);
            layoutParams2.addRule(10, -1);
            layoutParams2.topMargin = rect.top;
            view.setLayoutParams(layoutParams);
            return;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
            int iWidth2 = rect.width();
            ((ViewGroup.MarginLayoutParams) layoutParams3).width = iWidth2 >= 1 ? iWidth2 : 1;
            int i4 = rect.left;
            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = i4;
            layoutParams3.setMarginStart(i4);
            layoutParams3.j = -1;
            layoutParams3.f198i = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = rect.top;
            view.setLayoutParams(layoutParams);
            return;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iWidth3 = rect.width();
            marginLayoutParams.width = iWidth3 >= 1 ? iWidth3 : 1;
            int i5 = rect.left;
            marginLayoutParams.leftMargin = i5;
            marginLayoutParams.setMarginStart(i5);
            marginLayoutParams.topMargin = rect.top - i2;
            view.setLayoutParams(layoutParams);
        }
    }

    public static Rect b(ViewGroup viewGroup, TextureView textureView, float f, ReelScaleMode reelScaleMode) {
        int iD;
        int iD2;
        Rect rect;
        viewGroup.getClass();
        int measuredWidth = textureView.getMeasuredWidth();
        Integer numValueOf = Integer.valueOf(measuredWidth);
        if (measuredWidth <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : textureView.getWidth();
        int measuredHeight = textureView.getMeasuredHeight();
        Integer numValueOf2 = Integer.valueOf(measuredHeight);
        if (measuredHeight <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : textureView.getHeight();
        if (iIntValue > 0 && iIntValue2 > 0) {
            if (reelScaleMode == ReelScaleMode.SCALE_ASPECT_FILL) {
                rect = new Rect(0, 0, iIntValue, iIntValue2);
            } else if (Math.abs(f) <= Float.MAX_VALUE && f > 0.0f) {
                float f2 = iIntValue;
                float f3 = iIntValue2;
                if (f >= f2 / f3) {
                    iD2 = jg8.d(m96.c(f2 / f), 1, iIntValue2);
                    iD = iIntValue;
                } else {
                    iD = jg8.d(m96.c(f3 * f), 1, iIntValue);
                    iD2 = iIntValue2;
                }
                int i2 = (int) ((iIntValue - iD) / 2.0f);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) ((iIntValue2 - iD2) / 2.0f);
                int i4 = i3 >= 0 ? i3 : 0;
                rect = new Rect(i2, i4, iD + i2, iD2 + i4);
            }
            viewGroup.offsetDescendantRectToMyCoords(textureView, rect);
            return rect;
        }
        return null;
    }
}
