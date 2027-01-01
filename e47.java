package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.view.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e47 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewPlayerPanelView b;

    public /* synthetic */ e47(NewPlayerPanelView newPlayerPanelView, int i2) {
        this.a = i2;
        this.b = newPlayerPanelView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        h hVar;
        k47 k47Var;
        int i2 = this.a;
        NewPlayerPanelView newPlayerPanelView = this.b;
        switch (i2) {
            case 0:
                NewPlayerPanelView.B(newPlayerPanelView);
                return Unit.a;
            case 1:
                return Boolean.valueOf(NewPlayerPanelView.d(newPlayerPanelView));
            case 2:
                int i3 = NewPlayerPanelView.z;
                Context context = newPlayerPanelView.getContext();
                context.getClass();
                return new hc((AppCompatActivity) context);
            case 3:
                return NewPlayerPanelView.e(newPlayerPanelView);
            case 4:
                return NewPlayerPanelView.a(newPlayerPanelView);
            case 5:
                int i4 = NewPlayerPanelView.z;
                if (ji1.t()) {
                    return Unit.a;
                }
                newPlayerPanelView.y();
                newPlayerPanelView.v("ad_unlock_click");
                return Unit.a;
            case 6:
                int i5 = NewPlayerPanelView.z;
                if (ji1.t()) {
                    return Unit.a;
                }
                newPlayerPanelView.y();
                newPlayerPanelView.w("ad_unlock_click", null);
                return Unit.a;
            default:
                xbb xbbVar = newPlayerPanelView.w;
                if (newPlayerPanelView.q() && !newPlayerPanelView.s && (hVar = newPlayerPanelView.a) != null && newPlayerPanelView.getVisibility() == 0 && (k47Var = newPlayerPanelView.t) != null && k47Var.equals(NewPlayerPanelView.m(hVar))) {
                    q adapter = xbbVar.u.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                    if (observableListMultiTypeAdapter != null) {
                        List<Object> items = observableListMultiTypeAdapter.getItems();
                        if (!(items instanceof Collection) || !items.isEmpty()) {
                            Iterator<T> it = items.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof j47) {
                                    newPlayerPanelView.s = true;
                                    observableListMultiTypeAdapter.setItems(newPlayerPanelView.j());
                                    observableListMultiTypeAdapter.notifyDataSetChanged();
                                    xbbVar.u.invalidateItemDecorations();
                                    newPlayerPanelView.w("collapse_switch", null);
                                    newPlayerPanelView.x();
                                    break;
                                }
                            }
                        }
                    }
                }
                return Unit.a;
        }
    }
}
