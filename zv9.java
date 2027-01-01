package defpackage;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zv9 {
    public final CharSequence a;
    public final int b;
    public final TextPaint c;
    public final int d;
    public final TextDirectionHeuristic e;
    public final Layout.Alignment f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextUtils.TruncateAt f4776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4777i;
    public final int j;

    public zv9(CharSequence charSequence, int i2, TextPaint textPaint, int i3, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, int i6) {
        charSequence.getClass();
        textPaint.getClass();
        this.a = charSequence;
        this.b = i2;
        this.c = textPaint;
        this.d = i3;
        this.e = textDirectionHeuristic;
        this.f = alignment;
        this.g = i4;
        this.f4776h = truncateAt;
        this.f4777i = i5;
        this.j = i6;
        if (i2 < 0) {
            zg0.p("Failed requirement.");
            throw null;
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            zg0.p("Failed requirement.");
            throw null;
        }
        if (i4 < 0) {
            zg0.p("Failed requirement.");
            throw null;
        }
        if (i3 < 0) {
            zg0.p("Failed requirement.");
            throw null;
        }
        if (i5 >= 0) {
            return;
        }
        zg0.p("Failed requirement.");
        throw null;
    }
}
