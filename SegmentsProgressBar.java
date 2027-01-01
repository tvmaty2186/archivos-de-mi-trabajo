package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SegmentsProgressBar extends ComponentLinearLayout {
    private final String a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<ProgressBar> f1275i;
    private TextView j;
    private String k;
    private boolean l;

    public SegmentsProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "MBridgeSegmentsProgressBar";
        this.c = 1;
        this.d = 20;
        this.e = 10;
        this.f = 1;
        this.g = -1711276033;
        this.f1274h = -1;
        this.f1275i = new ArrayList();
        this.l = false;
    }

    private void a() {
        Drawable drawable;
        try {
            this.l = getContext().getResources().getConfiguration().locale.getLanguage().contains("zh");
        } catch (Throwable th) {
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
        int i2 = this.c;
        if (i2 == 1) {
            setOrientation(1);
            if (TextUtils.isEmpty(this.k)) {
                this.k = this.l ? "正在播放第%s个，共%s个视频" : "The %s is playing, %s videos.";
            }
        } else if (i2 == 2) {
            setOrientation(0);
            if (TextUtils.isEmpty(this.k)) {
                this.k = this.l ? "广告 %s/%s" : "ADS %s/%s";
            }
        }
        this.f1275i.clear();
        removeAllViews();
        setBackground(getBackgroundDrawable());
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setTextColor(-1);
        this.j.setTextSize(12.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        this.j.setLayoutParams(layoutParams);
        int i3 = this.c;
        if (i3 == 1) {
            layoutParams.gravity = 5;
            TextView textView2 = this.j;
            int i4 = this.d / 2;
            textView2.setPadding(i4, 15, i4, 5);
        } else if (i3 == 2) {
            this.j.setGravity(16);
            TextView textView3 = this.j;
            int i5 = this.d / 2;
            textView3.setPadding(i5, 0, i5, 0);
        }
        try {
            int iA = i0.a(getContext(), "mbridge_reward_video_icon", "drawable");
            if (i0.a(iA) && (drawable = getContext().getResources().getDrawable(iA)) != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                this.j.setCompoundDrawables(drawable, null, null, null);
                this.j.setCompoundDrawablePadding(5);
            }
        } catch (Throwable th2) {
            q0.b("MBridgeSegmentsProgressBar", th2.getMessage());
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 25);
        linearLayout.setLayoutParams(layoutParams2);
        for (int i6 = 0; i6 < this.b; i6++) {
            ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
            progressBar.setMax(100);
            progressBar.setProgress(0);
            progressBar.setProgressDrawable(getSegmentLayerDrawable());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 20, 1.0f);
            int i7 = this.d / 2;
            layoutParams3.leftMargin = i7;
            layoutParams3.rightMargin = i7;
            progressBar.setLayoutParams(layoutParams3);
            linearLayout.addView(progressBar);
            this.f1275i.add(progressBar);
        }
        int i8 = this.c;
        if (i8 == 1) {
            setPadding(15, 10, 15, 25);
            addView(this.j);
            addView(linearLayout);
        } else {
            if (i8 != 2) {
                addView(linearLayout);
                return;
            }
            setPadding(15, 0, 15, 25);
            layoutParams2.gravity = 16;
            layoutParams2.weight = 1.0f;
            addView(linearLayout);
            addView(this.j);
        }
    }

    private GradientDrawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setDither(true);
        gradientDrawable.setColors(new int[]{0, 1291845632});
        return gradientDrawable;
    }

    private LayerDrawable getSegmentLayerDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.e);
        gradientDrawable.setColor(this.g);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.e);
        gradientDrawable2.setColor(this.f1274h);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ScaleDrawable(gradientDrawable2, 3, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public void dismiss() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setAnimationListener(new a());
        startAnimation(alphaAnimation);
    }

    public void init(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.b = i2;
        this.c = i3;
        this.f1274h = i4;
        this.g = i5;
        this.d = i6;
        this.e = i7;
        a();
    }

    public void setIndicatorText(String str) {
        this.k = str;
    }

    public void setProgress(int i2, int i3) {
        try {
            if (this.f1275i.isEmpty()) {
                return;
            }
            if (i3 < this.f1275i.size()) {
                this.f1275i.get(i3).setProgress(i2);
            }
            int i4 = i3 + 1;
            if (i4 > this.f) {
                this.f = i4;
                TextView textView = this.j;
                if (textView != null) {
                    textView.setText(a(i4));
                }
            }
        } catch (Throwable th) {
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            this.b = Integer.parseInt(String.valueOf(map.get("count")));
        } catch (Throwable th) {
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
            this.b = 1;
        }
        try {
            this.c = Integer.parseInt(String.valueOf(map.get("style")));
        } catch (Throwable th2) {
            q0.b("MBridgeSegmentsProgressBar", th2.getMessage());
            this.c = 0;
        }
        init(this.b, this.c);
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String str, Object obj) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String lowerCase = str.toLowerCase();
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf) || strValueOf.equalsIgnoreCase("null")) {
            return;
        }
        int i3 = 0;
        try {
            if (lowerCase.contains("percent") || lowerCase.contains("progress")) {
                i2 = strValueOf.contains(".") ? (int) (Double.parseDouble(strValueOf) * 100.0d) : Integer.parseInt(strValueOf);
            } else {
                i2 = 0;
            }
            try {
                if (lowerCase.contains(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX)) {
                    i3 = Integer.parseInt(strValueOf);
                }
            } catch (Throwable th) {
                th = th;
                q0.b("MBridgeSegmentsProgressBar", th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            i2 = 0;
        }
        setProgress(i2, i3);
    }

    public void init(int i2, int i3, int i4, int i5) {
        this.b = i2;
        this.c = i3;
        this.f1274h = i4;
        this.g = i5;
        a();
    }

    public void init(int i2, int i3) {
        this.b = i2;
        this.c = i3;
        a();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SegmentsProgressBar.this.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    private StringBuilder a(int i2) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(String.format(this.k, Integer.valueOf(i2), Integer.valueOf(this.b)));
            return sb;
        } catch (Throwable th) {
            dv9.r(this.b, i2, "videos, the", " is playing.", sb);
            q0.b("MBridgeSegmentsProgressBar", th.getMessage());
            return sb;
        }
    }
}
