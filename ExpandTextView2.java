package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.newleaf.app.android.victor.R;
import defpackage.ap3;
import defpackage.bh7;
import defpackage.gy1;
import defpackage.ji1;
import defpackage.jx1;
import defpackage.ld2;
import defpackage.lp0;
import defpackage.mg3;
import defpackage.qe8;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u00014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015R\"\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0011R*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R0\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010B\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\r¨\u0006C"}, d2 = {"Lcom/newleaf/app/android/victor/view/ExpandTextView2;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "line", "", "setMaxLimitLines", "(I)V", "", "expend", "setExceedMaxLineCanExpend", "(Z)V", "", "content", "setContentText", "(Ljava/lang/String;)V", "Landroid/text/Spannable;", "(Landroid/text/Spannable;)V", "builder", "setContentTextPost", "h", "Z", "getCollapsed", "()Z", "setCollapsed", "collapsed", "Lkotlin/Function0;", "t", "Lkotlin/jvm/functions/Function0;", "getClickMoreAction", "()Lkotlin/jvm/functions/Function0;", "setClickMoreAction", "(Lkotlin/jvm/functions/Function0;)V", "clickMoreAction", "Lkotlin/Function1;", "u", "Lkotlin/jvm/functions/Function1;", "getClickExpandAction", "()Lkotlin/jvm/functions/Function1;", "setClickExpandAction", "(Lkotlin/jvm/functions/Function1;)V", "clickExpandAction", "v", "getClickExpandMaxLimitLinesAction", "setClickExpandMaxLimitLinesAction", "clickExpandMaxLimitLinesAction", "Lmg3;", "w", "Lmg3;", "getClickableSpan", "()Lmg3;", "setClickableSpan", "(Lmg3;)V", "clickableSpan", "value", "x", "I", "getRealWidth", "()I", "setRealWidth", "realWidth", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandTextView2 extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean collapsed;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2359i;
    public final int j;
    public final int k;
    public int l;
    public SpannableStringBuilder m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public boolean q;
    public final boolean r;
    public final String s;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Function0 clickMoreAction;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Function1 clickExpandAction;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Function1 clickExpandMaxLimitLinesAction;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public mg3 clickableSpan;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int realWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandTextView2(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.n = -16777216;
        this.r = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.a, 0, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.f2359i = z;
            this.collapsed = z;
            this.j = typedArrayObtainStyledAttributes.getInt(4, 3);
            this.k = typedArrayObtainStyledAttributes.getInt(6, 0);
            this.o = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.n = typedArrayObtainStyledAttributes.getColor(7, ji1.g(R.color.color_white));
            this.r = typedArrayObtainStyledAttributes.getBoolean(8, true);
            typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.p = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.s = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
            gy1 gy1Var = gy1.b;
            setMovementMethod(bh7.t());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void h(ExpandTextView2 expandTextView2, Spannable spannable) {
        expandTextView2.setContentTextPost(spannable);
    }

    public static void i(ExpandTextView2 expandTextView2, String str) {
        expandTextView2.setContentTextPost(str);
    }

    public static boolean k(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != 0 && cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && ((cCharAt < ' ' || cCharAt > 55295) && ((cCharAt < 57344 || cCharAt > 65533) && (cCharAt < 0 || cCharAt > 65535)))) {
                return true;
            }
        }
        return false;
    }

    private final void setContentTextPost(Spannable builder) {
        this.collapsed = this.f2359i;
        if (builder != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(builder);
            this.m = spannableStringBuilder;
            if (!this.collapsed) {
                setText(spannableStringBuilder);
                return;
            }
            SpannableStringBuilder spannableStringBuilderM = m(this.j, String.valueOf(spannableStringBuilder), this.r);
            if (spannableStringBuilderM != null) {
                setText(spannableStringBuilderM);
            }
        }
    }

    @Nullable
    public final Function1<Boolean, Unit> getClickExpandAction() {
        return this.clickExpandAction;
    }

    @Nullable
    public final Function1<Integer, Unit> getClickExpandMaxLimitLinesAction() {
        return this.clickExpandMaxLimitLinesAction;
    }

    @Nullable
    public final Function0<Unit> getClickMoreAction() {
        return this.clickMoreAction;
    }

    @Nullable
    public final mg3 getClickableSpan() {
        return this.clickableSpan;
    }

    public final boolean getCollapsed() {
        return this.collapsed;
    }

    public final int getRealWidth() {
        return this.realWidth;
    }

    public final void j(SpannableStringBuilder spannableStringBuilder, String str, SpannableStringBuilder spannableStringBuilder2, int i2) {
        if (this.r) {
            boolean z = this.o;
            int i3 = this.n;
            if (!z) {
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(i3), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
                return;
            }
            spannableStringBuilder.clearSpans();
            mg3 mg3Var = new mg3(getPaint().getColor(), new lp0(this, i2, 1));
            this.clickableSpan = mg3Var;
            spannableStringBuilder.setSpan(mg3Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(i3), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
        }
    }

    public final void l() {
        if (this.collapsed) {
            CharSequence charSequence = this.m;
            if (this.p) {
                SpannableStringBuilder spannableStringBuilderM = m(this.k, String.valueOf(charSequence), false);
                if (spannableStringBuilderM != null) {
                    mg3 mg3Var = new mg3(getPaint().getColor(), new jx1(this, 15));
                    this.clickableSpan = mg3Var;
                    spannableStringBuilderM.setSpan(mg3Var, 0, spannableStringBuilderM.length() - 1, 33);
                }
                setText(spannableStringBuilderM);
            } else {
                setText(charSequence);
            }
            Function0 function0 = this.clickMoreAction;
            if (function0 != null) {
                function0.invoke();
            }
        }
        this.collapsed = !this.collapsed;
    }

    public final SpannableStringBuilder m(int i2, String str, boolean z) {
        String str2;
        String string = this.s;
        if (getMeasuredWidth() == 0 && this.realWidth == 0) {
            return null;
        }
        setRealWidth(getMeasuredWidth() != 0 ? getMeasuredWidth() : this.realWidth);
        try {
            DynamicLayout dynamicLayoutBuild = Build.VERSION.SDK_INT >= 28 ? DynamicLayout.Builder.obtain(str, getPaint(), this.realWidth).build() : new DynamicLayout(str, getPaint(), this.realWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            dynamicLayoutBuild.getClass();
            String string2 = getContext().getString(R.string.ellipsis);
            string2.getClass();
            if (TextUtils.isEmpty(string)) {
                string = getContext().getString(R.string.text_more);
            }
            if (dynamicLayoutBuild.getLineCount() <= i2) {
                return this.m;
            }
            int lineEnd = i2 > 1 ? dynamicLayoutBuild.getLineEnd(i2 - 2) : 0;
            StringBuilder sb = new StringBuilder(str.subSequence(lineEnd, dynamicLayoutBuild.getLineEnd(i2 - 1)));
            if (z && TextUtils.equals(sb, "\n")) {
                float fMeasureText = getPaint().measureText(string2 + string);
                float f = (float) this.realWidth;
                if (fMeasureText > f) {
                    str2 = string2 + string;
                } else {
                    float f2 = f - fMeasureText;
                    float fMeasureText2 = getPaint().measureText(" ");
                    str2 = string2 + d.t(fMeasureText2 > 0.0f ? (int) (f2 / fMeasureText2) : 0, " ") + string;
                }
            } else if (z && StringsKt.P(sb, "\n")) {
                sb.deleteCharAt(sb.length() - 1).getClass();
                String str3 = string2 + string;
                float fMeasureText3 = getPaint().measureText(((Object) sb) + str3, 0, sb.length() + str3.length());
                int i3 = this.realWidth;
                float f3 = (float) i3;
                if (fMeasureText3 > f3) {
                    while (fMeasureText3 > this.realWidth && sb.length() > 0) {
                        sb.delete(sb.length() - 1, sb.length());
                        if (sb.length() > 1) {
                            String strSubstring = sb.substring(sb.length() - 2);
                            strSubstring.getClass();
                            if (!k(strSubstring)) {
                                sb.replace(sb.length() - 1, sb.length(), " ");
                            }
                        }
                        fMeasureText3 = getPaint().measureText(((Object) sb) + str3, 0, sb.length() + str3.length());
                    }
                    str2 = ((Object) sb) + str3;
                } else if (((int) fMeasureText3) == i3) {
                    str2 = ((Object) sb) + str3;
                } else {
                    float f4 = f3 - fMeasureText3;
                    float fMeasureText4 = getPaint().measureText(" ");
                    str2 = ((Object) sb) + string2 + d.t(fMeasureText4 > 0.0f ? (int) (f4 / fMeasureText4) : 0, " ") + string;
                }
            } else {
                if (z) {
                    string2 = string2 + string;
                }
                float fMeasureText5 = getPaint().measureText(((Object) sb) + string2, 0, sb.length() + string2.length());
                while (fMeasureText5 > this.realWidth && sb.length() > 0) {
                    sb.delete(sb.length() - 1, sb.length());
                    if (sb.length() > 1) {
                        String strSubstring2 = sb.substring(sb.length() - 2);
                        strSubstring2.getClass();
                        if (!k(strSubstring2)) {
                            sb.replace(sb.length() - 1, sb.length(), " ");
                        }
                    }
                    fMeasureText5 = getPaint().measureText(((Object) sb) + string2, 0, sb.length() + string2.length());
                }
                str2 = ((Object) sb) + string2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) (((Object) str.subSequence(0, lineEnd)) + str2));
            if (z) {
                string.getClass();
                j(spannableStringBuilder, string, spannableStringBuilder, dynamicLayoutBuild.getLineCount());
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getCurrentTextColor());
            int length = spannableStringBuilder.length();
            string.getClass();
            spannableStringBuilder.setSpan(foregroundColorSpan, 0, length - string.length(), 33);
            return spannableStringBuilder;
        } catch (Exception e) {
            e.printStackTrace();
            rv.B("ExpandTextView2 textChange Exception=" + e);
            FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
            if (firebaseCrashlyticsC == null) {
                return null;
            }
            firebaseCrashlyticsC.recordException(e);
            return null;
        }
    }

    public final void setClickExpandAction(@Nullable Function1<? super Boolean, Unit> function1) {
        this.clickExpandAction = function1;
    }

    public final void setClickExpandMaxLimitLinesAction(@Nullable Function1<? super Integer, Unit> function1) {
        this.clickExpandMaxLimitLinesAction = function1;
    }

    public final void setClickMoreAction(@Nullable Function0<Unit> function0) {
        this.clickMoreAction = function0;
    }

    public final void setClickableSpan(@Nullable mg3 mg3Var) {
        this.clickableSpan = mg3Var;
    }

    public final void setCollapsed(boolean z) {
        this.collapsed = z;
    }

    public final void setContentText(@Nullable String content) {
        if (getMeasuredWidth() > 0 || this.realWidth != 0) {
            setContentTextPost(content);
        } else {
            post(new ld2(17, this, content));
        }
    }

    public final void setExceedMaxLineCanExpend(boolean expend) {
        this.q = expend;
    }

    public final void setMaxLimitLines(int line) {
        this.l = line;
    }

    public final void setRealWidth(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        this.realWidth = i2;
    }

    public final void setContentText(@Nullable Spannable content) {
        if (getMeasuredWidth() <= 0 && this.realWidth == 0) {
            post(new ld2(18, this, content));
        } else {
            setContentTextPost(content);
        }
    }

    private final void setContentTextPost(String content) {
        this.collapsed = this.f2359i;
        if (content != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            this.m = spannableStringBuilder;
            if (this.collapsed) {
                SpannableStringBuilder spannableStringBuilderM = m(this.j, String.valueOf(spannableStringBuilder), this.r);
                if (spannableStringBuilderM != null) {
                    setText(spannableStringBuilderM);
                    return;
                }
                return;
            }
            setText(spannableStringBuilder);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView2(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ExpandTextView2(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
