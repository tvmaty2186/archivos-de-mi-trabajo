package defpackage;

import android.graphics.Color;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.PreferenceEntryInfo;
import com.newleaf.app.android.victor.profile.preference.a;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.view.TagMarqueeRowsView;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class vt2 extends QuickMultiTypeViewHolder2 {
    public final w a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vt2(ds5 ds5Var, w wVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_preference_card);
        wVar.getClass();
        this.a = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, jg4 jg4Var) {
        holder.getClass();
        jg4Var.getClass();
        int i2 = jg4Var.c;
        HallBookBean hallBookBean = jg4Var.b;
        a.e("entry_show", "discover", Integer.valueOf(i2), null, 8);
        s85 s85Var = (s85) holder.getDataBinding();
        if (s85Var.s.getBackground() == null) {
            s85Var.s.setBackground(new wx1(kotlin.collections.a.b(new ux1(cd1.i(new tx1(Color.parseColor("#CC810000"), 0.0f), new tx1(Color.parseColor("#003E0909"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.e(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_TOP, null, 0.0f, 56));
        }
        AppCompatTextView appCompatTextView = s85Var.r;
        PreferenceEntryInfo userPreference = hallBookBean.getUserPreference();
        String title = userPreference != null ? userPreference.getTitle() : null;
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        TagMarqueeRowsView tagMarqueeRowsView = s85Var.q;
        PreferenceEntryInfo userPreference2 = hallBookBean.getUserPreference();
        List<List<String>> splitGroup = userPreference2 != null ? userPreference2.getSplitGroup() : null;
        if (splitGroup == null) {
            splitGroup = EmptyList.INSTANCE;
        }
        tagMarqueeRowsView.setRows(splitGroup);
        goa.n(new gr1(16, jg4Var, this), s85Var.d);
    }
}
