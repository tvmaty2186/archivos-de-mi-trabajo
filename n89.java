package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.adview.b;
import com.applovin.impl.d2;
import com.applovin.impl.f2;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n89 implements View.OnTouchListener {
    public final /* synthetic */ int a;

    public /* synthetic */ n89(int i2) {
        this.a = i2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                int i2 = SearchView.D;
                return true;
            case 1:
                return b.a(view, motionEvent);
            case 2:
                return d2.a(view, motionEvent);
            default:
                return f2.a(view, motionEvent);
        }
    }
}
