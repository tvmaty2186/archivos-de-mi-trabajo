package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.appcompat.widget.SearchView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qu implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        Object item;
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                su suVar = (su) obj;
                AppCompatSpinner appCompatSpinner = suVar.G;
                appCompatSpinner.setSelection(i2);
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i2, suVar.D.getItemId(i2));
                }
                suVar.dismiss();
                break;
            case 1:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) obj;
                ListPopupWindow listPopupWindow = materialAutoCompleteTextView.e;
                if (i2 < 0) {
                    item = !listPopupWindow.z.isShowing() ? null : listPopupWindow.c.getSelectedItem();
                } else {
                    item = materialAutoCompleteTextView.getAdapter().getItem(i2);
                }
                MaterialAutoCompleteTextView.a(materialAutoCompleteTextView, item);
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i2 < 0) {
                        view = !listPopupWindow.z.isShowing() ? null : listPopupWindow.c.getSelectedView();
                        i2 = !listPopupWindow.z.isShowing() ? -1 : listPopupWindow.c.getSelectedItemPosition();
                        j = !listPopupWindow.z.isShowing() ? Long.MIN_VALUE : listPopupWindow.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(listPopupWindow.c, view, i2, j);
                }
                listPopupWindow.dismiss();
                break;
            default:
                ((SearchView) obj).n(i2);
                break;
        }
    }
}
