package com.newleaf.app.android.victor.hall.discover;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.ac4;
import defpackage.asa;
import defpackage.bc4;
import defpackage.bh7;
import defpackage.c9b;
import defpackage.fz1;
import defpackage.gha;
import defpackage.id9;
import defpackage.jd9;
import defpackage.jt5;
import defpackage.kd9;
import defpackage.lu0;
import defpackage.lw3;
import defpackage.m31;
import defpackage.mv8;
import defpackage.nd9;
import defpackage.oz;
import defpackage.px8;
import defpackage.qt4;
import defpackage.r32;
import defpackage.u8b;
import defpackage.wu8;
import defpackage.xr2;
import defpackage.y02;
import defpackage.y09;
import defpackage.z69;
import defpackage.zb4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nR#\u0010\u0011\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/GridSeriesCombineCoverViewV2;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lmv8;", "getAvailableRequestManager", "()Lmv8;", "Lc9b;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Lc9b;", "mBinding", "ac4", "bc4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GridSeriesCombineCoverViewV2 extends FrameLayout {
    public static final LinkedHashMap l = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;
    public List b;
    public final ArrayList c;
    public mv8 d;
    public int e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kd9 f2004i;
    public float j;
    public final lw3 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridSeriesCombineCoverViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new xr2(this, 7));
        this.b = EmptyList.INSTANCE;
        this.c = new ArrayList();
        this.j = 1.0f;
        this.k = new lw3(this, 6);
        id9.a(this, z69.b(12.0f));
        getMBinding().t.setCenterShadowEnabled(false);
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().t;
        int[] iArr = id9.a;
        seriesCombineCoverImageView.setBackground(d(oz.G(iArr), iArr));
        i();
    }

    public static int f(TextPaint textPaint, String str) {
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

    private final mv8 getAvailableRequestManager() {
        Object objH;
        Context context = getContext();
        context.getClass();
        Activity activityD = u8b.d(context);
        if ((activityD != null && activityD.isFinishing()) || (activityD != null && activityD.isDestroyed())) {
            return null;
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(com.bumptech.glide.a.e(this));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (mv8) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c9b getMBinding() {
        return (c9b) this.mBinding.getValue();
    }

    public final kd9 b() {
        return new kd9(id9.c(80.0f, this.j), id9.c(106.667f, this.j), id9.c(96.0f, this.j), id9.c(128.0f, this.j), id9.c(4.0f, this.j));
    }

    public final void c() {
        if (this.f2003h) {
            removeCallbacks(this.k);
            this.f2003h = false;
        }
        this.e++;
        mv8 mv8Var = this.d;
        ArrayList arrayList = this.c;
        if (mv8Var != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mv8Var.l((fz1) obj);
            }
        }
        arrayList.clear();
        this.d = null;
        this.f = false;
        this.g = false;
        getMBinding().t.c();
    }

    public final Drawable d(int i2, int[] iArr) {
        if (r32.z().booleanValue()) {
            return new ColorDrawable(i2);
        }
        int length = id9.a.length;
        int[] iArr2 = new int[length];
        int i3 = 0;
        while (i3 < length) {
            iArr2[i3] = (i3 < 0 || i3 >= iArr.length) ? id9.a[i3] : iArr[i3];
            i3++;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new ColorDrawable(oz.G(iArr2)), new asa(new float[]{0.0f, 0.16578f, 0.49734f}, iArr2)});
        layerDrawable.setLayerInset(0, 0, id9.c(117.0f, this.j), 0, 0);
        return layerDrawable;
    }

    public final void e(List list) {
        kd9 kd9VarB = b();
        c();
        i();
        mv8 availableRequestManager = getAvailableRequestManager();
        if (availableRequestManager == null) {
            return;
        }
        this.f2004i = kd9VarB;
        this.f = true;
        int i2 = this.e + 1;
        this.e = i2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.d = availableRequestManager;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nd9 nd9Var = (nd9) it.next();
            zb4 zb4Var = new zb4(i2, this, linkedHashMap, nd9Var, list, 1);
            this.c.add(zb4Var);
            int i3 = nd9Var.a == 2 ? kd9VarB.c : kd9VarB.a;
            wu8 wu8VarH = availableRequestManager.h();
            List list2 = qt4.a;
            wu8 wu8Var = (wu8) ((wu8) wu8VarH.S(qt4.a(nd9Var.b, new ImageProcessOptions(Integer.valueOf(i3), null, null, 6, null))).t(i3, nd9Var.a == 2 ? kd9VarB.d : kd9VarB.b)).E(new m31(), new y09(kd9VarB.e));
            wu8Var.L(zb4Var, null, wu8Var, lu0.g);
        }
    }

    public final void g() {
        c();
        this.b = EmptyList.INSTANCE;
        getMBinding().s.setText((CharSequence) null);
        getMBinding().r.setText((CharSequence) null);
        k();
        i();
    }

    public final void h(String str, String str2, String str3, String str4, String str5, int[] iArr, int i2) {
        getMBinding().s.setText(str4);
        AppCompatTextView appCompatTextView = getMBinding().r;
        TextPaint paint = getMBinding().r.getPaint();
        paint.getClass();
        appCompatTextView.setText(bh7.V(paint, str5));
        k();
        getMBinding().t.setBackground(d(i2, iArr));
        List listB = id9.b(str, str2, str3);
        if (listB.isEmpty()) {
            this.b = EmptyList.INSTANCE;
            c();
            i();
        } else {
            if (listB.equals(this.b) && ((this.f || this.g) && Intrinsics.b(this.f2004i, b()))) {
                return;
            }
            this.b = listB;
            e(listB);
        }
    }

    public final void i() {
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().t;
        seriesCombineCoverImageView.getClass();
        seriesCombineCoverImageView.setVisibility(0);
        getMBinding().t.c();
    }

    public final void j(int i2) {
        if (i2 <= 0) {
            return;
        }
        this.j = i2 / z69.b(117.0f);
        Drawable background = getMBinding().t.getBackground();
        LayerDrawable layerDrawable = background instanceof LayerDrawable ? (LayerDrawable) background : null;
        if (layerDrawable != null) {
            layerDrawable.setLayerInset(0, 0, i2, 0, 0);
        }
        SeriesCombineCoverImageView seriesCombineCoverImageView = getMBinding().t;
        int iC = id9.c(80.0f, this.j);
        int iC2 = id9.c(106.667f, this.j);
        int iC3 = id9.c(96.0f, this.j);
        int iC4 = id9.c(128.0f, this.j);
        int iC5 = id9.c(5.623f, this.j);
        int iC6 = id9.c(31.373f, this.j);
        int iC7 = id9.c(11.0f, this.j);
        int iC8 = id9.c(26.66f, this.j);
        seriesCombineCoverImageView.e(new jd9(iC, iC2, iC3, iC4, iC5, iC6, iC7, iC8, id9.c(16.0f, this.j), id9.c(4.0f, this.j), 0, 0, iC8, iC8));
        if (this.b.isEmpty()) {
            return;
        }
        if ((!this.f && !this.g) || this.f2003h || Intrinsics.b(this.f2004i, b())) {
            return;
        }
        this.f2003h = true;
        post(this.k);
    }

    public final void k() {
        AppCompatTextView appCompatTextView = getMBinding().s;
        CharSequence text = getMBinding().s.getText();
        text.getClass();
        appCompatTextView.setVisibility(text.length() > 0 ? 0 : 4);
        AppCompatTextView appCompatTextView2 = getMBinding().r;
        CharSequence text2 = getMBinding().r.getText();
        text2.getClass();
        appCompatTextView2.setVisibility(text2.length() > 0 ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b.isEmpty() || this.f || this.g) {
            return;
        }
        e(this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        c();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int iA = z69.a(117.0f);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            int size = View.MeasureSpec.getSize(i2);
            Integer numValueOf = Integer.valueOf(size);
            if (size <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iA = numValueOf.intValue();
            }
        }
        j(iA);
        int iHashCode = getResources().getConfiguration().hashCode();
        int i4 = getResources().getDisplayMetrics().densityDpi;
        int iFloatToRawIntBits = Float.floatToRawIntBits(getMBinding().s.getTextSize());
        int iFloatToRawIntBits2 = Float.floatToRawIntBits(getMBinding().r.getTextSize());
        Typeface typeface = getMBinding().s.getTypeface();
        int iHashCode2 = typeface != null ? typeface.hashCode() : 0;
        Typeface typeface2 = getMBinding().r.getTypeface();
        ac4 ac4Var = new ac4(iHashCode, i4, iFloatToRawIntBits, iFloatToRawIntBits2, iHashCode2, typeface2 != null ? typeface2.hashCode() : 0);
        LinkedHashMap linkedHashMap = l;
        Object bc4Var = linkedHashMap.get(ac4Var);
        if (bc4Var == null) {
            if (linkedHashMap.size() >= 8) {
                linkedHashMap.clear();
            }
            int iA2 = z69.a(32.0f);
            int iCeil = ((int) Math.ceil(TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics()))) * 2;
            TextPaint paint = getMBinding().s.getPaint();
            paint.getClass();
            int iMax = Math.max(iA2, Math.max(iCeil, f(paint, "Ag العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文\nAg العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文")));
            int iA3 = z69.a(14.0f);
            int iCeil2 = (int) Math.ceil(TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()));
            TextPaint paint2 = getMBinding().r.getPaint();
            paint2.getClass();
            bc4Var = new bc4(iMax, Math.max(iA3, Math.max(iCeil2, f(paint2, "Ag العربية Български Čeština Deutsch Español Français हिन्दी Indonesia Italiano 日本語かなカナ 한국어 Polski Português Română Русский ไทย Filipino Türkçe Tiếng Việt 简体中文繁體中文"))));
            linkedHashMap.put(ac4Var, bc4Var);
        }
        bc4 bc4Var2 = (bc4) bc4Var;
        int i5 = bc4Var2.b;
        int i6 = bc4Var2.a;
        getMBinding().s.getLayoutParams().height = i6;
        ViewGroup.LayoutParams layoutParams = getMBinding().r.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = i5;
        int iA4 = z69.a(6.0f);
        marginLayoutParams.topMargin = 0;
        int i7 = i6 + i5 + iA4;
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            i3 = View.MeasureSpec.makeMeasureSpec(View.resolveSize(z69.a(8.0f) + ((iA * 148) / 111) + i7, i3), 1073741824);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        j(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GridSeriesCombineCoverViewV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ GridSeriesCombineCoverViewV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
