package defpackage;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hua extends QuickMultiTypeViewHolder2 {
    public final hc a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hua(ds5 ds5Var, Function0 function0, Function0 function1, Function0 function2) {
        super(ds5Var, 0, R.layout.item_business_button_layout);
        this.b = function0;
        this.c = function1;
        this.d = function2;
        this.a = new hc(ds5Var);
    }

    public final void a(v65 v65Var, ButtonBean buttonBean) {
        AdvUnlockEntity advUnlockEntity = (AdvUnlockEntity) this.b.invoke();
        if (advUnlockEntity == null) {
            v65Var.v.setText(buttonBean.getSubtitle());
            return;
        }
        AdvUnlockEntity advUnlockEntityCopy$default = AdvUnlockEntity.copy$default(advUnlockEntity, 0, 0, 0, 0, 0L, null, 0, 0, null, buttonBean.getSubtitle(), false, null, null, null, null, null, null, 130559, null);
        AppCompatTextView appCompatTextView = v65Var.v;
        appCompatTextView.getClass();
        this.a.getClass();
        advUnlockEntityCopy$default.getClass();
        String btn_subtitle = advUnlockEntityCopy$default.getBtn_subtitle();
        if (btn_subtitle == null) {
            btn_subtitle = "";
        }
        if (StringsKt.M(btn_subtitle, "-F_P-", false)) {
            btn_subtitle = d.u(btn_subtitle, "-F_P-", String.valueOf(advUnlockEntityCopy$default.getAdv_used_times()), false);
        }
        if (StringsKt.M(btn_subtitle, "-S_P-", false)) {
            btn_subtitle = d.u(btn_subtitle, "-S_P-", String.valueOf(advUnlockEntityCopy$default.getAdv_limit_times()), false);
        }
        appCompatTextView.setText(btn_subtitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ButtonBean buttonBean) {
        int iconRes;
        holder.getClass();
        buttonBean.getClass();
        super.onBindViewHolder(holder, buttonBean);
        v65 v65Var = (v65) holder.getDataBinding();
        ConstraintLayout constraintLayout = v65Var.q;
        TextView textView = v65Var.t;
        View view = v65Var.d;
        View view2 = v65Var.w;
        AppCompatTextView appCompatTextView = v65Var.v;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        layoutParams.height = goa.e(98.0f);
        constraintLayout.setLayoutParams(layoutParams);
        ImageView imageView = v65Var.s;
        imageView.getClass();
        imageView.setVisibility(buttonBean.getHighlight() ? 0 : 8);
        imageView.post(new rz9(imageView, 13));
        view2.setBackground(new kn7());
        view2.setVisibility(buttonBean.getHighlight() ? 0 : 8);
        v65Var.u.setText(buttonBean.getTitle());
        appCompatTextView.getClass();
        w34.m(appCompatTextView);
        appCompatTextView.setTextColor(buttonBean.getHighlight() ? Color.parseColor("#F7D8AC") : pq1.getColor(view.getContext(), R.color.texticon_primary));
        textView.setText(buttonBean.getBtnText());
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        layoutParams2.width = buttonBean.getHighlight() ? goa.e(79.0f) : -2;
        layoutParams2.height = buttonBean.getHighlight() ? goa.e(32.0f) : -2;
        textView.setLayoutParams(layoutParams2);
        if (buttonBean.getHighlight()) {
            textView.setTextAppearance(R.style.footnote_medium);
            textView.setBackgroundResource(R.drawable.bg_paywall_button);
            textView.setTextColor(Color.parseColor("#531F13"));
            textView.setPadding(0, 0, 0, 0);
        } else {
            textView.setTextAppearance(R.style.body_medium);
            textView.setBackground(null);
            textView.setTextColor(pq1.getColor(view.getContext(), R.color.texticon_primary));
            textView.setPadding(0, 0, 0, 0);
        }
        ImageView imageView2 = v65Var.r;
        if (buttonBean.getIconRes() != 0) {
            iconRes = buttonBean.getIconRes();
        } else if (buttonBean.getType() == 1) {
            iconRes = R.drawable.icon_special_gift_ad;
        } else {
            iconRes = xxa.a.n0() ? R.drawable.icon_pocket_bouns_star : R.drawable.icon_pocket_bouns;
        }
        imageView2.setImageResource(iconRes);
        if (buttonBean.getType() == 1) {
            a(v65Var, buttonBean);
            goa.n(this.c, constraintLayout);
            return;
        }
        String subtitle = buttonBean.getSubtitle();
        if (subtitle == null) {
            subtitle = "";
        }
        appCompatTextView.setText(subtitle);
        appCompatTextView.setMaxLines(2);
        goa.n(this.d, constraintLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        ButtonBean buttonBean = (ButtonBean) obj;
        holder.getClass();
        buttonBean.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, buttonBean, list);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b(it.next(), 1) && buttonBean.getType() == 1) {
                a((v65) holder.getDataBinding(), buttonBean);
            }
        }
    }
}
