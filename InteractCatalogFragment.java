package com.newleaf.app.android.victor.interackPlayer.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.player.view.CatalogView;
import defpackage.cd1;
import defpackage.gf8;
import defpackage.i14;
import defpackage.lp0;
import defpackage.oo5;
import defpackage.q05;
import defpackage.t31;
import defpackage.uo4;
import defpackage.x05;
import defpackage.xla;
import defpackage.ya;
import defpackage.z02;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/dialog/InteractCatalogFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InteractCatalogFragment extends Fragment {
    public i14 a;
    public String b = "";
    public String c = "";
    public String d = "";
    public List e = new ArrayList();
    public Function1 f;
    public q05 g;

    public final void h(int i2) {
        Iterator it = this.e.iterator();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                cd1.n();
                throw null;
            }
            if (Intrinsics.b(((InteractCatalogBean) next).getChapter_id(), this.d)) {
                i3 = i4;
                break;
            }
            i4 = i5;
        }
        if (i2 >= i3) {
            LiveEventBus.get("interact_catalogue_select").post(Integer.valueOf(i2));
            q05 q05Var = this.g;
            if (q05Var != null) {
                q05Var.invoke();
                return;
            }
            return;
        }
        lp0 lp0Var = new lp0(this, i2, 2);
        LiveEventBus.get(EventBusConfigKt.EVENT_PLAY_PAUSE, Boolean.TYPE).post(Boolean.FALSE);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        InteractCatalogBean interactCatalogBean = (InteractCatalogBean) gf8.z(i3, this.e);
        t31 t31Var = new t31(contextRequireContext, interactCatalogBean != null ? x05.d(interactCatalogBean, this.c) : null);
        t31Var.k = lp0Var;
        t31Var.l = new uo4(4);
        t31Var.show();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("t_book_id", "");
            string.getClass();
            this.b = string;
            String string2 = arguments.getString("book_id", "");
            string2.getClass();
            this.c = string2;
            arguments.getString("book_name", "").getClass();
            arguments.getString("book_pic", "").getClass();
            arguments.getLong("read_count", 0L);
            String string3 = arguments.getString("chapter_id", "");
            string3.getClass();
            this.d = string3;
            Serializable serializable = arguments.getSerializable("catalogList");
            List arrayList = xla.g(serializable) ? (List) serializable : null;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            this.e = arrayList;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        i14 i14Var = (i14) z02.c(layoutInflater, R.layout.fragment_player_catalog_content, viewGroup, false);
        this.a = i14Var;
        if (i14Var != null) {
            return i14Var.d;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        CatalogView catalogView;
        oo5 oo5Var;
        View view2;
        view.getClass();
        super.onViewCreated(view, bundle);
        i14 i14Var = this.a;
        if (i14Var != null && (oo5Var = i14Var.s) != null && (view2 = oo5Var.d) != null) {
            view2.setVisibility(8);
        }
        i14 i14Var2 = this.a;
        if (i14Var2 == null || (catalogView = i14Var2.r) == null) {
            return;
        }
        CatalogView.f(catalogView, this.d, this.e, new ya(this, 13));
    }
}
