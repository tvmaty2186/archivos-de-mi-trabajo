package com.newleaf.app.android.victor.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.gf8;
import defpackage.h68;
import defpackage.lg;
import defpackage.qe8;
import defpackage.ux;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\nB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/view/PriceAnimTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ux", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PriceAnimTextView extends AppCompatTextView {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f2378i;
    public String j;
    public String k;
    public ValueAnimator l;
    public boolean m;
    public final DecimalFormat n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceAnimTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f2377h = "";
        this.f2378i = 2000L;
        this.j = "";
        this.k = "";
        this.n = new DecimalFormat("#,###", new DecimalFormatSymbols(Locale.US));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.f3959h);
            try {
                this.f2378i = typedArrayObtainStyledAttributes.getInt(0, 1000);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public static BigDecimal h(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < string.length(); i4++) {
            if (string.charAt(i4) == '.') {
                i3++;
            }
        }
        if (i3 > 1) {
            return null;
        }
        try {
            return new BigDecimal(string);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final void i(String str, boolean z) {
        try {
            this.f2377h = str;
            ValueAnimator valueAnimator = this.l;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (Intrinsics.b(getText().toString(), str)) {
                return;
            }
            if (getText().toString().length() == 0) {
                setText(str);
                return;
            }
            if (!z) {
                setText(str);
                return;
            }
            BigDecimal bigDecimalH = h(getText().toString());
            BigDecimal bigDecimalH2 = h(str);
            if (bigDecimalH != null && bigDecimalH2 != null && bigDecimalH.compareTo(bigDecimalH2) != 0) {
                int length = str.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else if (Character.isDigit(str.charAt(i2))) {
                        break;
                    } else {
                        i2++;
                    }
                }
                int length2 = str.length() - 1;
                if (length2 < 0) {
                    length2 = -1;
                    break;
                }
                while (true) {
                    int i3 = length2 - 1;
                    if (Character.isDigit(str.charAt(length2))) {
                        break;
                    }
                    if (i3 < 0) {
                        length2 = -1;
                        break;
                    }
                    length2 = i3;
                }
                if (i2 == -1 || length2 == -1) {
                    this.j = "";
                    this.k = "";
                } else {
                    this.j = str.substring(0, i2);
                    this.k = str.substring(length2 + 1);
                }
                this.m = StringsKt.M(str, ",", false) || StringsKt.M(getText().toString(), ",", false);
                j(bigDecimalH, bigDecimalH2);
                return;
            }
            setText(str);
        } catch (Exception e) {
            e.printStackTrace();
            setText(str);
        }
    }

    public final void j(BigDecimal bigDecimal, BigDecimal bigDecimal2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ux(4), bigDecimal, bigDecimal2);
        valueAnimatorOfObject.setDuration(this.f2378i);
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfObject.addUpdateListener(new lg(this, 14));
        valueAnimatorOfObject.addListener(new h68(this, 1));
        valueAnimatorOfObject.addListener(new h68(this, 0));
        gf8.f(valueAnimatorOfObject, this, 2);
        this.l = valueAnimatorOfObject;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.l = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceAnimTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceAnimTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PriceAnimTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
