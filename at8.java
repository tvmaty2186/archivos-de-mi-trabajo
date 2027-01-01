package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class at8 extends QuickMultiTypeViewHolder2 {
    public final WeakHashMap a;
    public final /* synthetic */ ReportActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at8(ReportActivity reportActivity) {
        super(reportActivity, 0, R.layout.item_report_other_reason);
        this.b = reportActivity;
        this.a = new WeakHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ot8 ot8Var) {
        holder.getClass();
        ot8Var.getClass();
        ld5 ld5Var = (ld5) holder.getDataBinding();
        AppCompatTextView appCompatTextView = ld5Var.v;
        AppCompatEditText appCompatEditText = ld5Var.r;
        appCompatTextView.setText(ot8Var.b);
        ld5Var.t.setImageResource(ot8Var.c ? R.drawable.ic_report_reason_selected : R.drawable.ic_report_reason_unselected);
        Group group = ld5Var.s;
        group.getClass();
        group.setVisibility(ot8Var.c ? 0 : 8);
        WeakHashMap weakHashMap = this.a;
        TextWatcher textWatcher = (TextWatcher) weakHashMap.remove(appCompatEditText);
        if (textWatcher != null) {
            appCompatEditText.removeTextChangedListener(textWatcher);
        }
        Editable text = appCompatEditText.getText();
        String string = text != null ? text.toString() : null;
        int i2 = ReportActivity.L;
        ReportActivity reportActivity = this.b;
        if (!Intrinsics.b(string, ((fu8) reportActivity.D()).t)) {
            appCompatEditText.setText(((fu8) reportActivity.D()).t);
            Editable text2 = appCompatEditText.getText();
            appCompatEditText.setSelection(text2 != null ? text2.length() : 0);
        }
        AppCompatTextView appCompatTextView2 = ld5Var.u;
        Locale locale = Locale.ENGLISH;
        String string2 = reportActivity.getString(R.string.cur_or_limit);
        string2.getClass();
        appCompatTextView2.setText(String.format(locale, string2, Arrays.copyOf(new Object[]{Integer.valueOf(((fu8) reportActivity.D()).t.length()), 300}, 2)));
        de2 de2Var = new de2(5, reportActivity, ld5Var);
        appCompatEditText.addTextChangedListener(de2Var);
        weakHashMap.put(appCompatEditText, de2Var);
        appCompatEditText.setOnFocusChangeListener(new xs8(reportActivity, 1));
        appCompatEditText.setOnClickListener(new ys8(reportActivity, 1));
        goa.n(new ft6(holder, 16, reportActivity, ot8Var), ld5Var.q);
    }
}
