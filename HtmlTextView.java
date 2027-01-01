package com.crazymaple.reelshort.novel.htmltext;

import android.content.Context;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ae7;
import defpackage.g91;
import defpackage.gy1;
import defpackage.j03;
import defpackage.sa2;
import java.util.Scanner;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class HtmlTextView extends JellyBeanSpanFixTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SpannableStringBuilder f818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f819i;
    public boolean j;

    public HtmlTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f818h = null;
        this.f819i = 24.0f;
        this.j = true;
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
    }

    public Spannable getSpan() {
        return this.f818h;
    }

    public final void h(String str) {
        setText(sa2.v(str, this.f819i, this.j));
        if (gy1.c == null) {
            gy1.c = new gy1(1);
        }
        setMovementMethod(gy1.c);
    }

    public void setHtml(int i2) {
        Scanner scannerUseDelimiter = new Scanner(getContext().getResources().openRawResource(i2)).useDelimiter("\\A");
        h(scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "");
    }

    public void setListIndentPx(float f) {
        this.f819i = f;
    }

    @Deprecated
    public void setRemoveFromHtmlSpace(boolean z) {
        this.j = z;
    }

    public void setRemoveTrailingWhiteSpace(boolean z) {
        this.j = z;
    }

    public void setSpan(SpannableStringBuilder spannableStringBuilder) {
        this.f818h = spannableStringBuilder;
        invalidate();
    }

    public HtmlTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f818h = null;
        this.f819i = 24.0f;
        this.j = true;
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
    }

    public void setClickableTableSpan(@Nullable g91 g91Var) {
    }

    public void setDrawTableLinkSpan(@Nullable j03 j03Var) {
    }

    public void setOnClickATagListener(@Nullable ae7 ae7Var) {
    }

    public HtmlTextView(Context context) {
        super(context);
        this.f818h = null;
        this.f819i = 24.0f;
        this.j = true;
        if (Build.VERSION.SDK_INT >= 28) {
            setFallbackLineSpacing(false);
        }
    }

    public void setHtml(@NonNull String str) {
        h(str);
    }
}
