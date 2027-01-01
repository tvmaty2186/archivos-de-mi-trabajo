package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.preference.PreferenceTagInfo;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v48 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Function1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v48(ds5 ds5Var, Function1 function1) {
        super(ds5Var, 0, R.layout.item_preference_tag);
        this.a = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, r58 r58Var) {
        holder.getClass();
        r58Var.getClass();
        AppCompatTextView appCompatTextView = ((bd5) holder.getDataBinding()).q;
        PreferenceTagInfo preferenceTagInfo = r58Var.c;
        String name = preferenceTagInfo.getName();
        if (name == null) {
            name = "";
        }
        appCompatTextView.setText(name);
        if (preferenceTagInfo.isSelected()) {
            appCompatTextView.setBackgroundResource(R.drawable.bg_profile_preference_option_selected);
            appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), R.color.texticon_primary));
        } else {
            appCompatTextView.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
            appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), R.color.texticon_tertiary));
        }
        appCompatTextView.setOnClickListener(new p25(this.a, 2, r58Var, appCompatTextView));
    }
}
