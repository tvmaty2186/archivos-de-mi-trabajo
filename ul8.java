package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ul8 {
    public final ArrayList a;

    public ul8(Spanned spanned) {
        spanned.getClass();
        ArrayList arrayList = new ArrayList();
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
        clickableSpanArr.getClass();
        if (clickableSpanArr.length > 1) {
            hr hrVar = new hr(spanned, 5);
            if (clickableSpanArr.length > 1) {
                Arrays.sort(clickableSpanArr, hrVar);
            }
        }
        int length = clickableSpanArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            ClickableSpan clickableSpan = clickableSpanArr[i2];
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            if (spanStart != spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= spanned.length() && spanEnd <= spanned.length()) {
                tl8 tl8Var = new tl8();
                tl8Var.a = spanned.subSequence(spanStart, spanEnd).toString();
                tl8Var.b = spanStart;
                tl8Var.c = spanEnd;
                tl8Var.d = i2;
                arrayList.add(tl8Var);
            }
        }
        this.a = arrayList;
    }

    public final tl8 a(int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            tl8 tl8Var = (tl8) obj;
            if (tl8Var.d == i2) {
                return tl8Var;
            }
        }
        return null;
    }
}
