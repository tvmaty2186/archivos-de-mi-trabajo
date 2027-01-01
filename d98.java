package defpackage;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d98 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ e98 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d98(e98 e98Var) {
        super(null, 0, R.layout.view_profile_v2_wallet_asset, 1, null);
        this.a = e98Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, f98 f98Var) {
        holder.getClass();
        f98Var.getClass();
        edb edbVar = (edb) holder.getDataBinding();
        LinearLayout linearLayout = edbVar.s;
        AppCompatTextView appCompatTextView = edbVar.t;
        e98 e98Var = this.a;
        linearLayout.setMinimumWidth(e98Var.j);
        LinearLayout linearLayout2 = edbVar.s;
        ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
        layoutParams.width = e98Var.k ? -2 : e98Var.j;
        linearLayout2.setLayoutParams(layoutParams);
        appCompatTextView.getClass();
        boolean z = e98Var.k;
        int dimensionPixelSize = appCompatTextView.getResources().getDimensionPixelSize(R.dimen.rs_caption_regular_text_size);
        int dimensionPixelSize2 = appCompatTextView.getResources().getDimensionPixelSize(R.dimen.rs_headline_semibold_text_size);
        if (z) {
            appCompatTextView.setEllipsize(null);
            r34.I(appCompatTextView, 0);
            appCompatTextView.setTextSize(0, dimensionPixelSize2);
        } else {
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            r34.H(appCompatTextView, dimensionPixelSize, dimensionPixelSize2);
        }
        edbVar.q.setImageResource(f98Var.a);
        appCompatTextView.setText(f98Var.b);
        edbVar.r.setText(f98Var.c);
        linearLayout2.setOnClickListener(new e15(e98Var, 25));
    }
}
