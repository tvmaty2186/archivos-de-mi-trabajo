package com.crazymaple.reelshort.common.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.b;
import androidx.recyclerview.widget.RecyclerView;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.report.a;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.util.g;
import defpackage.ds5;
import defpackage.g58;
import defpackage.goa;
import defpackage.hj7;
import defpackage.jo8;
import defpackage.ld2;
import defpackage.np0;
import defpackage.pk1;
import defpackage.qo5;
import defpackage.rl9;
import defpackage.rq;
import defpackage.rv;
import defpackage.sd0;
import defpackage.u44;
import defpackage.ue3;
import defpackage.ve3;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/reelshort/common/dialog/ExitRecommendDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lqo5;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExitRecommendDialog extends BaseBottomDialog<qo5> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u44 f810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f811i;
    public RecommendData j;
    public int m;
    public String n;
    public np0 o;
    public jo8 p;
    public RecommendBook q;
    public int r;
    public boolean t;
    public boolean u;
    public boolean v;
    public final sd0 w;
    public String k = "";
    public String l = "";
    public boolean s = true;

    public ExitRecommendDialog() {
        this.e = false;
        this.w = new sd0(this, 3);
    }

    public final void A(String str, RecommendBook recommendBook, int i2) {
        String book_id = recommendBook != null ? recommendBook.getBook_id() : null;
        if (book_id == null) {
            book_id = "";
        }
        a.b(str, book_id, this.k, this.l, this.m, i2, recommendBook != null ? recommendBook.getRecallLevel() : null, recommendBook != null ? recommendBook.getRankLevel() : null, recommendBook != null ? recommendBook.isManual() : null, this.n, recommendBook != null ? recommendBook.getReport() : null, 0, 4096);
    }

    public final void B(ve3 ve3Var) {
        this.f811i = ve3Var;
    }

    public final void C(rq rqVar) {
        this.f810h = rqVar;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.u = bundle != null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (!this.t) {
            g gVar = g.a;
            int iF = g.f();
            Pair pairP = g.p();
            int iIntValue = ((Number) pairP.getFirst()).intValue() == iF ? ((Number) pairP.getSecond()).intValue() + 1 : 1;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.j("novel_exit_recommend_dialog_show_record", iF + SubSlotAdStatusManager.SPLIT_S + iIntValue);
            this.t = true;
        }
        jo8 jo8Var = this.p;
        if (jo8Var != null) {
            jo8Var.c();
        }
        this.p = null;
        this.f811i = null;
        this.f810h = null;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.bottomOnlyInAnim);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e3  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        qo5 qo5Var;
        String title;
        b bVar;
        if (this.u) {
            dismissAllowingStateLoss();
            return;
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("key_recommend_data") : null;
        this.j = serializable instanceof RecommendData ? (RecommendData) serializable : null;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("key_referrer_story_id") : null;
        if (string == null) {
            string = "";
        }
        this.k = string;
        Bundle arguments3 = getArguments();
        String string2 = arguments3 != null ? arguments3.getString("key_referrer_chap_id") : null;
        this.l = string2 != null ? string2 : "";
        Bundle arguments4 = getArguments();
        boolean z = false;
        z = false;
        z = false;
        this.m = arguments4 != null ? arguments4.getInt("key_referrer_chap_order_id") : 0;
        Bundle arguments5 = getArguments();
        this.n = arguments5 != null ? arguments5.getString("key_play_trace_id") : null;
        m(false);
        rv.Y(this, new ue3(this, z ? 1 : 0));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        pk1 pk1Var = dialog2 instanceof pk1 ? (pk1) dialog2 : null;
        if (pk1Var != null && (bVar = pk1Var.c) != null) {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            bVar.a(viewLifecycleOwner, this.w);
        }
        RecommendData recommendData = this.j;
        if (getContext() == null) {
            dismissAllowingStateLoss();
        } else {
            List<RecommendBook> books = recommendData != null ? recommendData.getBooks() : null;
            if (books == null || books.isEmpty()) {
                dismissAllowingStateLoss();
            } else {
                Context context = getContext();
                if (context != null && (qo5Var = (qo5) this.c) != null) {
                    RecyclerView recyclerView = qo5Var.v;
                    if (recommendData != null && (title = recommendData.getTitle()) != null && title.length() > 0) {
                        qo5Var.y.setText(recommendData.getTitle());
                    }
                    hj7 hj7Var = new hj7();
                    np0 np0Var = new np0();
                    np0Var.j = new ue3(this, 1);
                    this.o = np0Var;
                    PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = new PlayerExitRecommendLayoutManager(context, hj7Var);
                    playerExitRecommendLayoutManager.R(0.3f);
                    playerExitRecommendLayoutManager.S();
                    playerExitRecommendLayoutManager.C = new ue3(this, 2);
                    recyclerView.addItemDecoration(new rl9(goa.e(8.0f), 0, goa.e(8.0f), 0));
                    recyclerView.setItemAnimator(null);
                    recyclerView.setAdapter(this.o);
                    recyclerView.setLayoutManager(playerExitRecommendLayoutManager);
                    hj7Var.attachToRecyclerView(recyclerView);
                    goa.n(new ve3(this, 0), qo5Var.q);
                    goa.n(new ve3(this, 1), qo5Var.r);
                    if (recommendData != null) {
                        List<RecommendBook> books2 = recommendData.getBooks();
                        if (books2 != null) {
                            List<RecommendBook> list = books2;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                for (RecommendBook recommendBook : list) {
                                    if (recommendBook != null) {
                                        StartPlay start_play = recommendBook.getStart_play();
                                        String play_info = start_play != null ? start_play.getPlay_info() : null;
                                        if (play_info != null && play_info.length() != 0 && (recommendBook.getBook_type() == 1 || recommendBook.getBook_type() == 2)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        playerExitRecommendLayoutManager.D = recommendData.getBooks().size();
                        np0 np0Var2 = this.o;
                        if (np0Var2 != null) {
                            List<RecommendBook> books3 = recommendData.getBooks();
                            books3.getClass();
                            ObservableArrayList observableArrayList = np0Var2.f3743i;
                            observableArrayList.clear();
                            observableArrayList.addAll(books3);
                            np0Var2.notifyDataSetChanged();
                        }
                        if (recommendData.getBooks().size() >= 3) {
                            recyclerView.scrollToPosition(recommendData.getBooks().size() * 500);
                        }
                        jo8 jo8Var = this.p;
                        if (jo8Var != null) {
                            jo8Var.c();
                        }
                        jo8 jo8Var2 = new jo8(context, recyclerView, getViewLifecycleOwner().getLifecycle(), z);
                        jo8Var2.t = new ve3(this, 2);
                        this.p = jo8Var2;
                    }
                }
            }
        }
        y();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.layout_exit_recommend_book;
    }

    public final void y() {
        try {
            qo5 qo5Var = (qo5) this.c;
            if (qo5Var != null) {
                qo5Var.d.post(new ld2(11, qo5Var, this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void z(String str) {
        RecommendBook recommendBook;
        if (this.v || (recommendBook = this.q) == null) {
            return;
        }
        this.v = true;
        np0 np0Var = this.o;
        int iA = np0Var != null ? np0Var.a(this.r) : 0;
        A(str, recommendBook, iA);
        dismissAllowingStateLoss();
        u44 u44Var = this.f810h;
        if (u44Var != null) {
            u44Var.invoke(recommendBook, Integer.valueOf(iA), str);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
