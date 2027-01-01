package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.a5;
import defpackage.ap0;
import defpackage.bh7;
import defpackage.bp0;
import defpackage.cp0;
import defpackage.d6b;
import defpackage.gha;
import defpackage.ie0;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.ji1;
import defpackage.jn4;
import defpackage.jt5;
import defpackage.l2c;
import defpackage.lb0;
import defpackage.re8;
import defpackage.w34;
import defpackage.x94;
import defpackage.xo0;
import defpackage.z69;
import defpackage.zo0;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/view/BookCoverView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/newleaf/app/android/victor/view/BookCoverView$CoverCornerMode;", "mode", "", "setCoverCornerMode", "(Lcom/newleaf/app/android/victor/view/BookCoverView$CoverCornerMode;)V", "", "text", "setStatusText", "(Ljava/lang/CharSequence;)V", "Ld6b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Ld6b;", "mBinding", "ap0", "CoverCornerMode", "bp0", "cp0", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookCoverView extends ConstraintLayout {
    public static final LinkedHashMap I = new LinkedHashMap();
    public int A;
    public String B;
    public CoverCornerMode C;
    public final int D;
    public final Float E;
    public final Integer F;
    public bp0 G;
    public cp0 H;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public View t;
    public View u;
    public ImageView v;
    public ImageView w;
    public int x;
    public int y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/BookCoverView$CoverCornerMode;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "com/newleaf/app/android/victor/view/a", "ALL", "TOP", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum CoverCornerMode {
        ALL(0),
        TOP(1);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static final a Companion = new a();

        CoverCornerMode(int i2) {
            this.value = i2;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookCoverView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        CoverCornerMode coverCornerMode;
        super(context, attributeSet, i2);
        context.getClass();
        this.mBinding = kotlin.a.b(new a5(this, 4));
        this.y = Integer.MIN_VALUE;
        CoverCornerMode coverCornerMode2 = CoverCornerMode.TOP;
        this.C = coverCornerMode2;
        this.D = z69.a(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.d);
        typedArrayObtainStyledAttributes.getClass();
        a aVar = CoverCornerMode.Companion;
        int i3 = typedArrayObtainStyledAttributes.getInt(0, coverCornerMode2.getValue());
        aVar.getClass();
        CoverCornerMode[] coverCornerModeArrValues = CoverCornerMode.values();
        int length = coverCornerModeArrValues.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                coverCornerMode = null;
                break;
            }
            coverCornerMode = coverCornerModeArrValues[i4];
            if (coverCornerMode.getValue() == i3) {
                break;
            } else {
                i4++;
            }
        }
        this.C = coverCornerMode == null ? CoverCornerMode.TOP : coverCornerMode;
        this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, z69.a(0.0f));
        this.E = typedArrayObtainStyledAttributes.hasValue(1) ? Float.valueOf(typedArrayObtainStyledAttributes.getDimension(1, 0.0f) / getResources().getDisplayMetrics().density) : null;
        this.F = typedArrayObtainStyledAttributes.hasValue(3) ? Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0)) : null;
        typedArrayObtainStyledAttributes.recycle();
        if (this.x != R.drawable.bg_rs_fills_backgrounds_bg_2_r12) {
            this.x = R.drawable.bg_rs_fills_backgrounds_bg_2_r12;
            setBackgroundResource(R.drawable.bg_rs_fills_backgrounds_bg_2_r12);
        }
        q();
    }

    private final d6b getMBinding() {
        return (d6b) this.mBinding.getValue();
    }

    public static int s(TextPaint textPaint, String str) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        jt5 jt5Var = new jt5(str);
        if (!jt5Var.hasNext()) {
            gha.e();
            return 0;
        }
        float fMeasureText = textPaint2.measureText((String) jt5Var.next());
        while (jt5Var.hasNext()) {
            fMeasureText = Math.max(fMeasureText, textPaint2.measureText((String) jt5Var.next()));
        }
        int i2 = (int) fMeasureText;
        if (i2 < 1) {
            i2 = 1;
        }
        StaticLayout.Builder lineSpacing = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint2, i2 + 1).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setLineSpacing(0.0f, 1.0f);
        lineSpacing.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            lineSpacing.setUseLineSpacingFromFallbacks(true);
        }
        return lineSpacing.build().getHeight();
    }

    public static /* synthetic */ void u(BookCoverView bookCoverView, jn4 jn4Var, boolean z, boolean z2, int i2, int i3) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            i2 = R.drawable.bg_rs_fills_backgrounds_bg_2_r12;
        }
        bookCoverView.t(jn4Var, z, z2, i2);
    }

    public final void A(String str, boolean z) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        AppCompatImageView appCompatImageView = getMBinding().v;
        appCompatImageView.getClass();
        if (!Intrinsics.b(str, this.B) || appCompatImageView.getWidth() <= 0 || appCompatImageView.getHeight() <= 0) {
            return;
        }
        Set set = x94.a;
        x94.g(str, appCompatImageView, numValueOf, numValueOf, null, new Pair(Integer.valueOf(appCompatImageView.getWidth()), Integer.valueOf(appCompatImageView.getHeight())), false, false, z, new ImageProcessOptions(Integer.valueOf(appCompatImageView.getWidth()), null, null, 6, null), 2896);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        HallWatchHistoryProgress hallWatchHistoryProgress = getMBinding().w;
        int height = getMBinding().u.getHeight();
        float fA = this.C == CoverCornerMode.ALL ? z69.a(12.0f) : 0.0f;
        hallWatchHistoryProgress.getClass();
        if (height < 0) {
            height = 0;
        }
        float f = fA >= 0.0f ? fA : 0.0f;
        if (hallWatchHistoryProgress.j == height && hallWatchHistoryProgress.k == f) {
            return;
        }
        hallWatchHistoryProgress.j = height;
        hallWatchHistoryProgress.k = f;
        hallWatchHistoryProgress.l = true;
        hallWatchHistoryProgress.invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        cp0 cp0VarR;
        cp0 cp0Var;
        int iResolveSize = View.resolveSize(z69.a(111.0f), i2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iResolveSize, 1073741824);
        int iHashCode = getResources().getConfiguration().hashCode();
        int i4 = getResources().getDisplayMetrics().densityDpi;
        int iFloatToRawIntBits = Float.floatToRawIntBits(getMBinding().x.getTextSize());
        int iFloatToRawIntBits2 = Float.floatToRawIntBits(getMBinding().A.getTextSize());
        Typeface typeface = getMBinding().x.getTypeface();
        int iHashCode2 = typeface != null ? typeface.hashCode() : 0;
        Typeface typeface2 = getMBinding().A.getTypeface();
        bp0 bp0Var = new bp0(iHashCode, i4, iFloatToRawIntBits, iFloatToRawIntBits2, iHashCode2, typeface2 != null ? typeface2.hashCode() : 0);
        if (!Intrinsics.b(this.G, bp0Var) || (cp0Var = this.H) == null) {
            LinkedHashMap linkedHashMap = I;
            synchronized (linkedHashMap) {
                try {
                    cp0VarR = (cp0) linkedHashMap.get(bp0Var);
                    if (cp0VarR == null) {
                        cp0VarR = r();
                        if (linkedHashMap.size() >= 8) {
                            linkedHashMap.clear();
                        }
                        linkedHashMap.put(bp0Var, cp0VarR);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.G = bp0Var;
            this.H = cp0VarR;
            cp0Var = cp0VarR;
        }
        if (getMBinding().x.getLayoutParams().height != cp0Var.a) {
            getMBinding().x.getLayoutParams().height = cp0Var.a;
        }
        if (getMBinding().A.getLayoutParams().height != cp0Var.b) {
            getMBinding().A.getLayoutParams().height = cp0Var.b;
        }
        if (getMBinding().z.getLayoutParams().height != cp0Var.b) {
            getMBinding().z.getLayoutParams().height = cp0Var.b;
        }
        int iA = z69.a(6.0f) + cp0Var.a + cp0Var.b;
        getMBinding().q.getLayoutParams().height = iA;
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            boolean z = this.C == CoverCornerMode.TOP;
            int i5 = iResolveSize - (z ? 0 : this.D * 2);
            if (i5 < 0) {
                i5 = 0;
            }
            i3 = View.MeasureSpec.makeMeasureSpec(View.resolveSize(z69.a(8.0f) + (z ? 0 : this.D) + ((i5 * 148) / 111) + iA, i3), 1073741824);
        }
        super.onMeasure(iMakeMeasureSpec, i3);
    }

    public final void q() {
        int iA;
        int iA2;
        int i2 = b.$EnumSwitchMapping$0[this.C.ordinal()];
        Float f = this.E;
        if (i2 == 1) {
            getMBinding().u.setRadius(f != null ? f.floatValue() : 12.0f);
        } else if (i2 != 2) {
            l2c.g();
            return;
        } else {
            float fFloatValue = f != null ? f.floatValue() : 12.0f;
            getMBinding().u.q(fFloatValue, fFloatValue);
        }
        boolean z = this.C == CoverCornerMode.TOP;
        ViewGroup.LayoutParams layoutParams = getMBinding().u.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            int i3 = this.D;
            int i4 = z ? 0 : i3;
            layoutParams2.setMarginStart(i4);
            layoutParams2.setMarginEnd(i4);
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = z ? 0 : i3;
            getMBinding().u.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = getMBinding().x.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            int iA3 = z69.a(8.0f);
            layoutParams4.setMarginStart(iA3);
            layoutParams4.setMarginEnd(iA3);
            getMBinding().x.setLayoutParams(layoutParams4);
        }
        ViewGroup.LayoutParams layoutParams5 = getMBinding().A.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams5 : null;
        if (layoutParams6 != null) {
            int iA4 = z69.a(8.0f);
            layoutParams6.setMarginStart(iA4);
            layoutParams6.setMarginEnd(iA4);
            getMBinding().A.setLayoutParams(layoutParams6);
        }
        ViewGroup.LayoutParams layoutParams7 = getMBinding().z.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams8 = layoutParams7 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams7 : null;
        if (layoutParams8 != null) {
            int iA5 = z69.a(8.0f);
            layoutParams8.setMarginStart(iA5);
            layoutParams8.setMarginEnd(iA5);
            getMBinding().z.setLayoutParams(layoutParams8);
        }
        Integer num = this.F;
        if (num != null) {
            iA = num.intValue();
        } else {
            iA = z69.a(z ? 4 : 2);
        }
        ViewGroup.LayoutParams layoutParams9 = getMBinding().t.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams10 = layoutParams9 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams9 : null;
        if (layoutParams10 != null) {
            layoutParams10.setMarginStart(iA);
            ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin = iA;
            getMBinding().t.setLayoutParams(layoutParams10);
        }
        if (num != null) {
            iA2 = num.intValue();
        } else {
            iA2 = z69.a(z ? 5 : 2);
        }
        ViewStub viewStub = (ViewStub) getMBinding().r.a;
        ViewGroup.LayoutParams layoutParams11 = viewStub != null ? viewStub.getLayoutParams() : null;
        ConstraintLayout.LayoutParams layoutParams12 = layoutParams11 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams11 : null;
        if (layoutParams12 != null) {
            layoutParams12.setMarginEnd(iA2);
            ((ViewGroup.MarginLayoutParams) layoutParams12).topMargin = iA2;
            ViewStub viewStub2 = (ViewStub) getMBinding().r.a;
            if (viewStub2 != null) {
                viewStub2.setLayoutParams(layoutParams12);
            }
        }
        ImageView imageView = this.w;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams13 = imageView.getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams14 = layoutParams13 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams13 : null;
            if (layoutParams14 != null) {
                layoutParams14.setMarginEnd(iA2);
                ((ViewGroup.MarginLayoutParams) layoutParams14).topMargin = iA2;
                imageView.setLayoutParams(layoutParams14);
            }
        }
        requestLayout();
    }

    public final cp0 r() {
        int iCeil = ((int) Math.ceil(TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics()))) * 2;
        int iCeil2 = (int) Math.ceil(TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
        int iMax = Math.max(z69.a(32.0f), iCeil);
        TextPaint paint = getMBinding().x.getPaint();
        paint.getClass();
        int iMax2 = Math.max(iMax, s(paint, "Ag العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文\nAg العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文"));
        int iMax3 = Math.max(z69.a(14.0f), iCeil2);
        TextPaint paint2 = getMBinding().A.getPaint();
        paint2.getClass();
        return new cp0(iMax2, Math.max(iMax3, s(paint2, "Ag العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文")));
    }

    public final void setCoverCornerMode(@NotNull CoverCornerMode mode) {
        mode.getClass();
        if (this.C == mode) {
            return;
        }
        this.C = mode;
        q();
    }

    public final void setStatusText(@NotNull CharSequence text) {
        text.getClass();
        TextView textView = getMBinding().y;
        textView.getClass();
        textView.setVisibility(8);
        TextView textView2 = getMBinding().A;
        textView2.getClass();
        textView2.setVisibility(8);
        TextView textView3 = getMBinding().z;
        textView3.getClass();
        textView3.setVisibility(0);
        HallWatchHistoryProgress hallWatchHistoryProgress = getMBinding().w;
        hallWatchHistoryProgress.getClass();
        hallWatchHistoryProgress.setVisibility(8);
        View view = getMBinding().B;
        view.getClass();
        view.setVisibility(8);
        getMBinding().z.setTextColor(ji1.g(R.color.rs_texticon_default_primary));
        getMBinding().z.setText(text);
    }

    public final void t(jn4 jn4Var, boolean z, boolean z2, int i2) {
        this.B = jn4Var != null ? jn4Var.getBook_pic() : null;
        String book_pic = jn4Var != null ? jn4Var.getBook_pic() : null;
        AppCompatImageView appCompatImageView = getMBinding().v;
        appCompatImageView.getClass();
        int i3 = 1;
        if (appCompatImageView.getWidth() > 0 && appCompatImageView.getHeight() > 0) {
            A(book_pic, jn4Var != null && jn4Var.loadCoverWithArgb8888());
        } else if (!appCompatImageView.isLaidOut() || appCompatImageView.isLayoutRequested()) {
            appCompatImageView.addOnLayoutChangeListener(new ie0(this, book_pic, jn4Var, i3));
        } else {
            A(book_pic, jn4Var != null && jn4Var.loadCoverWithArgb8888());
        }
        TextView textView = getMBinding().x;
        String book_title = jn4Var != null ? jn4Var.getBook_title() : null;
        String strConcat = "";
        if (book_title == null) {
            book_title = "";
        }
        textView.setText(book_title);
        getMBinding().x.getClass();
        if (jn4Var != null) {
            jn4Var.getBook_title();
        }
        TextView textView2 = getMBinding().y;
        String strBookPlayCount = jn4Var != null ? jn4Var.bookPlayCount() : null;
        if (strBookPlayCount == null) {
            strBookPlayCount = "";
        }
        textView2.setText(strBookPlayCount);
        TextView textView3 = getMBinding().y;
        textView3.getClass();
        textView3.setVisibility((!z || z2) ? 8 : 0);
        View view = getMBinding().B;
        view.getClass();
        view.setVisibility((z || z2) ? 0 : 8);
        TextView textView4 = getMBinding().A;
        String strBookTag = jn4Var != null ? jn4Var.bookTag() : null;
        if (strBookTag != null) {
            if (StringsKt.V(strBookTag)) {
                strBookTag = null;
            }
            if (strBookTag != null) {
                strConcat = d.y(strBookTag, SubSlotAdStatusManager.SPLIT_S, false) ? strBookTag : SubSlotAdStatusManager.SPLIT_S.concat(strBookTag);
            }
        }
        TextPaint paint = getMBinding().A.getPaint();
        paint.getClass();
        textView4.setText(bh7.V(paint, strConcat));
        TextView textView5 = getMBinding().A;
        textView5.getClass();
        textView5.setVisibility(!z2 ? 0 : 8);
        TextView textView6 = getMBinding().z;
        textView6.getClass();
        textView6.setVisibility(z2 ? 0 : 8);
        HallWatchHistoryProgress hallWatchHistoryProgress = getMBinding().w;
        hallWatchHistoryProgress.getClass();
        hallWatchHistoryProgress.setVisibility(z2 ? 0 : 8);
        getMBinding().t.h(jn4Var != null ? jn4Var.getBook_mark() : null);
        if (this.x != i2) {
            this.x = i2;
            setBackgroundResource(i2);
        }
        if (z2) {
            int readEpisode = jn4Var != null ? jn4Var.getReadEpisode() : 0;
            int chapter_count = jn4Var != null ? jn4Var.getChapter_count() : 0;
            String strP = ji1.p(R.string.ep_d, Integer.valueOf(readEpisode));
            strP.getClass();
            String strP2 = ji1.p(R.string.ep_d, Integer.valueOf(chapter_count));
            strP2.getClass();
            y(strP, strP2, chapter_count > 0 ? jg8.c(readEpisode / chapter_count, 0.0f, 1.0f) : 0.0f, true);
        }
    }

    public final void v(boolean z, boolean z2, Function1 function1) {
        View viewFindViewById;
        ImageView imageView = this.w;
        if (!z) {
            if (imageView != null) {
                imageView.setVisibility(8);
                imageView.setOnClickListener(null);
                return;
            }
            return;
        }
        if (imageView == null) {
            ViewStub viewStub = (ViewStub) getMBinding().r.a;
            if (viewStub == null || (viewFindViewById = viewStub.inflate()) == null) {
                viewFindViewById = findViewById(R.id.book_cover_collect_action);
                viewFindViewById.getClass();
            }
            imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
            if (imageView == null) {
                j2b.h("Book cover collect action inflate failed.");
                return;
            }
            this.w = imageView;
        }
        int i2 = 0;
        imageView.setVisibility(0);
        imageView.setImageResource(z2 ? R.drawable.icon_collect_yellow_16 : R.drawable.icon_collect_white_16);
        imageView.setContentDescription(ji1.o(z2 ? R.string.description_un_collect : R.string.description_collect));
        imageView.setOnClickListener(new zo0(i2, function1, imageView));
    }

    public final void w(int i2, long j, long j2) {
        TextView textView = getMBinding().y;
        textView.getClass();
        lb0.b0(textView, i2, j, j2);
    }

    public final void x(boolean z, boolean z2) {
        View viewFindViewById;
        View view = this.t;
        if (!z) {
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (view == null) {
            ViewStub viewStub = (ViewStub) getMBinding().s.a;
            if ((viewStub == null || (viewFindViewById = viewStub.inflate()) == null) && (viewFindViewById = findViewById(R.id.book_cover_selection_overlay)) == null) {
                j2b.h("Book cover selection overlay inflate failed.");
                return;
            }
            view = viewFindViewById;
            this.t = view;
            this.u = view.findViewById(R.id.view_selection_mask);
            this.v = (ImageView) view.findViewById(R.id.iv_selection_state);
        }
        view.setVisibility(0);
        View view2 = this.u;
        if (view2 != null) {
            view2.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView = this.v;
        if (imageView != null) {
            imageView.setImageResource(z2 ? R.drawable.ic_mylist_cover_selected_20 : R.drawable.ic_mylist_cover_unselected_20);
            imageView.setContentDescription(ji1.o(z2 ? R.string.tags_selected_text : R.string.description_unselected));
        }
    }

    public final void y(String str, String str2, float f, boolean z) {
        str.getClass();
        str2.getClass();
        TextView textView = getMBinding().y;
        textView.getClass();
        textView.setVisibility(8);
        TextView textView2 = getMBinding().A;
        textView2.getClass();
        textView2.setVisibility(8);
        TextView textView3 = getMBinding().z;
        textView3.getClass();
        int i2 = 0;
        textView3.setVisibility(0);
        HallWatchHistoryProgress hallWatchHistoryProgress = getMBinding().w;
        hallWatchHistoryProgress.getClass();
        hallWatchHistoryProgress.setVisibility(z ? 0 : 8);
        View view = getMBinding().B;
        view.getClass();
        view.setVisibility(z ? 0 : 8);
        TextView textView4 = getMBinding().z;
        textView4.getClass();
        w34.k(textView4, new xo0(str, str2, i2));
        CharSequence text = getMBinding().z.getText();
        Spannable spannable = text instanceof Spannable ? (Spannable) text : null;
        if (spannable != null) {
            spannable.setSpan(new ap0(z69.a(2.0f)), str.length(), str.length() + 1, 33);
        }
        getMBinding().w.setProgress(f);
    }

    public final void z() {
        int iA = z69.a(1.0f);
        if (this.y == 1 && this.z == R.color.rs_fills_fixed_fill_4 && this.A == R.color.rs_fills_fixed_fill_1 && getMBinding().w.getLayoutParams().height == iA) {
            return;
        }
        this.y = 1;
        this.z = R.color.rs_fills_fixed_fill_4;
        this.A = R.color.rs_fills_fixed_fill_1;
        if (getMBinding().w.getLayoutParams().height != iA) {
            HallWatchHistoryProgress hallWatchHistoryProgress = getMBinding().w;
            ViewGroup.LayoutParams layoutParams = getMBinding().w.getLayoutParams();
            layoutParams.height = iA;
            hallWatchHistoryProgress.setLayoutParams(layoutParams);
        }
        HallWatchHistoryProgress hallWatchHistoryProgress2 = getMBinding().w;
        int iG = ji1.g(R.color.rs_fills_fixed_fill_4);
        int iG2 = ji1.g(R.color.rs_fills_fixed_fill_1);
        if (hallWatchHistoryProgress2.b == iG && hallWatchHistoryProgress2.g == iG2) {
            return;
        }
        hallWatchHistoryProgress2.b = iG;
        hallWatchHistoryProgress2.g = iG2;
        hallWatchHistoryProgress2.invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookCoverView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookCoverView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ BookCoverView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
