package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v23 {
    public final SpannableStringBuilder a = new SpannableStringBuilder();

    public final void a(String str, Function1 function1) {
        str.getClass();
        u23 u23Var = new u23();
        u23Var.b = -16777216;
        u23Var.f = 1.0f;
        if (function1 != null) {
            function1.invoke(u23Var);
        }
        CharSequence charSequenceV = u23Var.a ? w34.V(str, new IntRange(0, str.length(), 1), u23Var.b) : str;
        if (u23Var.e) {
            IntRange intRange = new IntRange(0, str.length(), 1);
            float f = u23Var.f;
            SpannableString spannableString = new SpannableString(charSequenceV);
            spannableString.setSpan(new RelativeSizeSpan(f), 0, intRange.b, 17);
            charSequenceV = spannableString;
        }
        if (u23Var.c) {
            charSequenceV = w34.U(charSequenceV, new IntRange(0, str.length(), 1), u23Var.b, false, u23Var.d);
        }
        if (u23Var.f4254i) {
            IntRange intRange2 = new IntRange(0, str.length(), 1);
            SpannableString spannableString2 = new SpannableString(charSequenceV);
            spannableString2.setSpan(new StrikethroughSpan(), 0, intRange2.b, 17);
            charSequenceV = spannableString2;
        }
        if (u23Var.g) {
            int i2 = u23Var.f4253h;
            IntRange intRange3 = new IntRange(0, str.length(), 1);
            SpannableString spannableString3 = new SpannableString(charSequenceV);
            spannableString3.setSpan(new StyleSpan(i2), 0, intRange3.b, 17);
            charSequenceV = spannableString3;
        }
        this.a.append(charSequenceV);
    }
}
