package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.core.widget.wie;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.l2c;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends com.bytedance.sdk.openadsdk.core.lt.lud {
    private pmi dj;
    private com.bytedance.sdk.openadsdk.component.reward.ycx.zb fby;
    private TextView lt;
    private TextView lud;
    private TextView sya;
    private boolean ul;
    private wie ycx;
    private TextView zb;

    public dj(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void dj() {
        this.ul = true;
        tn tnVar = this.fby.zb;
        int iIq = tnVar.iq();
        if ((iIq == 43 || iIq == 44) && av.zb(tnVar)) {
            sya();
        } else if (this.fby.bba == 1) {
            lt();
        } else {
            lud();
        }
        if (this.zb == null) {
            this.zb = (TextView) this.fby.ifb.findViewById(520093705);
        }
        TextView textView = this.zb;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    int width = ((ViewGroup) dj.this.zb.getParent()).getWidth();
                    if (width > 0) {
                        dj.this.zb.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!tnVar.wnd()) {
                this.zb.setText(tnVar.zk() == 3 ? getButtonTextForNewStyleBar() : tnVar.bah());
            } else if (tnVar.rg() != null && TextUtils.isEmpty(tnVar.rg().lt())) {
                dc.ycx((View) this.zb, 8);
            }
        }
        if (this.dj != null && tnVar.yyc() != null && !TextUtils.isEmpty(tnVar.yyc().ycx())) {
            String strYcx = tnVar.yyc().ycx();
            if (tnVar.wnd()) {
                com.bytedance.sdk.openadsdk.jc.dj.ycx(tnVar.yyc()).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(tnVar, tnVar.yyc().ycx(), new ycx(this.dj, tnVar, strYcx, this.fby.lud)));
                if (tnVar.rg() != null && tnVar.rg().zb() != null) {
                    tnVar.rg().zb().zb(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(tnVar.yyc(), this.dj, tnVar);
            }
        }
        TextView textView2 = this.lud;
        if (textView2 != null) {
            textView2.setText(tnVar.spv());
        }
        TextView textView3 = this.lt;
        if (textView3 != null) {
            textView3.setText(ycx(tnVar));
        }
        if (this.sya != null) {
            String strTn = av.tn(this.fby.zb);
            if (TextUtils.isEmpty(strTn)) {
                strTn = "Play now";
            }
            this.sya.setText(strTn);
            this.sya.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (dj.this.fby != null) {
                        com.bytedance.sdk.openadsdk.component.reward.zb.ycx(dj.this.fby);
                    }
                }
            });
        }
        wie wieVar = this.ycx;
        if (wieVar != null) {
            dc.ycx((TextView) null, wieVar, tnVar);
        }
        if (this.fby.bba == 2 && tnVar.zk() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.zb.getLayoutParams();
            layoutParams.height = dc.zb(this.fby.oby, 55.0f);
            layoutParams.topMargin = dc.zb(this.fby.oby, 20.0f);
            this.zb.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = dc.zb(this.fby.oby, 12.0f);
            setLayoutParams(layoutParams2);
        }
        zb();
    }

    private String getCnOrEnBtnText() {
        return this.fby.zb.liq() != 4 ? "View" : "Install";
    }

    private void lt() {
        Context context = getContext();
        setPadding(dc.zb(context, 16.0f), dc.zb(context, 16.0f), dc.zb(context, 16.0f), dc.zb(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setOrientation(0);
        ludVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dc.zb(context, 12.0f);
        addView(ludVar, layoutParams);
        pmi pmiVar = new pmi(context);
        this.dj = pmiVar;
        pmiVar.setBackgroundColor(0);
        this.dj.setId(com.bytedance.sdk.openadsdk.utils.wie.dj);
        ludVar.addView(this.dj, new LinearLayout.LayoutParams(dc.zb(context, 48.0f), dc.zb(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = dc.zb(context, 12.0f);
        ludVar.addView(ludVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.lud = fbyVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        this.lud.setGravity(16);
        this.lud.setSingleLine(true);
        this.lud.setTextSize(2, 17.0f);
        this.lud.setId(com.bytedance.sdk.openadsdk.utils.wie.lud);
        this.lud.setTextColor(-16777216);
        ludVar2.addView(this.lud, new LinearLayout.LayoutParams(-1, -2));
        wie wieVar = new wie(context);
        this.ycx = wieVar;
        wieVar.setId(com.bytedance.sdk.openadsdk.utils.wie.ul);
        ludVar2.addView(this.ycx, new LinearLayout.LayoutParams(-2, dc.zb(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.zb = fbyVar2;
        fbyVar2.setGravity(17);
        this.zb.setEllipsize(truncateAt);
        this.zb.setSingleLine(true);
        this.zb.setTextColor(-1);
        this.zb.setTextSize(2, 16.0f);
        this.zb.setId(520093705);
        this.zb.setBackground(ycx(context));
        this.zb.setText(this.fby.zb.bah());
        addView(this.zb, new LinearLayout.LayoutParams(-1, dc.zb(context, 36.0f)));
    }

    private void lud() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(dc.zb(context, 16.0f), dc.zb(context, 12.0f), dc.zb(context, 16.0f), dc.zb(context, 12.0f));
        pmi pmiVar = new pmi(context);
        this.dj = pmiVar;
        pmiVar.setBackgroundColor(0);
        this.dj.setId(com.bytedance.sdk.openadsdk.utils.wie.dj);
        addView(this.dj, new LinearLayout.LayoutParams(dc.zb(context, 48.0f), dc.zb(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = dc.zb(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(ludVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.lud = fbyVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        this.lud.setGravity(16);
        this.lud.setSingleLine(true);
        this.lud.setTextSize(2, 17.0f);
        this.lud.setId(com.bytedance.sdk.openadsdk.utils.wie.lud);
        this.lud.setTextColor(-16777216);
        ludVar.addView(this.lud, new LinearLayout.LayoutParams(-1, -2));
        wie wieVar = new wie(context);
        this.ycx = wieVar;
        wieVar.setId(com.bytedance.sdk.openadsdk.utils.wie.ul);
        ludVar.addView(this.ycx, new LinearLayout.LayoutParams(-2, dc.zb(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.zb = fbyVar2;
        fbyVar2.setGravity(17);
        this.zb.setEllipsize(truncateAt);
        this.zb.setSingleLine(true);
        this.zb.setTextColor(-1);
        this.zb.setTextSize(2, 16.0f);
        this.zb.setId(520093705);
        this.zb.setBackground(ycx(context));
        this.zb.setText(this.fby.zb.bah());
        addView(this.zb, new LinearLayout.LayoutParams(dc.zb(context, 164.0f), dc.zb(context, 36.0f)));
    }

    public String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strBah;
        String strSya = oby.sya(this.fby.oby);
        if (strSya == null) {
            strSya = "";
        }
        try {
            zEquals = strSya.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "acgJmhSyZciBTvVcnj2hMVT7OQ==", "XOs5txaofciOftJFmDevOnXrOqYXpWXCokvF", Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE);
            zEquals = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.fby.zb.bah());
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.fby;
        if (zIsEmpty) {
            strBah = zbVar.zb.liq() != 4 ? "View" : "Install";
        } else {
            strBah = zbVar.zb.bah();
            if (strBah == null || !oby.ul(strBah) || strBah.length() <= 2) {
                if (strBah != null && !oby.ul(strBah) && strBah.length() > 7 && zEquals) {
                    strBah = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strBah = getCnOrEnBtnText();
            }
        }
        if (zEquals && !oby.ul(strBah)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.zb.getLayoutParams();
            layoutParams.bottomMargin = dc.zb(this.fby.oby, 4.0f);
            this.zb.setLayoutParams(layoutParams);
        }
        return strBah;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 != 0 || this.ul) {
            return;
        }
        dj();
    }

    public void sya() {
        Context context = getContext();
        int iZb = dc.zb(context, 12.0f);
        setPadding(iZb, iZb, iZb, iZb);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        ludVar.setOrientation(0);
        ludVar.setGravity(16);
        addView(ludVar, layoutParams);
        pmi pmiVar = new pmi(context);
        this.dj = pmiVar;
        pmiVar.setBackgroundColor(0);
        this.dj.setId(com.bytedance.sdk.openadsdk.utils.wie.dj);
        ludVar.addView(this.dj, new LinearLayout.LayoutParams(dc.zb(context, 54.0f), dc.zb(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = dc.zb(context, 12.0f);
        ludVar.addView(ludVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.lud = fbyVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        this.lud.setGravity(16);
        this.lud.setSingleLine(true);
        this.lud.setTextSize(2, 17.0f);
        this.lud.setId(com.bytedance.sdk.openadsdk.utils.wie.lud);
        this.lud.setTextColor(-16777216);
        ludVar2.addView(this.lud, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.lt = fbyVar2;
        fbyVar2.setTextColor(-16777216);
        this.lt.setTextSize(2, 13.0f);
        this.lt.setMaxLines(2);
        this.lt.setAlpha(0.8f);
        this.lt.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dc.zb(context, 4.0f);
        ludVar2.addView(this.lt, layoutParams3);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar3 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dc.zb(context, 12.0f);
        ludVar3.setOrientation(0);
        addView(ludVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.sya = fbyVar3;
        fbyVar3.setGravity(17);
        this.sya.setEllipsize(truncateAt);
        this.sya.setSingleLine(true);
        this.sya.setTextColor(-16777216);
        this.sya.setTextSize(2, 16.0f);
        this.sya.setBackground(zb(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, dc.zb(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = dc.zb(context, 3.0f);
        ludVar3.addView(this.sya, layoutParams5);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar4 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.zb = fbyVar4;
        fbyVar4.setGravity(17);
        this.zb.setEllipsize(truncateAt);
        this.zb.setSingleLine(true);
        this.zb.setTextColor(-1);
        this.zb.setTextSize(2, 16.0f);
        this.zb.setId(520093705);
        this.zb.setBackground(sya(context));
        this.zb.setText(this.fby.zb.bah());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, dc.zb(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = dc.zb(context, 3.0f);
        ludVar3.addView(this.zb, layoutParams6);
    }

    public void ycx() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void zb() {
        com.bytedance.sdk.openadsdk.core.sya.lud ludVarLud = this.fby.hf.lud();
        final com.bytedance.sdk.openadsdk.core.sya.zb zbVarDj = this.fby.hf.dj();
        final tn tnVar = this.fby.zb;
        if (tnVar.ujb() == null) {
            return;
        }
        if (tnVar.zk() != 5 && this.zb != null) {
            boolean z = tnVar.ujb().lud;
            TextView textView = this.zb;
            if (z) {
                textView.setOnClickListener(ludVarLud);
                this.zb.setOnTouchListener(ludVarLud);
            } else {
                textView.setOnClickListener(zbVarDj);
            }
        }
        if (tnVar.zk() == 1) {
            if (!tnVar.ujb().ycx) {
                dc.ycx((View) this, (View.OnClickListener) zbVarDj, "TTBaseVideoActivity#mRlDownloadBar");
                this.lud.setOnClickListener(zbVarDj);
                this.ycx.setOnClickListener(zbVarDj);
                this.dj.setOnClickListener(zbVarDj);
                return;
            }
            dc.ycx((View) this, (View.OnClickListener) ludVarLud, "TTBaseVideoActivity#mRlDownloadBar");
            dc.ycx((View) this, (View.OnTouchListener) ludVarLud, "TTBaseVideoActivity#mRlDownloadBar");
            this.lud.setOnClickListener(ludVarLud);
            this.lud.setOnTouchListener(ludVarLud);
            this.ycx.setOnClickListener(ludVarLud);
            this.ycx.setOnTouchListener(ludVarLud);
            this.dj.setOnClickListener(ludVarLud);
            this.dj.setOnTouchListener(ludVarLud);
            return;
        }
        if (tnVar.zk() != 5) {
            if (!tnVar.ujb().sya) {
                dc.ycx((View) this, (View.OnClickListener) zbVarDj, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            } else {
                dc.ycx((View) this, (View.OnClickListener) ludVarLud, "TTBaseVideoActivity#mRlDownloadBar");
                dc.ycx((View) this, (View.OnTouchListener) ludVarLud, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
        }
        String str = "VAST_ICON";
        if (!tnVar.ujb().lud) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    View.OnClickListener onClickListener2 = zbVarDj;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (view == null || !"VAST_ICON".equals(view.getTag(570425345))) {
                        if (tnVar.rg() != null) {
                            tnVar.rg().ycx().ul(dj.this.fby.thx.ry());
                        }
                    } else {
                        if (tnVar.rg() == null || tnVar.rg().zb() == null) {
                            return;
                        }
                        tnVar.rg().zb().ycx(dj.this.fby.thx.ry());
                    }
                }
            };
            TextView textView2 = this.zb;
            if (textView2 != null) {
                textView2.setOnClickListener(onClickListener);
            }
            TextView textView3 = this.lud;
            if (textView3 != null && !TextUtils.isEmpty(textView3.getText())) {
                this.lud.setOnClickListener(onClickListener);
            }
            pmi pmiVar = this.dj;
            if (pmiVar != null) {
                pmiVar.setTag(570425345, "VAST_ICON");
                this.dj.setOnClickListener(zbVarDj);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.sya.ul ulVar = new com.bytedance.sdk.openadsdk.core.sya.ul("VAST_ACTION_BUTTON", tnVar.rg(), ludVarLud) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.3
        };
        com.bytedance.sdk.openadsdk.core.sya.ul ulVar2 = new com.bytedance.sdk.openadsdk.core.sya.ul(str, tnVar.rg(), ludVarLud) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.4
        };
        TextView textView4 = this.zb;
        if (textView4 != null) {
            textView4.setOnClickListener(ulVar);
            this.zb.setOnTouchListener(ulVar);
        }
        pmi pmiVar2 = this.dj;
        if (pmiVar2 != null) {
            pmiVar2.setOnClickListener(ulVar2);
            this.dj.setOnTouchListener(ulVar2);
        }
        TextView textView5 = this.lud;
        if (textView5 == null || TextUtils.isEmpty(textView5.getText())) {
            return;
        }
        this.lud.setOnClickListener(ulVar);
        this.lud.setOnTouchListener(ulVar);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements dy {
        private final WeakReference<ImageView> dj;
        private final String sya;
        private final tn ycx;
        private final String zb;

        public ycx(ImageView imageView, tn tnVar, String str, String str2) {
            this.dj = new WeakReference<>(imageView);
            this.ycx = tnVar;
            this.zb = str;
            this.sya = str2;
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
            Object objZb = eaVar.zb();
            if (objZb != null) {
                ImageView imageView = this.dj.get();
                if (objZb instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objZb);
                    }
                } else if (objZb instanceof Drawable) {
                    if (Build.VERSION.SDK_INT >= 28 && l2c.r(objZb)) {
                        l2c.d(objZb).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) objZb);
                    }
                }
                com.bytedance.sdk.openadsdk.dj.sya.zb(this.ycx, this.sya, "load_vast_icon_success", (JSONObject) null);
            }
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(int i2, String str, @Nullable Throwable th) {
            ycx(i2, str, this.zb);
        }

        private void ycx(final int i2, final String str, final String str2) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.dj.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", i2);
                        jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, i2 + ":" + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "acgJmhSyZciBTvVcnj2hMVT7OdEqsWjAhX7WT4sUtGwK", "Sfsj", 686);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.zb(ycx.this.ycx, ycx.this.sya, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    private String ycx(tn tnVar) {
        if (!TextUtils.isEmpty(tnVar.spv())) {
            return tnVar.spv();
        }
        if (!TextUtils.isEmpty(tnVar.xh())) {
            return tnVar.xh();
        }
        return "";
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.fby = zbVar;
        if (zbVar.zb.zk() == 1) {
            dj();
        }
    }

    private static Drawable ycx(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(dc.zb(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable zb(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius(dc.zb(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable sya(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(dc.zb(context, 8.0f));
        return gradientDrawable;
    }
}
