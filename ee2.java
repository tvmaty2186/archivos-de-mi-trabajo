package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ee2 extends QuickMultiTypeViewHolder2 {
    public final WeakHashMap a;
    public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee2(DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2) {
        super(deleteAccountReasonFragmentV2, 0, R.layout.item_delete_account_other_reason_v2);
        this.b = deleteAccountReasonFragmentV2;
        this.a = new WeakHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, xd2 xd2Var) {
        holder.getClass();
        xd2Var.getClass();
        t75 t75Var = (t75) holder.getDataBinding();
        AppCompatTextView appCompatTextView = t75Var.v;
        AppCompatEditText appCompatEditText = t75Var.r;
        appCompatTextView.setText(xd2Var.b);
        t75Var.t.setImageResource(xd2Var.c ? R.drawable.ic_delete_account_reason_selected : R.drawable.ic_delete_account_reason_unselected);
        Group group = t75Var.s;
        group.getClass();
        int i2 = 0;
        group.setVisibility(xd2Var.c ? 0 : 8);
        WeakHashMap weakHashMap = this.a;
        TextWatcher textWatcher = (TextWatcher) weakHashMap.remove(appCompatEditText);
        if (textWatcher != null) {
            appCompatEditText.removeTextChangedListener(textWatcher);
        }
        Editable text = appCompatEditText.getText();
        String string = text != null ? text.toString() : null;
        DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
        if (!Intrinsics.b(string, deleteAccountReasonFragmentV2.w().u)) {
            appCompatEditText.setText(deleteAccountReasonFragmentV2.w().u);
            Editable text2 = appCompatEditText.getText();
            appCompatEditText.setSelection(text2 != null ? text2.length() : 0);
        }
        AppCompatTextView appCompatTextView2 = t75Var.u;
        Locale locale = Locale.ENGLISH;
        String string2 = deleteAccountReasonFragmentV2.getString(R.string.cur_or_limit);
        string2.getClass();
        appCompatTextView2.setText(String.format(locale, string2, Arrays.copyOf(new Object[]{Integer.valueOf(deleteAccountReasonFragmentV2.w().u.length()), 300}, 2)));
        de2 de2Var = new de2(i2, deleteAccountReasonFragmentV2, t75Var);
        appCompatEditText.addTextChangedListener(de2Var);
        weakHashMap.put(appCompatEditText, de2Var);
        appCompatEditText.setOnFocusChangeListener(new jm0(deleteAccountReasonFragmentV2, 3));
        appCompatEditText.setOnClickListener(new kg(deleteAccountReasonFragmentV2, 22));
        goa.n(new ce2(holder, deleteAccountReasonFragmentV2, i2), t75Var.q);
    }
}
