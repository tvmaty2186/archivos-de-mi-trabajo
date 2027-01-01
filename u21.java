package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u21 {
    public final ArrayList a;
    public final ArrayList b;
    public final StringBuilder c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4252h;

    public u21(int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.c = sb;
        this.g = i2;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.d = 15;
        this.e = 0;
        this.f = 0;
        this.f4252h = i3;
    }

    public final void a(char c) {
        StringBuilder sb = this.c;
        if (sb.length() < 32) {
            sb.append(c);
        }
    }

    public final void b() {
        StringBuilder sb = this.c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                s21 s21Var = (s21) arrayList.get(size);
                int i2 = s21Var.c;
                if (i2 != length) {
                    return;
                }
                s21Var.c = i2 - 1;
            }
        }
    }

    public final bx1 c(int i2) {
        int i3;
        float f;
        int i4 = this.e + this.f;
        int i5 = 32 - i4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i6 >= arrayList.size()) {
                break;
            }
            CharSequence charSequenceSubSequence = (CharSequence) arrayList.get(i6);
            int i7 = iya.a;
            if (charSequenceSubSequence.length() > i5) {
                charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i5);
            }
            spannableStringBuilder.append(charSequenceSubSequence);
            spannableStringBuilder.append('\n');
            i6++;
        }
        SpannableString spannableStringD = d();
        int i8 = iya.a;
        int length = spannableStringD.length();
        SpannableString spannableStringSubSequence = spannableStringD;
        if (length > i5) {
            spannableStringSubSequence = spannableStringD.subSequence(0, i5);
        }
        spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int length2 = i5 - spannableStringBuilder.length();
        int i9 = i4 - length2;
        if (i2 != Integer.MIN_VALUE) {
            i3 = i2;
        } else if (this.g != 2 || (Math.abs(i9) >= 3 && length2 >= 0)) {
            i3 = (this.g != 2 || i9 <= 0) ? 0 : 2;
        } else {
            i3 = 1;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i4 = 32 - length2;
            }
            f = ((i4 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        float f2 = f;
        int i10 = this.d;
        if (i10 > 7) {
            i10 -= 17;
        } else if (this.g == 1) {
            i10 -= this.f4252h - 1;
        }
        return new bx1(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i10, 1, Integer.MIN_VALUE, f2, i3, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
        int length = spannableStringBuilder.length();
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.a;
            if (i6 >= arrayList.size()) {
                break;
            }
            s21 s21Var = (s21) arrayList.get(i6);
            boolean z2 = s21Var.b;
            int i8 = s21Var.a;
            if (i8 != 8) {
                boolean z3 = i8 == 7;
                if (i8 != 7) {
                    i5 = w21.A[i8];
                }
                z = z3;
            }
            int i9 = s21Var.c;
            i6++;
            if (i9 != (i6 < arrayList.size() ? ((s21) arrayList.get(i6)).c : length)) {
                if (i2 != -1 && !z2) {
                    lhc.b(spannableStringBuilder, i2, i9, 33);
                    i2 = -1;
                } else if (i2 == -1 && z2) {
                    i2 = i9;
                }
                if (i3 != -1 && !z) {
                    k5c.o(2, spannableStringBuilder, i3, i9, 33);
                    i3 = -1;
                } else if (i3 == -1 && z) {
                    i3 = i9;
                }
                if (i5 != i4) {
                    if (i4 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, i9, 33);
                    }
                    i4 = i5;
                    i7 = i9;
                }
            }
        }
        if (i2 != -1 && i2 != length) {
            lhc.b(spannableStringBuilder, i2, length, 33);
        }
        if (i3 != -1 && i3 != length) {
            k5c.o(2, spannableStringBuilder, i3, length, 33);
        }
        if (i7 != length && i4 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i4), i7, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
    }
}
