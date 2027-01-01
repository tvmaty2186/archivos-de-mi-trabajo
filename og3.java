package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.newleaf.app.android.victor.view.ExpandTextView3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class og3 extends ClickableSpan {
    public final hn1 a;
    public final /* synthetic */ ExpandTextView3 b;

    public og3(ExpandTextView3 expandTextView3, hn1 hn1Var) {
        this.b = expandTextView3;
        this.a = hn1Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        view.getClass();
        this.a.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.getClass();
        ExpandTextView3 expandTextView3 = this.b;
        textPaint.setColor(expandTextView3.f2361i);
        textPaint.setUnderlineText(expandTextView3.j);
    }
}
