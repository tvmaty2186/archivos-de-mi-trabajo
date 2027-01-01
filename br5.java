package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class br5 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LibraryFragment b;

    public /* synthetic */ br5(LibraryFragment libraryFragment, int i2) {
        this.a = i2;
        this.b = libraryFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        LoadFailView loadFailViewW;
        Context context;
        Context context2;
        int i2 = this.a;
        int i3 = 4;
        int i4 = 0;
        int i5 = 3;
        LibraryFragment libraryFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                if (!z69.c && ((activity = libraryFragment.getActivity()) == null || !u8b.n(activity))) {
                    i3 = 3;
                }
                libraryFragment.k = i3;
                try {
                    v layoutManager = ((h04) libraryFragment.k()).r.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(libraryFragment.k);
                    }
                    libraryFragment.v();
                    q adapter = ((h04) libraryFragment.k()).r.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    LoadFailView loadFailViewW2 = libraryFragment.w();
                    if (loadFailViewW2 != null) {
                        loadFailViewW2.k();
                    }
                } else if (num != null && num.intValue() == 5) {
                    ((h04) libraryFragment.k()).s.s();
                    if (((b) libraryFragment.l()).f2118h.isEmpty() && (loadFailViewW = libraryFragment.w()) != null) {
                        loadFailViewW.i();
                    }
                } else if (num != null && num.intValue() == 6) {
                    ((h04) libraryFragment.k()).s.r(true);
                } else if (num != null && num.intValue() == 7) {
                    ((h04) libraryFragment.k()).s.r(true);
                    ((h04) libraryFragment.k()).s.A(false);
                } else if (num != null && num.intValue() == 2) {
                    ((h04) libraryFragment.k()).s.s();
                    LoadFailView loadFailViewW3 = libraryFragment.w();
                    if (loadFailViewW3 != null) {
                        loadFailViewW3.f();
                    }
                    if (!((b) libraryFragment.l()).f2118h.isEmpty()) {
                        ((h04) libraryFragment.k()).s.B = true;
                    }
                    if (libraryFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT);
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        ArrayList arrayList = new ArrayList();
                        int size = observableArrayList.size();
                        while (i4 < size) {
                            T t = observableArrayList.get(i4);
                            i4++;
                            if (t instanceof LibraryBookBean) {
                                arrayList.add(t);
                            }
                        }
                        observable.post(Boolean.valueOf(!arrayList.isEmpty()));
                    }
                } else if (num != null && num.intValue() == 4) {
                    ((h04) libraryFragment.k()).s.s();
                    LoadFailView loadFailViewW4 = libraryFragment.w();
                    if (loadFailViewW4 != null) {
                        loadFailViewW4.h();
                    }
                    ((h04) libraryFragment.k()).s.B = false;
                    ((h04) libraryFragment.k()).s.A(false);
                    if (libraryFragment.getLifecycle().b() == Lifecycle$State.RESUMED) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.FALSE);
                    }
                } else if (num != null && num.intValue() == 3) {
                    ((h04) libraryFragment.k()).s.r(true);
                    Intrinsics.b(((b) libraryFragment.l()).g.getValue(), Boolean.TRUE);
                } else {
                    LoadFailView loadFailViewW5 = libraryFragment.w();
                    if (loadFailViewW5 != null) {
                        loadFailViewW5.f();
                    }
                }
                break;
            case 2:
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 1) {
                    if (libraryFragment.getContext() != null && libraryFragment.f2103h == null && (context2 = libraryFragment.getContext()) != null) {
                        libraryFragment.f2103h = new xw5(context2);
                    }
                    xw5 xw5Var = libraryFragment.f2103h;
                    if (xw5Var != null) {
                        xw5Var.show();
                    }
                } else {
                    if (libraryFragment.getContext() != null && libraryFragment.f2103h == null && (context = libraryFragment.getContext()) != null) {
                        libraryFragment.f2103h = new xw5(context);
                    }
                    xw5 xw5Var2 = libraryFragment.f2103h;
                    if (xw5Var2 != null) {
                        xw5Var2.dismiss();
                    }
                }
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                SmartRefreshLayout smartRefreshLayout = ((h04) libraryFragment.k()).s;
                bool.getClass();
                smartRefreshLayout.A(bool.booleanValue());
                break;
            case 4:
                Observable<Object> observable2 = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
                Boolean bool2 = Boolean.FALSE;
                observable2.post(bool2);
                ((b) libraryFragment.l()).f2119i.clear();
                ((b) libraryFragment.l()).g.setValue(bool2);
                ((b) libraryFragment.l()).l(new dr5(libraryFragment, i5));
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ((h04) libraryFragment.k()).s.B = false;
                } else {
                    ((h04) libraryFragment.k()).s.B = true;
                }
                q adapter2 = ((h04) libraryFragment.k()).r.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemRangeChanged(0, ((b) libraryFragment.l()).f2118h.size());
                }
                break;
        }
        return Unit.a;
    }
}
