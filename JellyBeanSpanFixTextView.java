package com.crazymaple.reelshort.novel.htmltext;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.hm9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class JellyBeanSpanFixTextView extends AppCompatTextView {
    public JellyBeanSpanFixTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        hm9 hm9Var;
        boolean z;
        try {
            super.onMeasure(i2, i3);
        } catch (IndexOutOfBoundsException unused) {
            CharSequence text = getText();
            if (!(text instanceof Spanned)) {
                setText(getText().toString());
                super.onMeasure(i2, i3);
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            System.currentTimeMillis();
            Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
            ArrayList arrayList = new ArrayList(spans.length);
            ArrayList arrayList2 = new ArrayList(spans.length);
            int length = spans.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    hm9Var = new hm9(false, (ArrayList) null, (ArrayList) null);
                    break;
                }
                Object obj = spans[i4];
                int spanStart = spannableStringBuilder.getSpanStart(obj);
                int i5 = spanStart - 1;
                if (i5 < 0 || i5 >= spannableStringBuilder.length() || spannableStringBuilder.charAt(i5) != ' ') {
                    spannableStringBuilder.insert(spanStart, (CharSequence) " ");
                    arrayList.add(obj);
                }
                int spanEnd = spannableStringBuilder.getSpanEnd(obj);
                if (spanEnd < 0 || spanEnd >= spannableStringBuilder.length() || spannableStringBuilder.charAt(spanEnd) != ' ') {
                    spannableStringBuilder.insert(spanEnd, (CharSequence) " ");
                    arrayList2.add(obj);
                }
                try {
                    continue;
                    setText(spannableStringBuilder);
                    super.onMeasure(i2, i3);
                    hm9Var = new hm9(true, arrayList, arrayList2);
                    break;
                } catch (IndexOutOfBoundsException unused2) {
                    i4++;
                }
            }
            if (!hm9Var.b) {
                setText(getText().toString());
                super.onMeasure(i2, i3);
                return;
            }
            Iterator it = ((List) hm9Var.d).iterator();
            while (it.hasNext()) {
                int spanEnd2 = spannableStringBuilder.getSpanEnd(it.next());
                spannableStringBuilder.delete(spanEnd2, spanEnd2 + 1);
                try {
                    setText(spannableStringBuilder);
                    super.onMeasure(i2, i3);
                } catch (IndexOutOfBoundsException unused3) {
                    spannableStringBuilder.insert(spanEnd2, (CharSequence) " ");
                }
            }
            Iterator it2 = ((List) hm9Var.c).iterator();
            loop2: while (true) {
                z = true;
                while (it2.hasNext()) {
                    int spanStart2 = spannableStringBuilder.getSpanStart(it2.next());
                    int i6 = spanStart2 - 1;
                    spannableStringBuilder.delete(i6, spanStart2);
                    try {
                        setText(spannableStringBuilder);
                        super.onMeasure(i2, i3);
                        z = false;
                    } catch (IndexOutOfBoundsException unused4) {
                        spannableStringBuilder.insert(i6, (CharSequence) " ");
                    }
                }
                break loop2;
            }
            if (z) {
                setText(spannableStringBuilder);
                super.onMeasure(i2, i3);
            }
        }
    }

    public JellyBeanSpanFixTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
