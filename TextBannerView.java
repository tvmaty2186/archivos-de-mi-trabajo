package com.newleaf.app.android.victor.view.bannertextview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import defpackage.bh7;
import defpackage.bia;
import defpackage.gi5;
import defpackage.ji1;
import defpackage.jq4;
import defpackage.re8;
import defpackage.xu2;
import defpackage.z69;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class TextBannerView extends RelativeLayout {
    public final SafeViewFlipper a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final int f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2412i;
    public final int j;
    public int k;
    public final int l;
    public final int m;
    public List n;
    public boolean o;
    public boolean p;
    public Animation q;
    public Animation r;
    public final gi5 s;
    public final String t;
    public final xu2 u;

    public TextBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 3000;
        this.c = 1;
        this.d = -16777216;
        this.e = 16;
        this.f = 19;
        this.g = false;
        this.f2411h = 0;
        this.f2412i = R.anim.baner_text_anim_right_in;
        this.j = R.anim.baner_text_anim_left_out;
        this.k = 1500;
        this.l = -1;
        this.m = 0;
        this.s = new gi5(this, 27);
        this.t = "";
        this.u = new xu2(this, 3);
        TypedArray typedArray = null;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.x, 0, 0);
            this.b = typedArrayObtainStyledAttributes.getInteger(4, this.b);
            this.c = typedArrayObtainStyledAttributes.getInteger(5, 1);
            this.d = typedArrayObtainStyledAttributes.getColor(6, this.d);
            if (typedArrayObtainStyledAttributes.hasValue(7)) {
                int dimension = (int) typedArrayObtainStyledAttributes.getDimension(7, this.e);
                this.e = dimension;
                this.e = (int) ((dimension / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
            }
            int i2 = typedArrayObtainStyledAttributes.getInt(3, 0);
            if (i2 == 0) {
                this.f = 51;
            } else if (i2 == 1) {
                this.f = 17;
            } else if (i2 == 2) {
                this.f = 53;
            }
            typedArrayObtainStyledAttributes.hasValue(0);
            this.k = typedArrayObtainStyledAttributes.getInt(0, this.k);
            this.g = typedArrayObtainStyledAttributes.hasValue(1);
            int i3 = typedArrayObtainStyledAttributes.getInt(1, this.f2411h);
            this.f2411h = i3;
            if (!this.g) {
                this.f2412i = R.anim.baner_text_anim_right_in;
                this.j = R.anim.baner_text_anim_left_out;
            } else if (i3 == 0) {
                this.f2412i = R.anim.baner_text_anim_bottom_in;
                this.j = R.anim.baner_text_anim_top_out;
            } else if (i3 == 1) {
                this.f2412i = R.anim.baner_text_anim_top_in;
                this.j = R.anim.baner_text_anim_bottom_out;
            } else if (i3 == 2) {
                this.f2412i = R.anim.baner_text_anim_right_in;
                this.j = R.anim.baner_text_anim_left_out;
            } else if (i3 == 3) {
                this.f2412i = R.anim.baner_text_anim_left_in;
                this.j = R.anim.baner_text_anim_right_out;
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(2, this.l);
            this.l = i4;
            if (i4 == 0) {
                this.l = 17;
            } else if (i4 != 1) {
                this.l = 1;
            } else {
                this.l = 9;
            }
            int i5 = typedArrayObtainStyledAttributes.getInt(8, this.m);
            this.m = i5;
            if (i5 == 1) {
                this.m = 1;
            } else if (i5 == 2) {
                this.m = 2;
            } else if (i5 == 3) {
                this.m = 3;
            }
            typedArrayObtainStyledAttributes.recycle();
            SafeViewFlipper safeViewFlipper = new SafeViewFlipper(getContext());
            this.a = safeViewFlipper;
            safeViewFlipper.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            addView(this.a);
            c();
        } catch (Throwable th) {
            if (0 != 0) {
                typedArray.recycle();
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        this.n = arrayList;
        if (arrayList.size() == 0) {
            return;
        }
        SafeViewFlipper safeViewFlipper = this.a;
        safeViewFlipper.removeAllViews();
        removeAllViews();
        addView(safeViewFlipper);
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            TextView textView = new TextView(getContext());
            b(textView, i2);
            textView.setCompoundDrawablePadding(z69.a(7.0f));
            int i3 = (int) ((20.0f * getResources().getDisplayMetrics().density) + 0.5f);
            Drawable drawable = (Drawable) arrayList2.get(i2);
            drawable.setBounds(0, 0, i3, i3);
            if (ji1.x()) {
                textView.setCompoundDrawables(null, null, drawable, null);
            } else {
                textView.setCompoundDrawables(drawable, null, null, null);
            }
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            linearLayout.setGravity(this.f);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
            if (this.n.size() > 1) {
                safeViewFlipper.addView(linearLayout, i2);
                c();
            } else {
                addView(linearLayout);
            }
        }
    }

    public final void b(TextView textView, int i2) {
        textView.setText((CharSequence) this.n.get(i2));
        textView.setMaxLines(this.c);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(this.d);
        textView.setTextSize(this.e);
        textView.setGravity(this.f);
        textView.getPaint().setFlags(this.l);
        textView.setTypeface(null, this.m);
    }

    public final void c() {
        if (this.o || this.p) {
            return;
        }
        this.o = true;
        postDelayed(this.s, this.b);
    }

    public String getCurrentData() {
        View currentView;
        try {
            SafeViewFlipper safeViewFlipper = this.a;
            if (safeViewFlipper == null || (currentView = safeViewFlipper.getCurrentView()) == null) {
                return null;
            }
            return (String) currentView.getTag(R.id.key_text_banner_tag);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p = false;
        c();
        Lazy lazy = bia.b;
        bh7.u().a(this.u);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.p = true;
        boolean z = this.o;
        SafeViewFlipper safeViewFlipper = this.a;
        if (z) {
            removeCallbacks(this.s);
            this.o = false;
            if (safeViewFlipper != null) {
                safeViewFlipper.stopFlipping();
                safeViewFlipper.clearAnimation();
            }
        }
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException unused) {
            if (safeViewFlipper != null) {
                try {
                    safeViewFlipper.stopFlipping();
                } catch (Exception unused2) {
                }
            }
        }
        Animation animation = this.q;
        if (animation != null) {
            animation.setAnimationListener(null);
        }
        Animation animation2 = this.r;
        if (animation2 != null) {
            animation2.setAnimationListener(null);
        }
        Lazy lazy = bia.b;
        bh7.u().e(this.u);
    }

    public void setAnimDuration(int i2) {
        this.k = i2;
    }

    public void setAnimInterval(int i2) {
        this.b = i2;
    }

    public void setBTextColor(int i2) {
        this.d = i2;
    }

    public void setBTextSize(int i2) {
        this.e = i2;
    }

    public void setDatas(List<String> list) {
        this.n = list;
        SafeViewFlipper safeViewFlipper = this.a;
        safeViewFlipper.removeAllViews();
        List list2 = this.n;
        if (list2 == null || list2.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            TextView textView = new TextView(getContext());
            textView.setTag(R.id.key_text_banner_tag, this.n.get(i2));
            b(textView, i2);
            safeViewFlipper.addView(textView, i2);
        }
    }

    public void setMaxLine(int i2) {
        this.c = i2;
        List list = this.n;
        if (list == null || list.size() == 0) {
            return;
        }
        SafeViewFlipper safeViewFlipper = this.a;
        safeViewFlipper.removeAllViews();
        for (int i3 = 0; i3 < this.n.size(); i3++) {
            TextView textView = new TextView(getContext());
            b(textView, i3);
            safeViewFlipper.addView(textView, i3);
        }
    }

    public void setItemOnClickListener(jq4 jq4Var) {
    }

    public TextBannerView(Context context) {
        this(context, null);
    }
}
