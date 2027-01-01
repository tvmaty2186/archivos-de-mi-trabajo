package defpackage;

import android.text.SpannableStringBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wf9 {
    public final int a;
    public final int b;
    public final al8 c;

    public wf9(int i2, int i3, al8 al8Var) {
        this.a = i2;
        this.b = i3;
        this.c = al8Var;
    }

    public final void a(SpannableStringBuilder spannableStringBuilder, int i2) {
        if (i2 < 0) {
            j2b.h("Check failed.");
            return;
        }
        int i3 = this.a;
        int i4 = i3 == 0 ? 18 : 34;
        int i5 = 255 - i2;
        if (i5 < 0) {
            xi3.o("SetSpanOperation", "Text tree size exceeded the limit, styling may become unpredictable");
        }
        spannableStringBuilder.setSpan(this.c, i3, this.b, ((Math.max(i5, 0) << 16) & 16711680) | (i4 & (-16711681)));
    }
}
