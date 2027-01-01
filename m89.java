package defpackage;

import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class m89 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SearchView b;

    public /* synthetic */ m89(SearchView searchView, int i2) {
        this.a = i2;
        this.b = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        SearchView searchView = this.b;
        switch (i2) {
            case 0:
                int i3 = SearchView.D;
                searchView.k();
                break;
            case 1:
                int i4 = SearchView.D;
                if (!searchView.B.equals(SearchView.TransitionState.HIDDEN) && !searchView.B.equals(SearchView.TransitionState.HIDING)) {
                    searchView.o.k();
                    break;
                }
                break;
            default:
                searchView.j.setText("");
                searchView.i();
                break;
        }
    }
}
