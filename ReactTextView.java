package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.yoga.YogaMeasureMode;
import defpackage.caa;
import defpackage.d7b;
import defpackage.daa;
import defpackage.e13;
import defpackage.e94;
import defpackage.fl8;
import defpackage.il1;
import defpackage.jh8;
import defpackage.jr0;
import defpackage.lu0;
import defpackage.pt;
import defpackage.qaa;
import defpackage.r3;
import defpackage.rv;
import defpackage.sl8;
import defpackage.t34;
import defpackage.vl8;
import defpackage.vq5;
import defpackage.wg3;
import defpackage.xi3;
import defpackage.yda;
import defpackage.yzb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ReactTextView extends AppCompatTextView implements jh8 {
    public static final ViewGroup.LayoutParams t = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f948i;
    public TextUtils.TruncateAt j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public int o;
    public boolean p;
    public boolean q;
    public Overflow r;
    public Spannable s;

    private ReactContext getReactContext() {
        Context context = getContext();
        return context instanceof yda ? (ReactContext) ((yda) context).getBaseContext() : (ReactContext) context;
    }

    @Override // defpackage.jh8
    public final int d(float f, float f2) {
        int i2;
        CharSequence text = getText();
        int id = getId();
        int i3 = (int) f;
        int i4 = (int) f2;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i4);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i3 >= lineLeft && i3 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i3);
                    fl8[] fl8VarArr = (fl8[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, fl8.class);
                    if (fl8VarArr != null) {
                        int length = text.length();
                        for (int i5 = 0; i5 < fl8VarArr.length; i5++) {
                            int spanStart = spanned.getSpanStart(fl8VarArr[i5]);
                            int spanEnd = spanned.getSpanEnd(fl8VarArr[i5]);
                            if (spanEnd >= offsetForHorizontal && (i2 = spanEnd - spanStart) <= length) {
                                id = fl8VarArr[i5].a;
                                length = i2;
                            }
                        }
                        return id;
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    xi3.f("ReactNative", "Crash in HorizontalMeasurementProvider: " + e.getMessage());
                }
            }
        }
        return id;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (d7b.d(this) != null) {
            r3 r3VarC = d7b.c(this);
            if (r3VarC instanceof wg3) {
                return ((wg3) r3VarC).n(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        r3 r3VarC = d7b.c(this);
        return (r3VarC != null && getMovementMethod() == null && (r3VarC instanceof vl8) && ((vl8) r3VarC).o(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    @Nullable
    public Spannable getSpanned() {
        return this.s;
    }

    public final void h() {
        if (!Float.isNaN(this.l)) {
            setTextSize(0, this.l);
        }
        if (Float.isNaN(this.n)) {
            return;
        }
        super.setLetterSpacing(this.n);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i() {
        this.f948i = Integer.MAX_VALUE;
        this.k = false;
        this.o = 0;
        this.p = false;
        this.q = false;
        this.j = TextUtils.TruncateAt.END;
        this.l = Float.NaN;
        this.m = Float.NaN;
        this.n = 0.0f;
        this.r = Overflow.VISIBLE;
        this.s = null;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                if (((t34) caaVar).l == drawable) {
                    invalidate();
                }
            }
        }
        super.invalidateDrawable(drawable);
    }

    public final void j() {
        i();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (getBackground() instanceof il1) {
            Drawable background = getBackground();
            background.getClass();
            setBackground(((il1) background).b);
        }
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            setJustificationMode(0);
        }
        setLayoutParams(t);
        TextUtils.TruncateAt truncateAt = null;
        super.setText((CharSequence) null);
        h();
        setGravity(8388659);
        setNumberOfLines(this.f948i);
        setAdjustFontSizeToFit(this.k);
        setLinkifyMask(this.o);
        setTextIsSelectable(this.p);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.j);
        setEnabled(true);
        if (i2 >= 26) {
            setFocusable(16);
        }
        setHyphenationFrequency(0);
        if (this.f948i != Integer.MAX_VALUE && !this.k) {
            truncateAt = this.j;
        }
        setEllipsize(truncateAt);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p) {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        } else {
            setTextIsSelectable(false);
        }
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                pt ptVar = ((t34) caaVar).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
                ptVar.e = true;
                ptVar.d();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                pt ptVar = ((t34) caaVar).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
                ptVar.e = false;
                ptVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Trace.beginSection(rv.r0("ReactTextView.onDraw"));
        try {
            Spannable spanned = getSpanned();
            if (this.k && spanned != null && this.q) {
                this.q = false;
                float width = getWidth();
                YogaMeasureMode yogaMeasureMode = YogaMeasureMode.EXACTLY;
                qaa.a(spanned, width, yogaMeasureMode, getHeight(), yogaMeasureMode, this.m, this.f948i, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, Build.VERSION.SDK_INT < 26 ? -1 : getJustificationMode(), getPaint());
                setText(spanned);
            }
            if (this.r != Overflow.VISIBLE) {
                lu0.p(this, canvas);
            }
            super.onDraw(canvas);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                pt ptVar = ((t34) caaVar).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
                ptVar.e = true;
                ptVar.d();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        super.onFocusChanged(z, i2, rect);
        r3 r3VarC = d7b.c(this);
        if (r3VarC != null && (r3VarC instanceof vl8) && getMovementMethod() == null) {
            ((vl8) r3VarC).u(z, i2, rect);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int lineRight;
        int id = getId();
        if (!(getText() instanceof Spanned) || e94.x(id) == 2) {
            return;
        }
        UIManagerModule uIManagerModule = (UIManagerModule) getReactContext().getNativeModule(UIManagerModule.class);
        yzb.f(uIManagerModule);
        Spanned spanned = (Spanned) getText();
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        daa[] daaVarArr = (daa[]) spanned.getSpans(0, spanned.length(), daa.class);
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        int length = daaVarArr.length;
        int i8 = 0;
        while (i8 < length) {
            daa daaVar = daaVarArr[i8];
            View viewResolveView = uIManagerModule.resolveView(daaVar.a);
            int spanStart = spanned.getSpanStart(daaVar);
            int lineForOffset = layout.getLineForOffset(spanStart);
            if (layout.getEllipsisCount(lineForOffset) > 0) {
                if (spanStart < layout.getEllipsisStart(lineForOffset) + layout.getLineStart(lineForOffset)) {
                    if (lineForOffset >= this.f948i && spanStart < layout.getLineEnd(lineForOffset)) {
                        int i9 = daaVar.b;
                        int i10 = daaVar.c;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
                        boolean z2 = layout.getParagraphDirection(lineForOffset) == -1;
                        if (spanStart == spanned.length() - 1) {
                            float lineWidth = (spanned.length() <= 0 || spanned.charAt(layout.getLineEnd(lineForOffset) + (-1)) != '\n') ? layout.getLineWidth(lineForOffset) : layout.getLineMax(lineForOffset);
                            if (z2) {
                                lineRight = i6 - ((int) lineWidth);
                            } else {
                                lineRight = (int) layout.getLineRight(lineForOffset);
                                lineRight -= i9;
                            }
                        } else {
                            int primaryHorizontal = (int) (z2 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart));
                            lineRight = z2 ? i6 - (((int) layout.getLineRight(lineForOffset)) - primaryHorizontal) : primaryHorizontal;
                            if (zIsRtlCharAt) {
                                lineRight -= i9;
                            }
                        }
                        int totalPaddingRight = (zIsRtlCharAt ? getTotalPaddingRight() : getTotalPaddingLeft()) + lineRight;
                        int i11 = i2 + totalPaddingRight;
                        int lineBaseline = (layout.getLineBaseline(lineForOffset) + getTotalPaddingTop()) - i10;
                        int i12 = i3 + lineBaseline;
                        viewResolveView.setVisibility((i6 <= totalPaddingRight || i7 <= lineBaseline) ? 8 : 0);
                        viewResolveView.layout(i11, i12, i9 + i11, i10 + i12);
                    }
                }
                viewResolveView.setVisibility(8);
            } else if (lineForOffset >= this.f948i) {
                viewResolveView.setVisibility(8);
            } else {
                viewResolveView.setVisibility(8);
            }
            i8++;
            uIManagerModule = uIManagerModule;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        Trace.beginSection(rv.r0("ReactTextView.onMeasure"));
        try {
            super.onMeasure(i2, i3);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                pt ptVar = ((t34) caaVar).k;
                ((e13) ptVar.c).a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
                ptVar.e = false;
                ptVar.d();
            }
        }
    }

    public void setAdjustFontSizeToFit(boolean z) {
        this.k = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        lu0.n0(this, Integer.valueOf(i2));
    }

    public void setBorderRadius(float f) {
        lu0.p0(this, BorderRadiusProp.values()[BorderRadiusProp.BORDER_RADIUS.ordinal()], Float.isNaN(f) ? null : new vq5(jr0.S(f), LengthPercentageType.POINT));
    }

    public void setBorderStyle(@Nullable String str) {
        lu0.q0(this, str == null ? null : BorderStyle.fromString(str));
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i2) {
        super.setBreakStrategy(i2);
        this.q = true;
    }

    public void setEllipsizeLocation(@Nullable TextUtils.TruncateAt truncateAt) {
        this.j = truncateAt;
    }

    public void setFontSize(float f) {
        this.l = (float) (this.k ? Math.ceil(jr0.W(f, Float.NaN)) : Math.ceil(jr0.U(f)));
        h();
    }

    public void setGravityHorizontal(int i2) {
        if (i2 == 0) {
            i2 = 8388611;
        }
        setGravity(i2 | (getGravity() & (-8388616)));
    }

    public void setGravityVertical(int i2) {
        if (i2 == 0) {
            i2 = 48;
        }
        setGravity(i2 | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i2) {
        super.setHyphenationFrequency(i2);
        this.q = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.q = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        this.n = jr0.U(f) / this.l;
        h();
    }

    public void setLinkifyMask(int i2) {
        this.o = i2;
    }

    public void setMinimumFontSize(float f) {
        this.m = f;
        this.q = true;
    }

    public void setNumberOfLines(int i2) {
        if (i2 == 0) {
            i2 = Integer.MAX_VALUE;
        }
        this.f948i = i2;
        setMaxLines(i2);
        this.q = true;
    }

    public void setOverflow(@Nullable String str) {
        if (str == null) {
            this.r = Overflow.VISIBLE;
        } else {
            Overflow overflowFromString = Overflow.fromString(str);
            if (overflowFromString == null) {
                overflowFromString = Overflow.VISIBLE;
            }
            this.r = overflowFromString;
        }
        invalidate();
    }

    public void setSpanned(Spannable spannable) {
        this.s = spannable;
        this.q = true;
    }

    public void setText(sl8 sl8Var) {
        Trace.beginSection(rv.r0("ReactTextView.setText(ReactTextUpdate)"));
        try {
            this.f947h = sl8Var.c;
            if (getLayoutParams() == null) {
                setLayoutParams(t);
            }
            Spannable spannable = sl8Var.a;
            int i2 = this.o;
            if (i2 > 0) {
                Linkify.addLinks(spannable, i2);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannable);
            float f = sl8Var.d;
            float f2 = sl8Var.e;
            float f3 = sl8Var.f;
            float f4 = sl8Var.g;
            if (f != -1.0f && f2 != -1.0f && f3 != -1.0f && f4 != -1.0f) {
                setPadding((int) Math.floor(f), (int) Math.floor(f2), (int) Math.floor(f3), (int) Math.floor(f4));
            }
            int i3 = sl8Var.f4133h;
            if (i3 != getGravityHorizontal()) {
                setGravityHorizontal(i3);
            }
            int breakStrategy = getBreakStrategy();
            int i4 = sl8Var.f4134i;
            if (breakStrategy != i4) {
                setBreakStrategy(i4);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                int justificationMode = getJustificationMode();
                int i5 = sl8Var.j;
                if (justificationMode != i5) {
                    setJustificationMode(i5);
                }
            }
            requestLayout();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z) {
        this.p = z;
        super.setTextIsSelectable(z);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.f947h && (getText() instanceof Spanned)) {
            Spanned spanned = (Spanned) getText();
            for (caa caaVar : (caa[]) spanned.getSpans(0, spanned.length(), caa.class)) {
                if (((t34) caaVar).l == drawable) {
                    return true;
                }
            }
        }
        return super.verifyDrawable(drawable);
    }
}
