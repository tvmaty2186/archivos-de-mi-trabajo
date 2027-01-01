package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.novel.htmltext.HtmlTextView;
import com.newleaf.app.android.victor.R;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ga7 extends sa7 {
    public final wb5 c;

    /* JADX WARN: Illegal instructions before constructor call */
    public ga7(wb5 wb5Var) {
        View view = wb5Var.d;
        view.getClass();
        super(view);
        this.c = wb5Var;
    }

    @Override // defpackage.sa7
    public final void a(tf0 tf0Var) {
        if (tf0Var instanceof fa7) {
            getBindingAdapterPosition();
            d((fa7) tf0Var);
        }
    }

    public final void d(fa7 fa7Var) {
        int iC = nba.c();
        boolean z = fa7Var.c;
        wb5 wb5Var = this.c;
        if (z) {
            TextView textView = wb5Var.q;
            TextView textView2 = wb5Var.q;
            textView.setTextSize(2, iC + 4);
            textView2.setVisibility(0);
            textView2.setTypeface(cx8.b(R.font.noto_sans_0, AppConfig.INSTANCE.getApplication()));
            textView2.setTextColor(nba.b());
            textView2.setText(fa7Var.e.getChapter_name());
        } else {
            wb5Var.q.setVisibility(8);
        }
        HtmlTextView htmlTextView = wb5Var.r;
        htmlTextView.setTypeface(cx8.b(R.font.noto_sans_2, AppConfig.INSTANCE.getApplication()));
        htmlTextView.setTextSize(2, iC);
        htmlTextView.setTextColor(nba.b());
        SpannableStringBuilder spannableStringBuilder = fa7Var.d;
        String string = spannableStringBuilder.toString();
        string.getClass();
        if (d.y(string, "\n", false)) {
            CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(1, spannableStringBuilder.length());
            charSequenceSubSequence.getClass();
            fa7Var.d = (SpannableStringBuilder) charSequenceSubSequence;
        }
        htmlTextView.setSpan(fa7Var.d);
        htmlTextView.setText(fa7Var.d);
    }

    @Override // defpackage.sa7
    public final void b() {
    }

    @Override // defpackage.sa7
    public final void c() {
    }
}
