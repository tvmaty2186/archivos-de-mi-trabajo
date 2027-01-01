package androidx.compose.ui.text.platform;

import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import defpackage.bm;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.hm;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.lub;
import defpackage.po1;
import defpackage.s51;
import defpackage.sg9;
import defpackage.to5;
import defpackage.xaa;
import defpackage.yq7;
import defpackage.z8a;
import defpackage.zg0;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final b a;
    public final int b;
    public final long c;
    public final androidx.compose.ui.text.android.b d;
    public final List e;
    public final Lazy f;

    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    public a(b bVar, int i2, boolean z, long j) {
        sg9[] sg9VarArr;
        List list;
        bp8 bp8Var;
        float fA;
        this.a = bVar;
        this.b = i2;
        this.c = j;
        if (po1.f(j) != 0 || po1.g(j) != 0) {
            zg0.p("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
            throw null;
        }
        if (i2 < 1) {
            zg0.p("maxLines should be greater than 0");
            throw null;
        }
        xaa xaaVar = bVar.a;
        z8a z8aVar = xaaVar.b.a;
        int i3 = (z8aVar == null || z8aVar.a != 1) ? (z8aVar != null && z8aVar.a == 2) ? 4 : (z8aVar != null && z8aVar.a == 3) ? 2 : ((z8aVar != null && z8aVar.a == 5) || z8aVar == null || z8aVar.a != 6) ? 0 : 1 : 3;
        int i4 = (z8aVar != null && z8aVar.a == 4) ? 1 : 0;
        TextUtils.TruncateAt truncateAt = z ? TextUtils.TruncateAt.END : null;
        androidx.compose.ui.text.android.b bVarA = a(i3, i4, truncateAt, i2);
        int i5 = bVarA.c;
        if (z) {
            boolean z2 = bVarA.a;
            Layout layout = bVarA.b;
            if ((z2 ? layout.getLineBottom(i5 - 1) : layout.getHeight()) + bVarA.d + bVarA.e <= po1.d(j) || i2 <= 1) {
                this.d = bVarA;
            } else {
                int iD = po1.d(j);
                for (int i6 = 0; i6 < i5; i6++) {
                    if (bVarA.b(i6) > iD) {
                        i5 = i6;
                        break;
                    }
                }
                if (i5 > 0 && i5 != this.b) {
                    bVarA = a(i3, i4, truncateAt, i5);
                }
                this.d = bVarA;
            }
        } else {
            this.d = bVarA;
        }
        hm hmVar = this.a.d;
        xaaVar.a.a.getClass();
        bxb.b(c(), b());
        hmVar.setShader(null);
        androidx.compose.ui.text.android.b bVar2 = this.d;
        if (bVar2.d() instanceof Spanned) {
            sg9VarArr = (sg9[]) ((Spanned) bVar2.d()).getSpans(0, bVar2.d().length(), sg9.class);
            sg9VarArr.getClass();
            if (sg9VarArr.length == 0) {
                sg9VarArr = new sg9[0];
            }
        } else {
            sg9VarArr = new sg9[0];
        }
        for (sg9 sg9Var : sg9VarArr) {
            bxb.b(c(), b());
            sg9Var.getClass();
        }
        CharSequence charSequence = this.a.e;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, charSequence.length(), yq7.class);
            spans.getClass();
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                yq7 yq7Var = (yq7) obj;
                int spanStart = spanned.getSpanStart(yq7Var);
                int spanEnd = spanned.getSpanEnd(yq7Var);
                int lineForOffset = this.d.b.getLineForOffset(spanStart);
                boolean z3 = this.d.b.getEllipsisCount(lineForOffset) > 0 && spanEnd > this.d.b.getEllipsisStart(lineForOffset);
                Layout layout2 = this.d.b;
                boolean z4 = spanEnd > (layout2.getEllipsisStart(lineForOffset) == 0 ? layout2.getLineEnd(lineForOffset) : layout2.getText().length());
                if (z3 || z4) {
                    bp8Var = null;
                } else {
                    int i7 = bm.$EnumSwitchMapping$0[(this.d.b.isRtlCharAt(spanStart) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr).ordinal()];
                    if (i7 == 1) {
                        fA = ((to5) this.d.f.getValue()).a(spanStart, true);
                    } else {
                        if (i7 != 2) {
                            l2c.g();
                            throw null;
                        }
                        float fA2 = ((to5) this.d.f.getValue()).a(spanStart, true);
                        if (!yq7Var.d) {
                            j2b.h("PlaceholderSpan is not laid out yet.");
                            throw null;
                        }
                        fA = fA2 - yq7Var.b;
                    }
                    if (!yq7Var.d) {
                        j2b.h("PlaceholderSpan is not laid out yet.");
                        throw null;
                    }
                    float f = yq7Var.b + fA;
                    float fA3 = this.d.a(lineForOffset) - yq7Var.b();
                    bp8Var = new bp8(fA, fA3, f, yq7Var.b() + fA3);
                }
                arrayList.add(bp8Var);
            }
            list = arrayList;
        } else {
            list = EmptyList.INSTANCE;
        }
        this.e = list;
        this.f = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<lub>() { // from class: androidx.compose.ui.text.platform.AndroidParagraph$wordBoundary$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final lub invoke() {
                Locale textLocale = this.this$0.a.d.getTextLocale();
                textLocale.getClass();
                CharSequence charSequenceD = this.this$0.d.d();
                charSequenceD.getClass();
                lub lubVar = new lub();
                int length = charSequenceD.length();
                if (charSequenceD.length() < 0) {
                    zg0.p("input start index is outside the CharSequence");
                    return null;
                }
                if (length < 0 || length > charSequenceD.length()) {
                    zg0.p("input end index is outside the CharSequence");
                    return null;
                }
                BreakIterator wordInstance = BreakIterator.getWordInstance(textLocale);
                wordInstance.getClass();
                Math.max(0, -50);
                Math.min(charSequenceD.length(), length + 50);
                wordInstance.setText(new s51(charSequenceD, length));
                return lubVar;
            }
        });
    }

    public final androidx.compose.ui.text.android.b a(int i2, int i3, TextUtils.TruncateAt truncateAt, int i4) {
        b bVar = this.a;
        return new androidx.compose.ui.text.android.b(bVar.e, c(), bVar.d, i2, truncateAt, bVar.f169h, i4, i3, bVar.f);
    }

    public final float b() {
        androidx.compose.ui.text.android.b bVar = this.d;
        boolean z = bVar.a;
        Layout layout = bVar.b;
        return (z ? layout.getLineBottom(bVar.c - 1) : layout.getHeight()) + bVar.d + bVar.e;
    }

    public final float c() {
        return po1.e(this.c);
    }
}
