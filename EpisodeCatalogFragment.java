package com.newleaf.app.android.victor.player.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.player.bean.EarlyAccessDescBean;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ebb;
import defpackage.i14;
import defpackage.jc7;
import defpackage.jr0;
import defpackage.jx1;
import defpackage.lb0;
import defpackage.oo5;
import defpackage.pq1;
import defpackage.w01;
import defpackage.wq8;
import defpackage.xla;
import defpackage.xxa;
import defpackage.ya;
import defpackage.z02;
import defpackage.zab;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/EpisodeCatalogFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EpisodeCatalogFragment extends Fragment {
    public final zab a;
    public i14 b;
    public EarlyAccessDescBean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2181h;
    public Function1 j;
    public w01 k;
    public boolean l;
    public String c = "";
    public String d = "";
    public String e = "";
    public List f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2182i = EmptyList.INSTANCE;

    public EpisodeCatalogFragment() {
        final Function0 function0 = null;
        this.a = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
    }

    public final h h() {
        return (h) this.a.getValue();
    }

    public final void j(String str, boolean z) {
        PlayletEntity playletEntity = h().E;
        String book_id = playletEntity != null ? playletEntity.getBook_id() : null;
        if (book_id == null) {
            book_id = "";
        }
        boolean z2 = false;
        List listSplit$default = str != null ? StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null) : null;
        if (listSplit$default == null) {
            listSplit$default = EmptyList.INSTANCE;
        }
        List list = listSplit$default;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.b((String) it.next(), book_id)) {
                boolean z3 = z && !this.f2181h;
                if (!z && this.f2181h) {
                    z2 = true;
                }
                this.f2181h = z;
                k(z3, z2);
                return;
            }
        }
    }

    public final void k(boolean z, boolean z2) {
        AppCompatTextView appCompatTextView;
        ImageView imageView;
        LinearLayout linearLayout;
        String string = getString(this.f2181h ? R.string.description_un_collect : R.string.description_collect);
        string.getClass();
        i14 i14Var = this.b;
        if (i14Var != null && (linearLayout = i14Var.q) != null) {
            linearLayout.setContentDescription(string);
        }
        i14 i14Var2 = this.b;
        if (i14Var2 != null && (imageView = i14Var2.u) != null) {
            if (this.f2181h) {
                imageView.setContentDescription(string);
                if (z) {
                    lb0.p(imageView);
                } else {
                    imageView.setImageResource(R.drawable.icon_item_video_collect);
                }
            } else {
                imageView.setContentDescription(string);
                if (z2) {
                    lb0.r(imageView);
                } else {
                    imageView.setImageResource(R.drawable.icon_item_video_collect_empty);
                }
            }
        }
        i14 i14Var3 = this.b;
        if (i14Var3 == null || (appCompatTextView = i14Var3.v) == null) {
            return;
        }
        appCompatTextView.setText(this.f2181h ? R.string.catalog_followed : R.string.catalog_add_to_follow);
        appCompatTextView.setTextColor(pq1.getColor(appCompatTextView.getContext(), this.f2181h ? R.color.texticon_tertiary : R.color.texticon_primary));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("t_book_id", "");
            string.getClass();
            this.c = string;
            String string2 = arguments.getString("book_id", "");
            string2.getClass();
            this.d = string2;
            arguments.getString("book_name", "").getClass();
            arguments.getString("book_pic", "").getClass();
            arguments.getLong("read_count", 0L);
            String string3 = arguments.getString("chapter_id", "");
            string3.getClass();
            this.e = string3;
            Serializable serializable = arguments.getSerializable("early_access_description");
            this.g = serializable instanceof EarlyAccessDescBean ? (EarlyAccessDescBean) serializable : null;
            Serializable serializable2 = arguments.getSerializable("catalogList");
            List arrayList = xla.g(serializable2) ? (List) serializable2 : null;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            this.f = arrayList;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        i14 i14Var = (i14) z02.c(layoutInflater, R.layout.fragment_player_catalog_content, viewGroup, false);
        this.b = i14Var;
        if (i14Var != null) {
            return i14Var.d;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.b = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LinearLayout linearLayout;
        ConstraintLayout constraintLayout;
        CatalogView catalogView;
        oo5 oo5Var;
        view.getClass();
        super.onViewCreated(view, bundle);
        i14 i14Var = this.b;
        final int i2 = 0;
        int i3 = 8;
        if (i14Var != null && (oo5Var = i14Var.s) != null) {
            EarlyAccessDescBean earlyAccessDescBean = this.g;
            View view2 = oo5Var.d;
            if (earlyAccessDescBean == null) {
                view2.getClass();
                view2.setVisibility(8);
            } else {
                view2.getClass();
                view2.setVisibility(0);
                TextView textView = oo5Var.r;
                EarlyAccessDescBean earlyAccessDescBean2 = this.g;
                textView.setText(earlyAccessDescBean2 != null ? earlyAccessDescBean2.getTitle() : null);
                TextView textView2 = oo5Var.q;
                EarlyAccessDescBean earlyAccessDescBean3 = this.g;
                textView2.setText(earlyAccessDescBean3 != null ? earlyAccessDescBean3.getContent() : null);
            }
        }
        i14 i14Var2 = this.b;
        if (i14Var2 != null && (catalogView = i14Var2.r) != null) {
            CatalogView.f(catalogView, this.e, this.f, new ya(this, 7));
        }
        PlayletEntity playletEntity = h().E;
        final int i4 = 1;
        this.f2181h = playletEntity != null && playletEntity.is_collect() == 1;
        i14 i14Var3 = this.b;
        if (i14Var3 != null && (constraintLayout = i14Var3.t) != null) {
            if (xxa.a.i0() && ((playletEntity != null && playletEntity.getSerial_status() == 1) || (playletEntity != null && playletEntity.getSerial_status() == 2))) {
                i3 = 0;
            }
            constraintLayout.setVisibility(i3);
        }
        k(false, false);
        i14 i14Var4 = this.b;
        if (i14Var4 != null && (linearLayout = i14Var4.q) != null) {
            jr0.L(new jx1(this, 11), linearLayout);
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: ja3
            public final /* synthetic */ EpisodeCatalogFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i2;
                EpisodeCatalogFragment episodeCatalogFragment = this.b;
                String str = (String) obj;
                switch (i5) {
                    case 0:
                        episodeCatalogFragment.j(str, true);
                        break;
                    default:
                        episodeCatalogFragment.j(str, false);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: ja3
            public final /* synthetic */ EpisodeCatalogFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                EpisodeCatalogFragment episodeCatalogFragment = this.b;
                String str = (String) obj;
                switch (i5) {
                    case 0:
                        episodeCatalogFragment.j(str, true);
                        break;
                    default:
                        episodeCatalogFragment.j(str, false);
                        break;
                }
            }
        });
    }
}
