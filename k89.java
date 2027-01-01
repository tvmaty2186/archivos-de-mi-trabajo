package defpackage;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k89 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchView b;

    public /* synthetic */ k89(SearchView searchView, int i2) {
        this.a = i2;
        this.b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        otb otbVarH;
        int i2 = this.a;
        SearchView searchView = this.b;
        switch (i2) {
            case 0:
                EditText editText = searchView.j;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.z && (otbVarH = d7b.h(editText)) != null) {
                    otbVarH.a.n0(8);
                } else {
                    ((InputMethodManager) pq1.getSystemService(editText.getContext(), InputMethodManager.class)).showSoftInput(editText, 1);
                }
                break;
            case 1:
                searchView.k();
                break;
            case 2:
                EditText editText2 = searchView.j;
                editText2.clearFocus();
                SearchBar searchBar = searchView.t;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                f94.u(editText2, searchView.z);
                break;
            default:
                searchView.i();
                break;
        }
    }
}
