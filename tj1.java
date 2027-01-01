package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.PlayCompletedFeedBack;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.lt8;
import defpackage.tj1;
import java.util.Arrays;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tj1 extends xe0 {
    public final PlayCompletedFeedBack.CompleteBook l;
    public final Lazy m;
    public final xw5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj1(Context context, PlayCompletedFeedBack.CompleteBook completeBook) {
        super(context);
        context.getClass();
        this.l = completeBook;
        this.m = a.b(new a5(this, 14));
        this.n = new xw5(context);
    }

    @Override // defpackage.qk2
    public final String b() {
        return jl5.h("book_id_", this.l.getBookId());
    }

    @Override // defpackage.td0
    public final void h() {
        Lazy lazy = this.m;
        m(297, 297, ((qj2) lazy.getValue()).t, ((qj2) lazy.getValue()).q);
    }

    @Override // defpackage.xe0, defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.m;
        m(297, 297, ((qj2) lazy.getValue()).t, ((qj2) lazy.getValue()).q);
        qj2 qj2Var = (qj2) lazy.getValue();
        goa.n(new qd0(this, 22), qj2Var.t);
        Set set = x94.a;
        PlayCompletedFeedBack.CompleteBook completeBook = this.l;
        String bookPic = completeBook.getBookPic();
        RoundImageView roundImageView = qj2Var.u;
        roundImageView.getClass();
        x94.m(bookPic, roundImageView, z69.a(6.0f), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, new Pair(Integer.valueOf(z69.a(276.0f)), Integer.valueOf(z69.a(378.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(276.0f)), null, null, 6, null), 7792);
        String bookTitle = completeBook.getBookTitle();
        String string = getContext().getString(R.string.enjoyed_this_episode_show);
        string.getClass();
        final int i2 = 1;
        String str = String.format(string, Arrays.copyOf(new Object[]{bookTitle}, 1));
        final int i3 = 0;
        int iT = StringsKt.T(str, bookTitle, 0, false, 6);
        int length = bookTitle.length() + iT;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        TextView textView = qj2Var.v;
        IntRange intRange = new IntRange(iT, length, 1);
        SpannableString spannableString = new SpannableString(spannableStringBuilder);
        spannableString.setSpan(new StyleSpan(1), iT, intRange.b, 17);
        textView.setText(spannableString);
        CharSequence text = textView.getText();
        if (text != null) {
            text.toString();
        }
        qj2Var.y.getClass();
        goa.n(new Function0(this) { // from class: com.newleaf.app.android.victor.hall.discover.dialog.c
            public final /* synthetic */ tj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                tj1 tj1Var = this.b;
                switch (i4) {
                    case 0:
                        Context context = tj1Var.d;
                        if (context instanceof FragmentActivity) {
                            androidx.lifecycle.b.a((FragmentActivity) context).b(new CompletedPlayFeedbackDialog$feedback$1(tj1Var, false, null));
                        }
                        lt8.a.U("no", tj1Var.l.getBookId());
                        break;
                    default:
                        Context context2 = tj1Var.d;
                        if (context2 instanceof FragmentActivity) {
                            androidx.lifecycle.b.a((FragmentActivity) context2).b(new CompletedPlayFeedbackDialog$feedback$1(tj1Var, true, null));
                        }
                        lt8.a.U("yes", tj1Var.l.getBookId());
                        break;
                }
                return Unit.a;
            }
        }, qj2Var.r);
        goa.n(new Function0(this) { // from class: com.newleaf.app.android.victor.hall.discover.dialog.c
            public final /* synthetic */ tj1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                tj1 tj1Var = this.b;
                switch (i4) {
                    case 0:
                        Context context = tj1Var.d;
                        if (context instanceof FragmentActivity) {
                            androidx.lifecycle.b.a((FragmentActivity) context).b(new CompletedPlayFeedbackDialog$feedback$1(tj1Var, false, null));
                        }
                        lt8.a.U("no", tj1Var.l.getBookId());
                        break;
                    default:
                        Context context2 = tj1Var.d;
                        if (context2 instanceof FragmentActivity) {
                            androidx.lifecycle.b.a((FragmentActivity) context2).b(new CompletedPlayFeedbackDialog$feedback$1(tj1Var, true, null));
                        }
                        lt8.a.U("yes", tj1Var.l.getBookId());
                        break;
                }
                return Unit.a;
            }
        }, qj2Var.s);
    }

    @Override // defpackage.xe0, defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        lt8.a.U("show", this.l.getBookId());
    }
}
