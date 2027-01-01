package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uo5 {
    public static final GradientDrawable.Orientation a = GradientDrawable.Orientation.TOP_BOTTOM;
    public static final GradientDrawable.Orientation b;
    public static final int c;
    public static final String d;

    static {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TR_BL;
        GradientDrawable.Orientation orientation2 = GradientDrawable.Orientation.RIGHT_LEFT;
        GradientDrawable.Orientation orientation3 = GradientDrawable.Orientation.BR_TL;
        GradientDrawable.Orientation orientation4 = GradientDrawable.Orientation.BOTTOM_TOP;
        GradientDrawable.Orientation orientation5 = GradientDrawable.Orientation.BL_TR;
        b = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable.Orientation orientation6 = GradientDrawable.Orientation.TL_BR;
        c = -2;
        d = MBridgeConstans.ENDCARD_URL_TYPE_PL;
    }

    public static final void a(TextView textView) {
        ViewGroup.LayoutParams layoutParams;
        textView.getClass();
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (!(layoutParams2 instanceof ConstraintLayout.LayoutParams)) {
            layoutParams2 = null;
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
        if (layoutParams3 != null) {
            layoutParams3.v = -1;
            layoutParams3.u = -1;
            layoutParams = layoutParams3;
        } else {
            ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
            int i2 = layoutParams4 != null ? layoutParams4.width : 0;
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            Object[] objArr = {new ViewGroup.LayoutParams(i2, layoutParams5 != null ? layoutParams5.height : 0)};
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(objArr[0].getClass());
            Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
            Object objC = jl5.c(ConstraintLayout.LayoutParams.class.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length)), true, objArr, 1);
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) objC;
            layoutParams6.v = -1;
            layoutParams6.u = -1;
            layoutParams = (ViewGroup.LayoutParams) objC;
        }
        textView.setLayoutParams(layoutParams);
    }

    public static final int b(Integer num) {
        return (int) TypedValue.applyDimension(1, num.floatValue(), Resources.getSystem().getDisplayMetrics());
    }

    public static final int c(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (str.equals(d)) {
            iHashCode = 0;
        }
        return Math.abs(iHashCode);
    }
}
