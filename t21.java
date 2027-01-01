package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t21 {
    public final ArrayList a;
    public final ArrayList b;
    public final StringBuilder c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4163h;

    public t21(int i2, int i3) {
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
        this.f4163h = i3;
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
                r21 r21Var = (r21) arrayList.get(size);
                int i2 = r21Var.c;
                if (i2 != length) {
                    return;
                }
                r21Var.c = i2 - 1;
            }
        }
    }

    public final ax1 c(int i2) {
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i3 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i3));
            spannableStringBuilder.append('\n');
            i3++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i4 = this.e + this.f;
        int length = (32 - i4) - spannableStringBuilder.length();
        int i5 = i4 - length;
        int i6 = i2;
        if (i6 == Integer.MIN_VALUE) {
            if (this.g != 2 || (Math.abs(i5) >= 3 && length >= 0)) {
                i6 = (this.g != 2 || i5 <= 0) ? 0 : 2;
            } else {
                i6 = 1;
            }
        }
        if (i6 != 1) {
            if (i6 == 2) {
                i4 = 32 - length;
            }
            f = ((i4 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        int i7 = this.d;
        if (i7 > 7) {
            i7 -= 17;
        } else if (this.g == 1) {
            i7 -= this.f4163h - 1;
        }
        return new ax1(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i7, 1, Integer.MIN_VALUE, f, i6, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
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
            r21 r21Var = (r21) arrayList.get(i6);
            boolean z2 = r21Var.b;
            int i8 = r21Var.a;
            if (i8 != 8) {
                boolean z3 = i8 == 7;
                if (i8 != 7) {
                    i5 = v21.B[i8];
                }
                z = z3;
            }
            int i9 = r21Var.c;
            i6++;
            if (i9 != (i6 < arrayList.size() ? ((r21) arrayList.get(i6)).c : length)) {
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
