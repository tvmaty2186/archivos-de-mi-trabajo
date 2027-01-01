package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class aj0 extends er0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aj0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.er0
    public final void b(View view) {
        int i2 = this.a;
    }

    @Override // defpackage.er0
    public final void c(int i2, View view) {
        uv7 uv7Var;
        int i3 = this.a;
        int i4 = R.drawable.bg_rs_fills_backgrounds_bg_2_top_corner24;
        Object obj = this.b;
        switch (i3) {
            case 0:
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = (BeforeCompleteRecommendDialog) obj;
                if (i2 == 3) {
                    uv7 uv7Var2 = beforeCompleteRecommendDialog.f2201h;
                    if (uv7Var2 != null) {
                        uv7Var2.invoke(Boolean.TRUE);
                    }
                } else if (i2 == 4 && (uv7Var = beforeCompleteRecommendDialog.f2201h) != null) {
                    uv7Var.invoke(Boolean.FALSE);
                }
                break;
            case 1:
                if (i2 == 5) {
                    ((hr0) obj).cancel();
                }
                break;
            case 2:
                if (i2 == 5) {
                    ((BottomSheetDialogFragment) obj).j();
                }
                break;
            case 3:
                int i5 = BottomSheetDragHandleView.j;
                ((BottomSheetDragHandleView) obj).d(i2);
                break;
            case 4:
                SameCastDialog sameCastDialog = (SameCastDialog) obj;
                Lazy lazy = sameCastDialog.f2016i;
                if (i2 == 3) {
                    ((sl2) sameCastDialog.o()).q.setVisibility(0);
                    ((sl2) sameCastDialog.o()).u.setVisibility(4);
                    View view2 = ((sl2) sameCastDialog.o()).d;
                    if (!((Boolean) lazy.getValue()).booleanValue()) {
                        i4 = R.drawable.bg_color_141414_left_top_right_top_r16;
                    }
                    view2.setBackgroundResource(i4);
                    break;
                } else if (i2 == 4) {
                    ((sl2) sameCastDialog.o()).q.setVisibility(4);
                    ((sl2) sameCastDialog.o()).u.setVisibility(0);
                    View view3 = ((sl2) sameCastDialog.o()).d;
                    if (!((Boolean) lazy.getValue()).booleanValue()) {
                        i4 = R.drawable.bg_color_141414_left_top_right_top_r16;
                    }
                    view3.setBackgroundResource(i4);
                    break;
                }
                break;
            default:
                SameTagDialog sameTagDialog = (SameTagDialog) obj;
                if (i2 == 3) {
                    ((tl2) sameTagDialog.o()).q.setVisibility(0);
                    ((tl2) sameTagDialog.o()).u.setVisibility(4);
                    View view4 = ((tl2) sameTagDialog.o()).d;
                    if (!sameTagDialog.z()) {
                        i4 = R.color.color_000000;
                    }
                    view4.setBackgroundResource(i4);
                    break;
                } else if (i2 == 4) {
                    ((tl2) sameTagDialog.o()).q.setVisibility(4);
                    ((tl2) sameTagDialog.o()).u.setVisibility(0);
                    View view5 = ((tl2) sameTagDialog.o()).d;
                    if (!sameTagDialog.z()) {
                        i4 = R.drawable.bg_141414_top_corner_16;
                    }
                    view5.setBackgroundResource(i4);
                    break;
                }
                break;
        }
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    private final void f(View view) {
    }

    private final void g(View view) {
    }

    private final void h(View view) {
    }

    private final void i(View view) {
    }
}
