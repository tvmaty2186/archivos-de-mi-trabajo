package defpackage;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rk9 extends lb0 {
    public int f;

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    @Override // defpackage.lb0
    public final long C(ViewGroup viewGroup, Transition transition, wja wjaVar, wja wjaVar2) {
        int i2;
        int iCenterX;
        int iCenterY;
        int iAbs;
        Integer num;
        wja wjaVar3 = wjaVar;
        if (wjaVar3 == null && wjaVar2 == null) {
            return 0L;
        }
        yk7 yk7Var = transition.w;
        Rect rectK = yk7Var == null ? null : yk7Var.K();
        if (wjaVar2 == null) {
            i2 = -1;
        } else {
            if (((wjaVar3 == null || (num = (Integer) wjaVar3.a.get("android:visibilityPropagation:visibility")) == null) ? 8 : num.intValue()) == 0) {
                i2 = -1;
            } else {
                wjaVar3 = wjaVar2;
                i2 = 1;
            }
        }
        int iD = lb0.D(wjaVar3, 0);
        int iD2 = lb0.D(wjaVar3, 1);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = Math.round(viewGroup.getTranslationX()) + iArr[0];
        int iRound2 = Math.round(viewGroup.getTranslationY()) + iArr[1];
        int width = viewGroup.getWidth() + iRound;
        int height = viewGroup.getHeight() + iRound2;
        if (rectK != null) {
            iCenterX = rectK.centerX();
            iCenterY = rectK.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        int i3 = this.f;
        if (i3 == 8388611) {
            if (viewGroup.getLayoutDirection() == 1) {
                i3 = 5;
            } else {
                i3 = 3;
            }
        } else if (i3 == 8388613) {
            if (viewGroup.getLayoutDirection() == 1) {
                i3 = 3;
            } else {
                i3 = 5;
            }
        }
        if (i3 == 3) {
            iAbs = Math.abs(iCenterY - iD2) + (width - iD);
        } else if (i3 == 5) {
            iAbs = Math.abs(iCenterY - iD2) + (iD - iRound);
        } else if (i3 != 48) {
            iAbs = i3 != 80 ? 0 : Math.abs(iCenterX - iD) + (iD2 - iRound2);
        } else {
            iAbs = Math.abs(iCenterX - iD) + (height - iD2);
        }
        float f = iAbs;
        int i4 = this.f;
        float width2 = f / ((i4 == 3 || i4 == 5 || i4 == 8388611 || i4 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight());
        long j = transition.c;
        if (j < 0) {
            j = 300;
        }
        return Math.round(((j * ((long) i2)) / 3.0f) * width2);
    }
}
