package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import io.bidmachine.protobuf.EventTypeExtended;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eh implements sq4 {
    @Override // defpackage.sq4
    public final xx1 B() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#FFE8DD"), 0.1f), new qx1(Color.parseColor("#FFC6A3"), 1.0f)), ji1.x() ? CustomBackgroundLinearDrawable$Angle.LEFT_TO_RIGHT : CustomBackgroundLinearDrawable$Angle.RIGHT_TO_LEFT)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    @Override // defpackage.sq4
    public final Drawable i() {
        Drawable drawableH = ji1.h(R.drawable.icon_item_ad_vip_decoration);
        drawableH.getClass();
        return drawableH;
    }

    @Override // defpackage.sq4
    public final int k() {
        return Color.parseColor("#5F1D12");
    }

    @Override // defpackage.sq4
    public final ColorDrawable m() {
        return new ColorDrawable(Color.parseColor("#FFE8DD"));
    }

    @Override // defpackage.sq4
    public final int r() {
        return Color.parseColor("#B25F1D12");
    }

    @Override // defpackage.sq4
    public final int y() {
        return Color.parseColor("#5F1D12");
    }
}
