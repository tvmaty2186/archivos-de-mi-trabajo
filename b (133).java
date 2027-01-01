package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import defpackage.a9a;
import defpackage.in7;
import defpackage.naa;
import defpackage.rs5;
import defpackage.to5;
import defpackage.wh0;
import defpackage.zg0;
import defpackage.zv9;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final boolean a;
    public final Layout b;
    public final int c;
    public final int d;
    public final int e;
    public final Lazy f;

    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    public b(CharSequence charSequence, float f, TextPaint textPaint, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, a aVar) {
        int i6;
        Layout layoutA;
        rs5[] rs5VarArr;
        charSequence.getClass();
        textPaint.getClass();
        aVar.getClass();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = naa.a(i3);
        Layout.Alignment alignment = a9a.a;
        boolean z = true;
        Layout.Alignment alignment2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? Layout.Alignment.ALIGN_NORMAL : a9a.b : a9a.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z2 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, wh0.class) < length;
        BoringLayout.Metrics metrics = (BoringLayout.Metrics) aVar.a.getValue();
        double d = f;
        int iCeil = (int) Math.ceil(d);
        if (metrics == null || ((Number) aVar.c.getValue()).floatValue() > f || z2) {
            int length2 = charSequence.length();
            int iCeil2 = (int) Math.ceil(d);
            textDirectionHeuristicA.getClass();
            alignment2.getClass();
            i6 = i4;
            layoutA = in7.g.a(new zv9(charSequence, length2, textPaint, iCeil, textDirectionHeuristicA, alignment2, i6, truncateAt, iCeil2, i5));
        } else {
            alignment2.getClass();
            if (iCeil < 0) {
                zg0.p("Failed requirement.");
                throw null;
            }
            if (iCeil < 0) {
                zg0.p("Failed requirement.");
                throw null;
            }
            layoutA = truncateAt == null ? new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metrics, true) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metrics, true, truncateAt, iCeil);
            i6 = i4;
        }
        this.b = layoutA;
        int iMin = Math.min(layoutA.getLineCount(), i6);
        this.c = iMin;
        if (iMin < i6) {
            z = false;
        } else {
            int i7 = iMin - 1;
            if (layoutA.getEllipsisCount(i7) <= 0 && layoutA.getLineEnd(i7) == charSequence.length()) {
                z = false;
            }
        }
        this.a = z;
        Pair pair = new Pair(0, 0);
        if (d() instanceof Spanned) {
            rs5VarArr = (rs5[]) ((Spanned) d()).getSpans(0, d().length(), rs5.class);
            rs5VarArr.getClass();
            if (rs5VarArr.length == 0) {
                rs5VarArr = new rs5[0];
            }
        } else {
            rs5VarArr = new rs5[0];
        }
        int iMax = 0;
        int iMax2 = 0;
        for (rs5 rs5Var : rs5VarArr) {
            int i8 = rs5Var.f4071h;
            iMax = i8 < 0 ? Math.max(iMax, Math.abs(i8)) : iMax;
            int i9 = rs5Var.f4072i;
            if (i9 < 0) {
                iMax2 = Math.max(iMax, Math.abs(i9));
            }
        }
        Pair pair2 = (iMax == 0 && iMax2 == 0) ? naa.a : new Pair(Integer.valueOf(iMax), Integer.valueOf(iMax2));
        this.d = Math.max(((Number) pair.getFirst()).intValue(), ((Number) pair2.getFirst()).intValue());
        this.e = Math.max(((Number) pair.getSecond()).intValue(), ((Number) pair2.getSecond()).intValue());
        this.f = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<to5>() { // from class: androidx.compose.ui.text.android.TextLayout$layoutHelper$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final to5 invoke() {
                return new to5(this.this$0.b);
            }
        });
    }

    public final float a(int i2) {
        return this.d + this.b.getLineBaseline(i2);
    }

    public final float b(int i2) {
        return this.d + this.b.getLineBottom(i2) + (i2 == this.c + (-1) ? this.e : 0);
    }

    public final float c(int i2) {
        return this.b.getLineTop(i2) + (i2 == 0 ? 0 : this.d);
    }

    public final CharSequence d() {
        CharSequence text = this.b.getText();
        text.getClass();
        return text;
    }
}
