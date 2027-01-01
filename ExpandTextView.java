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
import defpackage.kg3;
import defpackage.ld2;
import defpackage.lg3;
import defpackage.qe8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eR\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00102\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/newleaf/app/android/victor/view/ExpandTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "content", "", "setContentText", "(Ljava/lang/String;)V", "Landroid/text/Spannable;", "(Landroid/text/Spannable;)V", "builder", "setContentTextPost", "", "h", "Z", "getCollapsed", "()Z", "setCollapsed", "(Z)V", "collapsed", "Lkotlin/Function0;", "r", "Lkotlin/jvm/functions/Function0;", "getClickMoreAction", "()Lkotlin/jvm/functions/Function0;", "setClickMoreAction", "(Lkotlin/jvm/functions/Function0;)V", "clickMoreAction", "Lkotlin/Function1;", "s", "Lkotlin/jvm/functions/Function1;", "getClickExpandAction", "()Lkotlin/jvm/functions/Function1;", "setClickExpandAction", "(Lkotlin/jvm/functions/Function1;)V", "clickExpandAction", "value", "t", "I", "getRealWidth", "()I", "setRealWidth", "(I)V", "realWidth", "Llg3;", "u", "Llg3;", "getClickableSpan", "()Llg3;", "setClickableSpan", "(Llg3;)V", "clickableSpan", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExpandTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean collapsed;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2357i;
    public final int j;
    public final int k;
    public SpannableStringBuilder l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public boolean p;
    public final String q;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Function0 clickMoreAction;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Function1 clickExpandAction;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int realWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public lg3 clickableSpan;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.m = -16777216;
        this.p = true;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, qe8.a, 0, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
            this.f2357i = z;
            this.collapsed = z;
            this.j = typedArrayObtainStyledAttributes.getInt(4, 3);
            this.k = typedArrayObtainStyledAttributes.getInt(6, 0);
            this.n = typedArrayObtainStyledAttributes.getBoolean(2, false);
            this.m = typedArrayObtainStyledAttributes.getColor(7, ji1.g(R.color.color_white));
            this.p = typedArrayObtainStyledAttributes.getBoolean(8, true);
            typedArrayObtainStyledAttributes.getBoolean(5, false);
            this.o = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.q = typedArrayObtainStyledAttributes.getString(0);
            typedArrayObtainStyledAttributes.recycle();
            gy1 gy1Var = gy1.b;
            setMovementMethod(bh7.t());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void h(ExpandTextView expandTextView, String str) {
        expandTextView.setContentTextPost(str);
    }

    public static void i(ExpandTextView expandTextView, Spannable spannable) {
        expandTextView.setContentTextPost(spannable);
    }

    private final void setContentTextPost(Spannable builder) {
        this.collapsed = this.f2357i;
        if (builder != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(builder);
            this.l = spannableStringBuilder;
            if (!this.collapsed) {
                setText(spannableStringBuilder);
                return;
            }
            SpannableStringBuilder spannableStringBuilderK = k(this.j, String.valueOf(spannableStringBuilder), this.p);
            if (spannableStringBuilderK != null) {
                setText(spannableStringBuilderK);
            }
        }
    }

    @Nullable
    public final Function1<Boolean, Unit> getClickExpandAction() {
        return this.clickExpandAction;
    }

    @Nullable
    public final Function0<Unit> getClickMoreAction() {
        return this.clickMoreAction;
    }

    @Nullable
    public final lg3 getClickableSpan() {
        return this.clickableSpan;
    }

    public final boolean getCollapsed() {
        return this.collapsed;
    }

    public final int getRealWidth() {
        return this.realWidth;
    }

    public final void j(SpannableStringBuilder spannableStringBuilder, String str, SpannableStringBuilder spannableStringBuilder2) {
        if (this.p) {
            boolean z = this.n;
            int i2 = this.m;
            if (!z) {
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(i2), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
                return;
            }
            spannableStringBuilder.clearSpans();
            lg3 lg3Var = new lg3(getPaint().getColor(), new kg3(this, 0), false);
            this.clickableSpan = lg3Var;
            spannableStringBuilder.setSpan(lg3Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(i2), spannableStringBuilder.length() - str.length(), spannableStringBuilder.length(), 33);
        }
    }

    public final SpannableStringBuilder k(int i2, String str, boolean z) {
        DynamicLayout dynamicLayout;
        String str2;
        String string = this.q;
        if (getMeasuredWidth() == 0 && this.realWidth == 0) {
            return null;
        }
        setRealWidth(getMeasuredWidth() != 0 ? getMeasuredWidth() : this.realWidth);
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                dynamicLayout = DynamicLayout.Builder.obtain(str, getPaint(), this.realWidth).build();
                str2 = str;
            } else {
                str2 = str;
                dynamicLayout = new DynamicLayout(str2, getPaint(), this.realWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            dynamicLayout.getClass();
            String string2 = getContext().getString(R.string.ellipsis);
            string2.getClass();
            if (TextUtils.isEmpty(string)) {
                string = getContext().getString(R.string.text_more);
            }
            if (dynamicLayout.getLineCount() <= i2) {
                return this.l;
            }
            if (z) {
                string2 = string2 + string;
            }
            int lineEnd = i2 > 1 ? dynamicLayout.getLineEnd(i2 - 2) : 0;
            StringBuilder sb = new StringBuilder(str2.subSequence(lineEnd, dynamicLayout.getLineEnd(i2 - 1)));
            float fMeasureText = getPaint().measureText(((Object) sb) + string2, 0, sb.length() + string2.length());
            while (fMeasureText > this.realWidth && sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
                if (sb.length() > 1) {
                    String strSubstring = sb.substring(sb.length() - 2);
                    strSubstring.getClass();
                    int length = strSubstring.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            char cCharAt = strSubstring.charAt(i3);
                            if (cCharAt != 0 && cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && ((cCharAt < ' ' || cCharAt > 55295) && ((cCharAt < 57344 || cCharAt > 65533) && (cCharAt < 0 || cCharAt > 65535)))) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            sb.replace(sb.length() - 1, sb.length(), " ");
                            break;
                        }
                    }
                }
                fMeasureText = getPaint().measureText(((Object) sb) + string2, 0, sb.length() + string2.length());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) (((Object) str2.subSequence(0, lineEnd)) + ((Object) sb) + string2));
            if (z) {
                string.getClass();
                j(spannableStringBuilder, string, spannableStringBuilder);
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getCurrentTextColor());
            int length2 = spannableStringBuilder.length();
            string.getClass();
            spannableStringBuilder.setSpan(foregroundColorSpan, 0, length2 - string.length(), 33);
            return spannableStringBuilder;
        } catch (Exception e) {
            e.printStackTrace();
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

    public final void setClickMoreAction(@Nullable Function0<Unit> function0) {
        this.clickMoreAction = function0;
    }

    public final void setClickableSpan(@Nullable lg3 lg3Var) {
        this.clickableSpan = lg3Var;
    }

    public final void setCollapsed(boolean z) {
        this.collapsed = z;
    }

    public final void setContentText(@Nullable String content) {
        if (getMeasuredWidth() > 0 || this.realWidth != 0) {
            setContentTextPost(content);
        } else {
            post(new ld2(15, this, content));
        }
    }

    public final void setRealWidth(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        this.realWidth = i2;
    }

    public final void setContentText(@Nullable Spannable content) {
        if (getMeasuredWidth() <= 0 && this.realWidth == 0) {
            post(new ld2(16, this, content));
        } else {
            setContentTextPost(content);
        }
    }

    private final void setContentTextPost(String content) {
        this.collapsed = this.f2357i;
        if (content != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            this.l = spannableStringBuilder;
            if (this.collapsed) {
                SpannableStringBuilder spannableStringBuilderK = k(this.j, String.valueOf(spannableStringBuilder), this.p);
                if (spannableStringBuilderK != null) {
                    setText(spannableStringBuilderK);
                    return;
                }
                return;
            }
            setText(spannableStringBuilder);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ExpandTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
