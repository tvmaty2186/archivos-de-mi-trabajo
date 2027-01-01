package io.bidmachine.rendering.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ez9;
import defpackage.jg8;
import defpackage.t79;
import defpackage.yz0;
import io.bidmachine.rendering.model.WatermarkParams$Location;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011RB\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lio/bidmachine/rendering/view/SdkWatermarkView;", "Landroid/view/View;", "", "value", "c", "I", "getBaseColor", "()I", "setBaseColor", "(I)V", "baseColor", "Lio/bidmachine/rendering/model/WatermarkParams$Location;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/bidmachine/rendering/model/WatermarkParams$Location;", "getLocation", "()Lio/bidmachine/rendering/model/WatermarkParams$Location;", "setLocation", "(Lio/bidmachine/rendering/model/WatermarkParams$Location;)V", RequestParameters.SUBRESOURCE_LOCATION, "Lkotlin/Function1;", "", "e", "Lkotlin/jvm/functions/Function1;", "getPayloadProvider", "()Lkotlin/jvm/functions/Function1;", "setPayloadProvider", "(Lkotlin/jvm/functions/Function1;)V", "payloadProvider", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SdkWatermarkView extends View {
    public Bitmap a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int baseColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WatermarkParams$Location location;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1 payloadProvider;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final String a(int i2) {
            return "";
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkWatermarkView(Context context) {
        super(context);
        context.getClass();
        Paint paint = new Paint();
        paint.setColor(-16777216);
        this.b = paint;
        this.baseColor = -16777216;
        this.location = WatermarkParams$Location.TOP_LEFT;
        this.payloadProvider = a.a;
        setClickable(false);
        setFocusable(false);
    }

    public final int getBaseColor() {
        return this.baseColor;
    }

    @NotNull
    public final WatermarkParams$Location getLocation() {
        return this.location;
    }

    @NotNull
    public final Function1<Integer, String> getPayloadProvider() {
        return this.payloadProvider;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            int measuredWidth = getMeasuredWidth() - 8;
            if (measuredWidth < 0) {
                this.a = null;
                bitmap = null;
            } else {
                String string = (String) this.payloadProvider.invoke(Integer.valueOf(measuredWidth));
                if (string.length() > measuredWidth) {
                    string = ez9.J(ez9.K(measuredWidth, ez9.J(string).toString())).toString();
                }
                String strH = yz0.h("bmc:", string, ":cmb");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(strH.length(), 1, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                int iRed = Color.red(this.baseColor);
                int iGreen = Color.green(this.baseColor);
                int iBlue = Color.blue(this.baseColor);
                int length = strH.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = strH.charAt(i2);
                    bitmapCreateBitmap.setPixel(i2, 0, (cCharAt < 0 || cCharAt >= 256) ? -16777216 : Color.rgb((cCharAt % '\t') + iRed, ((cCharAt / '\t') % 9) + iGreen, ((cCharAt / 'Q') % 9) + iBlue));
                }
                this.a = bitmapCreateBitmap;
                bitmap = bitmapCreateBitmap;
            }
        }
        if (bitmap == null) {
            return;
        }
        canvas.save();
        int i3 = t79.$EnumSwitchMapping$0[this.location.ordinal()];
        if (i3 == 2) {
            canvas.translate((canvas.getWidth() - bitmap.getWidth()) / 2, 0.0f);
        } else if (i3 == 3) {
            canvas.translate(canvas.getWidth() - bitmap.getWidth(), 0.0f);
        } else if (i3 == 4) {
            canvas.translate(0.0f, getMeasuredHeight() - 1);
        } else if (i3 == 5) {
            canvas.translate((canvas.getWidth() - bitmap.getWidth()) / 2, getMeasuredHeight() - 1);
        } else if (i3 == 6) {
            canvas.translate(canvas.getWidth() - bitmap.getWidth(), getMeasuredHeight() - 1);
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            this.a = null;
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        view.getClass();
        if (i2 != 0) {
            this.a = null;
        }
    }

    public final void setBaseColor(int i2) {
        int iRgb = Color.rgb(jg8.d(Color.red(i2), 0, 245), jg8.d(Color.green(i2), 0, 245), jg8.d(Color.blue(i2), 0, 245));
        if (this.baseColor != iRgb) {
            this.a = null;
            invalidate();
        }
        this.b.setColor(iRgb);
        this.baseColor = iRgb;
    }

    public final void setLocation(@NotNull WatermarkParams$Location watermarkParams$Location) {
        watermarkParams$Location.getClass();
        this.location = watermarkParams$Location;
        invalidate();
    }

    public final void setPayloadProvider(@NotNull Function1<? super Integer, String> function1) {
        function1.getClass();
        if (!Intrinsics.b(this.payloadProvider, function1)) {
            this.a = null;
            invalidate();
        }
        this.payloadProvider = function1;
    }
}
