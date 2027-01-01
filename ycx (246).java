package com.bytedance.adsdk.ugeno.jc.lud;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.fby.dj;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.lud;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends FrameLayout {
    private float dj;
    private lud fby;
    private LinearLayout lt;
    private LinearLayout lud;
    private double sya;
    private Context ul;
    private float ycx;
    private float zb;

    public ycx(Context context) {
        super(context);
        this.ul = context;
        this.lud = new LinearLayout(context);
        this.lt = new LinearLayout(context);
        this.lud.setOrientation(0);
        this.lud.setGravity(8388611);
        this.lt.setOrientation(0);
        this.lt.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.ycx, (int) this.zb);
        float f = this.dj;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.fby();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.ycx(i2, i3, i4, i5);
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.ycx(i2, i3);
        }
        super.onMeasure(i2, i3);
        this.lud.measure(i2, i3);
        double dFloor = Math.floor(this.sya);
        float f = this.dj;
        float f2 = this.ycx;
        this.lt.measure(View.MeasureSpec.makeMeasureSpec((int) (((this.sya - dFloor) * ((double) f2)) + (((double) (f + f + f2)) * dFloor) + ((double) f)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.lud.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.zb(i2, i3, i4, i5);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        lud ludVar = this.fby;
        if (ludVar != null) {
            ludVar.ycx(z);
        }
    }

    public void ycx(double d, int i2, int i3, float f, int i4) {
        removeAllViews();
        this.lud.removeAllViews();
        this.lt.removeAllViews();
        this.ycx = (int) fby.ycx(this.ul, f);
        this.zb = (int) fby.ycx(this.ul, f);
        this.sya = d;
        this.dj = i4;
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            ycx(starImageView, "tt_ugen_rating_star");
            starImageView.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
            this.lt.addView(starImageView);
        }
        for (int i6 = 0; i6 < 5; i6++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            ycx(starImageView2, "tt_ugen_rating_star");
            starImageView2.setColorFilter(i3);
            this.lud.addView(starImageView2);
        }
        addView(this.lud);
        addView(this.lt);
        requestLayout();
    }

    public void ycx(ImageView imageView, String str) {
        imageView.setImageResource(dj.zb(this.ul, str));
    }

    public void ycx(lud ludVar) {
        this.fby = ludVar;
    }
}
