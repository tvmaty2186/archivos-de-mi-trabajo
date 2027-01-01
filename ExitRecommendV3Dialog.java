package com.newleaf.app.android.victor.player.exitRecommend;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.OnListChangedCallbackImp;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.report.a;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ds5;
import defpackage.ei1;
import defpackage.goa;
import defpackage.hj7;
import defpackage.ji1;
import defpackage.ld2;
import defpackage.lo8;
import defpackage.no8;
import defpackage.pk1;
import defpackage.qr5;
import defpackage.rl9;
import defpackage.ro5;
import defpackage.rv;
import defpackage.sd0;
import defpackage.u44;
import defpackage.wd0;
import defpackage.we3;
import defpackage.wi;
import defpackage.x20;
import defpackage.xe3;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendV3Dialog;", "Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "Lro5;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExitRecommendV3Dialog extends ExitRecommendDialog<ro5> {
    public RecommendData k;
    public BaseEpisodeEntity l;
    public String m;
    public boolean n = true;
    public lo8 o;
    public RecommendBook p;
    public no8 q;
    public int r;
    public boolean s;
    public final sd0 t;

    public ExitRecommendV3Dialog() {
        this.e = false;
        this.t = new sd0(this, 4);
    }

    public static Pair A(RecommendBook recommendBook) {
        String earnRewardText = recommendBook.getEarnRewardText();
        if (earnRewardText == null || earnRewardText.length() == 0) {
            return new Pair("", new String[]{"", "", ""});
        }
        if (!StringsKt.M(recommendBook.getEarnRewardText(), "-F-P", false)) {
            return new Pair("", new String[]{recommendBook.getEarnRewardText(), "", ""});
        }
        int iT = StringsKt.T(recommendBook.getEarnRewardText(), "-F-P", 0, false, 6);
        String strSubstring = recommendBook.getEarnRewardText().substring(0, iT);
        String strSubstring2 = recommendBook.getEarnRewardText().substring(iT + 4);
        String earnRewardHighLight = recommendBook.getEarnRewardHighLight();
        return new Pair(strSubstring, new String[]{strSubstring, earnRewardHighLight != null ? earnRewardHighLight : "", strSubstring2});
    }

    public final void B(String str) {
        RecommendBook recommendBook;
        int i2;
        wi wiVar;
        if (this.s) {
            return;
        }
        this.s = true;
        RecommendBook recommendBook2 = this.p;
        if (recommendBook2 != null) {
            lo8 lo8Var = this.o;
            long j = 0;
            if (lo8Var != null && (wiVar = lo8Var.f) != null) {
                j = wiVar.j;
            }
            recommendBook2.setStartSeekPosition(j);
        }
        lo8 lo8Var2 = this.o;
        if (lo8Var2 != null) {
            lo8Var2.n(str.equals("complete_play"), true);
        }
        lo8 lo8Var3 = this.o;
        if (lo8Var3 != null) {
            wi wiVar2 = lo8Var3.f;
            if (wiVar2 != null) {
                wiVar2.B(lo8Var3.j, false);
            }
            if (wiVar2 != null) {
                wiVar2.c(Controller.UNKNOWN);
            }
            if (wiVar2 != null) {
                wiVar2.q = null;
            }
        }
        dismissAllowingStateLoss();
        RecommendBook recommendBook3 = this.p;
        if (recommendBook3 != null) {
            BaseEpisodeEntity baseEpisodeEntity = this.l;
            if (baseEpisodeEntity != null) {
                String book_id = recommendBook3.getBook_id();
                String book_id2 = baseEpisodeEntity.getBook_id();
                String chapter_id = baseEpisodeEntity.getChapter_id();
                int serial_number = baseEpisodeEntity.getSerial_number();
                no8 no8Var = this.q;
                i2 = 0;
                recommendBook = recommendBook3;
                a.b(str, book_id, book_id2, chapter_id, serial_number, no8Var != null ? no8Var.a(this.r) : 0, recommendBook3.getRecallLevel(), recommendBook3.getRankLevel(), recommendBook3.isManual(), this.m, recommendBook3.getReport(), recommendBook3.getEarnRewardTag(), 8192);
            } else {
                recommendBook = recommendBook3;
                i2 = 0;
            }
            int i3 = str.equals("complete_play") ? 30005 : Sdk.SDKError.Reason.AD_INTERNAL_INTEGRATION_ERROR_VALUE;
            no8 no8Var2 = this.q;
            String strJ = ji1.j(1, i3, (no8Var2 != null ? no8Var2.a(this.r) : i2) + 1);
            u44 u44Var = this.f2207h;
            if (u44Var != null) {
                u44Var.invoke(Integer.valueOf(i3), strJ, recommendBook);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        y();
        super.onDismiss(dialogInterface);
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

    /* JADX WARN: Code duplicated, block: B:72:0x0183  */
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
        ro5 ro5Var;
        String title;
        b bVar;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("extra_param_recommend_bean");
            this.k = serializable instanceof RecommendData ? (RecommendData) serializable : null;
            Serializable serializable2 = arguments.getSerializable("extra_param_current_entity");
            this.l = serializable2 instanceof BaseEpisodeEntity ? (BaseEpisodeEntity) serializable2 : null;
            this.m = arguments.getString("play_trace_id");
        }
        int i2 = 0;
        m(false);
        rv.Y(this, new we3(this, i2));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        pk1 pk1Var = dialog2 instanceof pk1 ? (pk1) dialog2 : null;
        if (pk1Var != null && (bVar = pk1Var.c) != null) {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            bVar.a(viewLifecycleOwner, this.t);
        }
        if (getContext() == null || this.l == null) {
            dismissAllowingStateLoss();
        } else {
            RecommendData recommendData = this.k;
            List<RecommendBook> books = recommendData != null ? recommendData.getBooks() : null;
            if (books == null || books.isEmpty()) {
                dismissAllowingStateLoss();
            } else {
                Context context = getContext();
                if (context != null && (ro5Var = (ro5) this.c) != null) {
                    RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ro5Var.u;
                    RecommendData recommendData2 = this.k;
                    if (recommendData2 != null && (title = recommendData2.getTitle()) != null && title.length() != 0) {
                        AppCompatTextView appCompatTextView = ro5Var.y;
                        RecommendData recommendData3 = this.k;
                        appCompatTextView.setText(recommendData3 != null ? recommendData3.getTitle() : null);
                    }
                    hj7 hj7Var = new hj7();
                    no8 no8Var = new no8(context);
                    int i3 = 1;
                    no8Var.l = new we3(this, i3);
                    this.q = no8Var;
                    PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = new PlayerExitRecommendLayoutManager(context, hj7Var);
                    playerExitRecommendLayoutManager.R(1.0f);
                    playerExitRecommendLayoutManager.S();
                    recyclerViewAtViewPager2.addItemDecoration(new rl9(goa.e(8.0f), 0, goa.e(8.0f), 0));
                    recyclerViewAtViewPager2.setAdapter(this.q);
                    recyclerViewAtViewPager2.setLayoutManager(playerExitRecommendLayoutManager);
                    playerExitRecommendLayoutManager.C = new wd0(this, 6, ro5Var, context);
                    hj7Var.attachToRecyclerView(recyclerViewAtViewPager2);
                    qr5 lifecycle = getViewLifecycleOwner().getLifecycle();
                    Context context2 = getContext();
                    int i4 = 3;
                    if (context2 != null) {
                        lo8 lo8Var = new lo8(context2, recyclerViewAtViewPager2, lifecycle);
                        lo8Var.m = new xe3(this, 2);
                        this.o = lo8Var;
                        x20.I(context2, lifecycle, new xe3(this, i4));
                    }
                    goa.n(new xe3(this, i2), ro5Var.q);
                    goa.n(new xe3(this, i3), ro5Var.r);
                    RecommendData recommendData4 = this.k;
                    if (recommendData4 != null) {
                        playerExitRecommendLayoutManager.D = recommendData4.getBooks().size();
                        no8 no8Var2 = this.q;
                        if (no8Var2 != null) {
                            List<RecommendBook> books2 = recommendData4.getBooks();
                            books2.getClass();
                            ObservableArrayList observableArrayList = no8Var2.k;
                            observableArrayList.setNewData(books2);
                            if (no8Var2.j == null) {
                                no8Var2.j = new OnListChangedCallbackImp(no8Var2);
                            }
                            OnListChangedCallbackImp onListChangedCallbackImp = no8Var2.j;
                            if (onListChangedCallbackImp == null) {
                                Intrinsics.h("mListChangedCallback");
                                throw null;
                            }
                            observableArrayList.addOnListChangedCallback(onListChangedCallbackImp);
                        }
                        if (recommendData4.getBooks().size() >= 3) {
                            recyclerViewAtViewPager2.scrollToPosition(recommendData4.getBooks().size() * 500);
                        }
                    }
                }
            }
        }
        ro5 ro5Var2 = (ro5) this.c;
        if (ro5Var2 != null) {
            ro5Var2.d.post(new ld2(12, ro5Var2, this));
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.layout_exit_recommend_v3;
    }

    @Override // com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog
    public final void y() {
        lo8 lo8Var = this.o;
        if (lo8Var != null) {
            ei1 ei1Var = lo8Var.j;
            lo8Var.n(false, false);
            wi wiVar = lo8Var.f;
            if (wiVar != null) {
                wiVar.B(ei1Var, false);
            }
            if (wiVar != null) {
                wiVar.h();
            }
            lo8Var.f3583i.f();
            ei1Var.a();
        }
        this.o = null;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
