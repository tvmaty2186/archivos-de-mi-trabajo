package io.bidmachine.rendering.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.af;
import defpackage.fra;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/bidmachine/rendering/view/WatermarkView;", "Landroid/view/View;", "Landroid/graphics/drawable/Drawable;", MBridgeConstans.EXTRA_KEY_WM, "", "setWatermark", "(Landroid/graphics/drawable/Drawable;)V", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WatermarkView extends View {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkView(Context context) {
        super(context);
        context.getClass();
        setClickable(false);
        setFocusable(false);
    }

    public final void setWatermark(@Nullable Drawable watermark) {
        fra.a(new af(4, this, watermark));
    }
}
