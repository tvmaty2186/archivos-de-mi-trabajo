package com.bytedance.sdk.openadsdk.core.syc.zb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.htf;
import com.bytedance.sdk.openadsdk.core.widget.thx;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.wie;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends lud {
    private final int aq;
    private ImageView bba;
    private final int bh;
    private final htf bjp;
    private ImageView dc;
    private final Rect dqs;
    private boolean duz;
    private TextView dwi;
    private final Rect giw;
    private int hpv;
    private TextView ifb;
    private int iq;
    private View kgy;
    private int lv;
    private final tru mp;
    private View nji;
    private final Rect nzi;
    private ImageView oby;
    private final Rect py;
    private final Rect qn;
    private TextView rl;
    private ImageView rmy;
    private int sg;
    private TextView sz;
    private ColorStateList tx;
    private boolean uf;
    private float ufy;
    private int ui;
    private float ujb;
    private ColorStateList ur;
    private final View.OnTouchListener uu;
    private int uz;
    private float wk;
    private float wr;
    private float xf;
    private SeekBar xym;
    private TextView xz;
    private View yi;
    private TextView yzp;
    private ColorStateList zk;
    private TextView zr;

    public dj(Context context, ViewGroup viewGroup, boolean z, int i2, tn tnVar, com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar, boolean z2) {
        super(context, viewGroup, z, i2, tnVar, syaVar, z2);
        this.mp = new tru(this);
        this.uf = false;
        this.duz = false;
        this.uz = 0;
        this.lv = 0;
        this.ui = 0;
        this.hpv = 0;
        this.iq = 0;
        this.dqs = new Rect();
        this.giw = new Rect();
        this.sg = 0;
        this.uu = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.7
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 2) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (actionMasked == 3) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
                return false;
            }
        };
        this.nzi = new Rect();
        this.qn = new Rect();
        this.py = new Rect();
        this.tn = pmi.ycx().getApplicationContext();
        dj(z2);
        this.sya = viewGroup;
        this.pmi = z;
        htf htfVar = new htf(this);
        this.bjp = htfVar;
        htfVar.ycx(this.pmi);
        DisplayMetrics displayMetrics = this.tn.getResources().getDisplayMetrics();
        this.bh = displayMetrics.widthPixels;
        this.aq = displayMetrics.heightPixels;
        this.thx = i2;
        this.bhi = syaVar;
        this.wwx = tnVar;
        dj(8);
        ycx(context, this.sya);
        dj();
        ok();
    }

    private void hf() {
        TextView textView = this.zr;
        if (textView != null) {
            textView.setTextSize(0, this.xf);
            ColorStateList colorStateList = this.tx;
            if (colorStateList != null) {
                this.zr.setTextColor(colorStateList);
            }
            this.zr.setAlpha(this.ufy);
            this.zr.setShadowLayer(dc.zb(this.tn, 1.0f), 0.0f, 0.0f, wwx.ul(this.tn, "tt_72000000"));
            TextView textView2 = this.zr;
            Rect rect = this.nzi;
            dc.ycx(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.rl;
        if (textView3 != null) {
            textView3.setTextSize(0, this.wk);
            ColorStateList colorStateList2 = this.zk;
            if (colorStateList2 != null) {
                this.rl.setTextColor(colorStateList2);
            }
            this.rl.setAlpha(this.ujb);
            this.rl.setShadowLayer(dc.zb(this.tn, 1.0f), 0.0f, 0.0f, wwx.ul(this.tn, "tt_72000000"));
            TextView textView4 = this.rl;
            Rect rect2 = this.qn;
            dc.ycx(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.bba;
        if (imageView != null) {
            Rect rect3 = this.py;
            dc.ycx(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.bba;
        if (imageView2 != null) {
            imageView2.setImageDrawable(wwx.sya(this.tn, "tt_enlarge_video"));
        }
        TextView textView5 = this.yzp;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.ur;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.yzp.setAlpha(this.wr);
            TextView textView6 = this.yzp;
            Rect rect4 = this.qn;
            dc.ycx(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.kgy;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.sg;
            this.kgy.setLayoutParams(layoutParams);
            this.kgy.setBackground(ea.ycx(this.tn, "tt_video_black_desc_gradient"));
        }
        zb(false, true);
    }

    private void oty() {
        DisplayMetrics displayMetrics = this.tn.getResources().getDisplayMetrics();
        TextView textView = this.zr;
        if (textView != null) {
            this.xf = textView.getTextSize();
            this.zr.setTextSize(2, 14.0f);
            ColorStateList textColors = this.zr.getTextColors();
            this.tx = textColors;
            if (textColors != null) {
                this.zr.setTextColor(-1);
            }
            this.ufy = this.zr.getAlpha();
            this.zr.setAlpha(0.85f);
            this.zr.setShadowLayer(0.0f, dc.zb(this.tn, 0.5f), dc.zb(this.tn, 0.5f), wwx.ul(this.tn, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.zr.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.nzi.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                dc.ycx(this.zr, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.nzi.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.nzi.bottom);
            }
        }
        TextView textView2 = this.rl;
        if (textView2 != null) {
            this.wk = textView2.getTextSize();
            this.rl.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.rl.getTextColors();
            this.zk = textColors2;
            if (textColors2 != null) {
                this.rl.setTextColor(-1);
            }
            this.ujb = this.rl.getAlpha();
            this.rl.setAlpha(0.85f);
            this.rl.setShadowLayer(0.0f, dc.zb(this.tn, 0.5f), dc.zb(this.tn, 0.5f), wwx.ul(this.tn, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.rl.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.qn.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.rl;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.qn;
                dc.ycx(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.bba;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.py.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.bba;
                Rect rect2 = this.py;
                dc.ycx(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.py.bottom);
            }
        }
        ImageView imageView3 = this.bba;
        if (imageView3 != null) {
            imageView3.setImageDrawable(wwx.sya(this.tn, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.yzp;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.ur = textColors3;
            if (textColors3 != null) {
                this.yzp.setTextColor(-1);
            }
            this.wr = this.yzp.getAlpha();
            this.yzp.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.yzp.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.giw.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.yzp;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.qn;
                dc.ycx(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.kgy;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.sg = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.kgy.setLayoutParams(layoutParams5);
            this.kgy.setBackgroundResource(wwx.dj(this.tn, "tt_shadow_fullscreen_top"));
        }
        zb(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    @SuppressLint({"ClickableViewAccessibility"})
    public void dj() {
        super.dj();
        this.bjp.ycx(this.sya);
        dc.ycx((View) this.rmy, (this.pmi || (this.thx & 1) == 1) ? 8 : 0);
        this.rmy.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (dj.this.dy()) {
                    dj djVar = dj.this;
                    djVar.oty.sya(djVar, view);
                }
            }
        });
        dc.ycx((View) this.xz, (!this.pmi || (this.thx & 2) == 2) ? 0 : 8);
        this.xz.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (dj.this.dy()) {
                    dj djVar = dj.this;
                    djVar.oty.dj(djVar, view);
                }
            }
        });
        this.oby.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (dj.this.dy()) {
                    dj djVar = dj.this;
                    djVar.oty.lud(djVar, view);
                }
            }
        });
        this.dc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dj.this.zb(false, true);
                dj.this.fby();
                dj.this.ul();
                dj.this.dy();
            }
        });
        this.bba.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (dj.this.dy()) {
                    dj djVar = dj.this;
                    djVar.oty.zb(djVar, view);
                }
            }
        });
        this.xym.setThumbOffset(0);
        this.xym.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.syc.zb.dj.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                if (dj.this.dy()) {
                    dj djVar = dj.this;
                    djVar.oty.ycx(djVar, i2, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!dj.this.uf && dj.this.tn != null) {
                    seekBar.setThumb(ea.ycx(pmi.ycx(), "tt_seek_thumb_press"));
                }
                if (dj.this.dy()) {
                    seekBar.setThumbOffset(0);
                    dj djVar = dj.this;
                    djVar.oty.zb(djVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!dj.this.uf && dj.this.tn != null) {
                    seekBar.setThumb(ea.ycx(pmi.ycx(), "tt_seek_thumb_normal"));
                }
                if (dj.this.dy()) {
                    seekBar.setThumbOffset(0);
                    dj djVar = dj.this;
                    djVar.oty.ycx(djVar, seekBar.getProgress());
                }
            }
        });
        this.xym.setOnTouchListener(this.uu);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bytedance.sdk.openadsdk.core.widget.thx.zb
    public void ea() {
        ycx(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void fby() {
        dc.lud(this.lt);
        dc.lud(this.nji);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bytedance.sdk.openadsdk.core.widget.thx.zb
    public boolean jc() {
        return this.uf;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void jw() {
        this.xym.setProgress(0);
        this.xym.setSecondaryProgress(0);
        this.rl.setText(wwx.ycx(this.tn, "tt_00_00"));
        this.zr.setText(wwx.ycx(this.tn, "tt_00_00"));
        dj(8);
        if (dv()) {
            this.dj.setVisibility(8);
        }
        ImageView imageView = this.fby;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        dj(8);
        dc.ycx(this.yi, 8);
        dc.ycx(this.jc, 8);
        dc.ycx((View) this.ea, 8);
        dc.ycx(this.ok, 8);
        thx thxVar = this.dv;
        if (thxVar != null) {
            thxVar.ycx(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void lt() {
        this.mp.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void lud() {
        this.mp.removeMessages(1);
        this.mp.sendMessageDelayed(this.mp.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void sya(boolean z) {
        TextView textView = this.ifb;
        if (textView != null) {
            dc.ycx((View) textView, (!this.pmi && z) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ul() {
        tn tnVar;
        dc.lt(this.lt);
        dc.lt(this.ul);
        dc.lud(this.nji);
        if (this.fby != null && (tnVar = this.wwx) != null && tnVar.ci() != null && this.wwx.ci().jc() != null) {
            dc.lt(this.fby);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.wwx.ci().jc(), this.wwx.ci().sya(), this.wwx.ci().zb(), this.fby, this.wwx);
        }
        if (this.lud.getVisibility() == 0) {
            dc.ycx((View) this.lud, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.sya.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.uf = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.sya.getLayoutParams();
            this.lv = marginLayoutParams.leftMargin;
            this.uz = marginLayoutParams.topMargin;
            this.ui = marginLayoutParams.width;
            this.hpv = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.sya.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.iq = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.dqs.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                dc.ycx(viewGroup, 0, 0, 0, 0);
            }
            zb(true);
            this.bba.setImageDrawable(wwx.sya(this.tn, "tt_shrink_video"));
            this.xym.setThumb(ea.ycx(this.tn, "tt_seek_thumb_fullscreen_selector"));
            this.xym.setThumbOffset(0);
            com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx((View) this.sya, false);
            lud(this.uf);
            dc.ycx(this.kgy, 8);
            if (!this.pmi) {
                dc.ycx((View) this.rmy, 8);
                dc.ycx((View) this.xz, 8);
            } else if ((this.thx & 1) == 1) {
                dc.ycx((View) this.rmy, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void zb(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = this.sya) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.uf = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.sya.getLayoutParams();
        marginLayoutParams.width = this.ui;
        marginLayoutParams.height = this.hpv;
        marginLayoutParams.leftMargin = this.lv;
        marginLayoutParams.topMargin = this.uz;
        this.sya.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.iq);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.dqs;
            dc.ycx(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        zb(true);
        this.bba.setImageDrawable(wwx.sya(this.tn, "tt_enlarge_video"));
        this.xym.setThumb(ea.ycx(this.tn, "tt_seek_thumb_normal"));
        this.xym.setThumbOffset(0);
        com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx((View) this.sya, true);
        lud(this.uf);
        dc.ycx(this.kgy, 8);
        if ((this.thx & 2) == 2) {
            dc.ycx((View) this.xz, 0);
        }
    }

    private void lud(boolean z) {
        if (z) {
            oty();
        } else {
            hf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void zb(boolean z) {
        int i2 = jc() ? this.aq : this.xkz;
        int iZb = jc() ? this.bh : this.syc;
        if (this.wie <= 0 || this.dy <= 0 || i2 <= 0) {
            return;
        }
        if (!thx() && !jc() && (this.thx & 8) != 8) {
            iZb = dc.zb(this.tn, 228.0f);
        }
        int i3 = this.dy;
        int i4 = this.wie;
        int i5 = (int) (i4 * ((i2 * 1.0f) / i3));
        if (i5 > iZb) {
            i2 = (int) (i3 * ((iZb * 1.0f) / i4));
        } else {
            iZb = i5;
        }
        if (!z && !jc()) {
            i2 = this.xkz;
            iZb = this.syc;
        }
        this.dj.ycx(i2, iZb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public boolean zb(int i2) {
        SeekBar seekBar = this.xym;
        return seekBar != null && i2 > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(Context context, View view) {
        super.ycx(context, view);
        this.xz = (TextView) view.findViewById(wie.pvm);
        this.rmy = (ImageView) view.findViewById(wie.yl);
        this.kgy = view.findViewById(wie.sjd);
        this.oby = (ImageView) view.findViewById(wie.pks);
        this.ifb = (TextView) view.findViewById(wie.znc);
        this.yzp = (TextView) view.findViewById(wie.pk);
        this.dwi = (TextView) view.findViewById(wie.dw);
        this.nji = view.findViewById(wie.rzo);
        this.dc = (ImageView) view.findViewById(wie.f4if);
        TextView textView = (TextView) view.findViewById(wie.ko);
        this.sz = textView;
        textView.setText(wwx.ycx(context, "tt_video_retry_des_txt"));
        this.xym = (SeekBar) view.findViewById(wie.ab);
        this.rl = (TextView) view.findViewById(wie.kdr);
        this.zr = (TextView) view.findViewById(wie.rt);
        this.yi = view.findViewById(wie.gi);
        this.bba = (ImageView) view.findViewById(wie.eai);
        this.jw = view.findViewById(wie.pyn);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(String str) {
        TextView textView = this.ifb;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.yzp;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(int i2) {
        View view = this.yi;
        if (view == null || view.getVisibility() != 0) {
            this.xym.setProgress(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(long j, long j2) {
        this.rl.setText(com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j2));
        this.zr.setText(com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j));
        this.xym.setProgress(com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    public void ycx() {
        ycx(false, this.pmi);
        uh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(long j) {
        this.zr.setText(com.bykv.vk.openvk.ycx.ycx.zb.dj.ycx.ycx(j));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    @SuppressLint({"ClickableViewAccessibility"})
    public void ycx(tn tnVar, WeakReference<Context> weakReference, boolean z) {
        String strYcx;
        tn tnVar2;
        if (tnVar == null) {
            return;
        }
        ycx(this.sya, pmi.ycx());
        ycx(false, this.pmi);
        dc.ycx(this.jc, 0);
        dc.ycx((View) this.ea, 0);
        dc.ycx(this.ok, 0);
        if (this.ea != null && (tnVar2 = this.wwx) != null && tnVar2.ci() != null && this.wwx.ci().jc() != null) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.wwx.ci().jc(), this.wwx.ci().sya(), this.wwx.ci().zb(), this.ea, this.wwx);
        }
        dc.ycx((View) this.ry, 0);
        int iLiq = tnVar.liq();
        if (iLiq != 4) {
            Context context = this.tn;
            if (iLiq != 5) {
                strYcx = wwx.ycx(context, "tt_video_mobile_go_detail");
            } else {
                strYcx = wwx.ycx(context, "tt_video_dial_phone");
            }
        } else {
            strYcx = wwx.ycx(this.tn, "tt_video_download_apk");
        }
        TextView textView = this.ry;
        if (textView != null) {
            textView.setText(strYcx);
            this.ry.setOnClickListener(this.av);
            this.ry.setOnTouchListener(this.av);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bykv.vk.openvk.ycx.ycx.ycx.dj.zb
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void ycx(tn tnVar, WeakReference weakReference, boolean z) {
        ycx(tnVar, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what != 1) {
            return;
        }
        ea();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(boolean z, boolean z2, boolean z3) {
        dc.ycx(this.yi, 0);
        if (this.uf) {
            dc.ycx(this.kgy, 0);
            dc.ycx((View) this.yzp, 0);
        } else if (z3) {
            dc.ycx(this.kgy, 8);
        }
        dc.ycx((View) this.lud, (!z || this.lt.getVisibility() == 0) ? 8 : 0);
        if (!this.pmi && !this.uf) {
            if ((this.thx & 1) != 1 && !z3) {
                dc.ycx((View) this.rmy, 0);
            }
            dc.ycx((View) this.xz, z3 ? 8 : 0);
        }
        dc.ycx((View) this.rl, 0);
        dc.ycx((View) this.zr, 0);
        dc.ycx((View) this.xym, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud
    public void ycx(boolean z, boolean z2) {
        dc.ycx(this.yi, 8);
        dc.ycx(this.kgy, 8);
        dc.ycx((View) this.lud, 8);
        if (!this.pmi && !this.uf) {
            dc.ycx((View) this.rmy, 8);
            if ((this.thx & 2) != 2) {
                dc.ycx((View) this.xz, 8);
            }
        } else if ((this.thx & 1) == 1) {
            dc.ycx((View) this.rmy, 8);
        }
        if (z2) {
            dc.ycx((View) this.rmy, 8);
            dc.ycx((View) this.xz, 8);
        }
        sya(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lud, com.bytedance.sdk.openadsdk.core.widget.htf.ycx
    public void ycx(View view, boolean z) {
        if (jc()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            tn tnVar = this.wwx;
            if (tnVar != null && !TextUtils.isEmpty(tnVar.spv())) {
                ycx(this.wwx.spv());
            }
            this.dwi.setText(str);
        } else {
            ycx("");
            this.dwi.setText("");
        }
        if (this.hf) {
            return;
        }
        sya(this.pmi && !this.uf);
        if (dy()) {
            this.oty.ycx(this, view, true, this.lt.getVisibility() != 0);
        }
    }
}
