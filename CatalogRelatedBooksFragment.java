package com.newleaf.app.android.victor.player.dialog;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.discover.dialog.BookDetailDialog;
import com.newleaf.app.android.victor.player.bean.BookDetailRelatedBooks;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.player.dialog.CatalogRelatedBooksFragment;
import defpackage.az3;
import defpackage.cd1;
import defpackage.h11;
import defpackage.jc7;
import defpackage.lt8;
import defpackage.qy9;
import defpackage.rl9;
import defpackage.te6;
import defpackage.v10;
import defpackage.x57;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/CatalogRelatedBooksFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Laz3;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CatalogRelatedBooksFragment extends BaseVMFragment<az3, x57> {
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2178i;
    public int j;
    public String k;
    public boolean l;

    public CatalogRelatedBooksFragment() {
        super(true);
        this.g = new ArrayList();
        this.f2177h = "";
        this.f2178i = "";
        this.j = -1;
        this.k = "";
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_catalog_related_books;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        List<BookDetailSeriesItem> list;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("related_books");
            BookDetailRelatedBooks bookDetailRelatedBooks = serializable instanceof BookDetailRelatedBooks ? (BookDetailRelatedBooks) serializable : null;
            ArrayList arrayList = this.g;
            arrayList.clear();
            if (bookDetailRelatedBooks != null && (list = bookDetailRelatedBooks.getList()) != null) {
                arrayList.addAll(list);
            }
            String name = bookDetailRelatedBooks != null ? bookDetailRelatedBooks.getName() : null;
            if (name == null) {
                name = "";
            }
            this.k = name;
            String string = arguments.getString("book_id");
            Lazy lazy = qy9.a;
            if (string == null) {
                string = "";
            }
            this.f2177h = string;
            String string2 = arguments.getString("current_chapter_id");
            this.f2178i = string2 != null ? string2 : "";
            this.j = arguments.getInt("current_chapter_order_id", -1);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        Pair pair = new Pair(Integer.valueOf(z69.a(72.0f)), Integer.valueOf(z69.a(96.0f)));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.g);
        observableListMultiTypeAdapter.register(BookDetailSeriesItem.class, (ItemViewDelegate) new h11(this, pair, getActivity()));
        ((az3) k()).q.setItemAnimator(null);
        ((az3) k()).q.addItemDecoration(new rl9(0, 0, 0, z69.a(16.0f)));
        ((az3) k()).q.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((az3) k()).q.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        try {
            Fragment fragmentD = getChildFragmentManager().D("BookDetailDialog");
            BookDetailDialog bookDetailDialog = fragmentD instanceof BookDetailDialog ? (BookDetailDialog) fragmentD : null;
            if (bookDetailDialog != null) {
                bookDetailDialog.dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: g11
            public final /* synthetic */ CatalogRelatedBooksFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                CatalogRelatedBooksFragment catalogRelatedBooksFragment = this.b;
                String str = (String) obj;
                switch (i3) {
                    case 0:
                        catalogRelatedBooksFragment.w(str, true);
                        break;
                    default:
                        catalogRelatedBooksFragment.w(str, false);
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: g11
            public final /* synthetic */ CatalogRelatedBooksFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                CatalogRelatedBooksFragment catalogRelatedBooksFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        catalogRelatedBooksFragment.w(str, true);
                        break;
                    default:
                        catalogRelatedBooksFragment.w(str, false);
                        break;
                }
            }
        });
    }

    public final void v(String str, String str2) {
        if (this.g.isEmpty()) {
            return;
        }
        if (str.equals("show")) {
            if (this.l) {
                return;
            } else {
                this.l = true;
            }
        }
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
        linkedHashMapN.put("_page_name", "player");
        linkedHashMapN.put("_story_id", this.f2177h);
        linkedHashMapN.put("_chap_id", this.f2178i);
        linkedHashMapN.put("_chap_order_id", Integer.valueOf(this.j));
        linkedHashMapN.put(RequestParameters.POSITION, "player");
        if (str.equals("story_click")) {
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMapN.put("clicked_story_id", str2);
        }
        linkedHashMapN.put("tab_name", this.k);
        lt8.a.I("m_custom_event", "related_story_list_click", linkedHashMapN);
    }

    public final void w(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return;
        }
        int i2 = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            BookDetailSeriesItem bookDetailSeriesItem = (BookDetailSeriesItem) obj;
            List list = listSplit$default;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.b((String) it.next(), te6.B0(bookDetailSeriesItem))) {
                        if (bookDetailSeriesItem.is_collect() == z) {
                            break;
                        }
                        bookDetailSeriesItem.set_collect(z ? 1 : 0);
                        q adapter = ((az3) k()).q.getAdapter();
                        if (adapter == null) {
                            break;
                        }
                        adapter.notifyItemChanged(i2);
                        break;
                    }
                }
            }
            i2 = i4;
        }
    }
}
