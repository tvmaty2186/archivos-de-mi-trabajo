package defpackage;

import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.search.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a89 implements View.OnLayoutChangeListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SearchActivity d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public a89(TextView textView, Object obj, String str, SearchActivity searchActivity, String str2, int i2, int i3) {
        this.a = textView;
        this.b = obj;
        this.c = str;
        this.d = searchActivity;
        this.e = str2;
        this.f = i2;
        this.g = i3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        SearchActivity.K(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
