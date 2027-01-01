package defpackage;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class n71 extends lb0 {
    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    @Override // defpackage.lb0
    public final long C(ViewGroup viewGroup, Transition transition, wja wjaVar, wja wjaVar2) {
        int i2;
        int iRound;
        int iCenterX;
        Integer num;
        if (wjaVar == null && wjaVar2 == null) {
            return 0L;
        }
        if (wjaVar2 == null) {
            i2 = -1;
        } else {
            if (((wjaVar == null || (num = (Integer) wjaVar.a.get("android:visibilityPropagation:visibility")) == null) ? 8 : num.intValue()) == 0) {
                i2 = -1;
            } else {
                wjaVar = wjaVar2;
                i2 = 1;
            }
        }
        int iD = lb0.D(wjaVar, 0);
        int iD2 = lb0.D(wjaVar, 1);
        yk7 yk7Var = transition.w;
        Rect rectK = yk7Var == null ? null : yk7Var.K();
        if (rectK != null) {
            iCenterX = rectK.centerX();
            iRound = rectK.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(viewGroup.getTranslationX() + (viewGroup.getWidth() / 2) + iArr[0]);
            iRound = Math.round(viewGroup.getTranslationY() + (viewGroup.getHeight() / 2) + iArr[1]);
            iCenterX = iRound2;
        }
        float f = iCenterX - iD;
        float f2 = iRound - iD2;
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float width = viewGroup.getWidth() - 0.0f;
        float height = viewGroup.getHeight() - 0.0f;
        float fSqrt2 = fSqrt / ((float) Math.sqrt((height * height) + (width * width)));
        long j = transition.c;
        if (j < 0) {
            j = 300;
        }
        return Math.round(((j * ((long) i2)) / 3.0f) * fSqrt2);
    }
}
