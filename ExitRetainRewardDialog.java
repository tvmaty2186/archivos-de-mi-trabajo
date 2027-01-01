package com.newleaf.app.android.victor.player.exitRecommend;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.bean.RetainRewardBean;
import com.newleaf.app.android.victor.player.report.a;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.goa;
import defpackage.gr1;
import defpackage.jx1;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.oh;
import defpackage.pk1;
import defpackage.rv;
import defpackage.sd0;
import defpackage.so5;
import defpackage.w34;
import defpackage.wq8;
import defpackage.x94;
import defpackage.xxa;
import defpackage.z69;
import defpackage.zab;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRetainRewardDialog;", "Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "Lso5;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExitRetainRewardDialog extends ExitRecommendDialog<so5> {
    public boolean k;
    public PlayRetainBean l;
    public BaseEpisodeEntity m;
    public String n = "";
    public final zab o;
    public final sd0 p;

    public ExitRetainRewardDialog() {
        final Function0 function0 = null;
        this.o = new zab(wq8.a(h.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.player.exitRecommend.ExitRetainRewardDialog$special$$inlined$activityViewModels$default$2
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
        this.e = false;
        this.p = new sd0(this, 5);
    }

    public static int A(Integer num) {
        if (num == null || num.intValue() != 2) {
            if (num != null && num.intValue() == 3) {
                return 4;
            }
            if (num != null && num.intValue() == 4) {
                return 5;
            }
        }
        return 3;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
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

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        RetainRewardBean exitRetainReward;
        RecommendBook book;
        String t_book_id;
        String chapter_id;
        String book_id;
        String chapter_id2;
        String book_id2;
        String book_id3;
        b bVar;
        Integer numValueOf = Integer.valueOf(R.drawable.exit_retain_default_icon);
        Bundle arguments = getArguments();
        String book_id4 = null;
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("extra_param_retain_bean");
            this.l = serializable instanceof PlayRetainBean ? (PlayRetainBean) serializable : null;
            Serializable serializable2 = arguments.getSerializable("extra_param_current_entity");
            this.m = serializable2 instanceof BaseEpisodeEntity ? (BaseEpisodeEntity) serializable2 : null;
            this.n = arguments.getString("play_trace_id");
        }
        m(false);
        rv.Y(this, new kp2(this, 20));
        PlayRetainBean playRetainBean = this.l;
        RetainRewardBean exitRetainReward2 = playRetainBean != null ? playRetainBean.getExitRetainReward() : null;
        if (exitRetainReward2 == null) {
            dismissAllowingStateLoss();
            return;
        }
        v(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        pk1 pk1Var = dialog2 instanceof pk1 ? (pk1) dialog2 : null;
        if (pk1Var != null && (bVar = pk1Var.c) != null) {
            ds5 viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            bVar.a(viewLifecycleOwner, this.p);
        }
        so5 so5Var = (so5) this.c;
        if (so5Var != null) {
            ImageView imageView = so5Var.q;
            ImageView imageView2 = so5Var.t;
            AppCompatTextView appCompatTextView = so5Var.y;
            AppCompatTextView appCompatTextView2 = so5Var.x;
            ConstraintLayout constraintLayout = so5Var.u;
            constraintLayout.setBackground(new oh(1));
            appCompatTextView2.getClass();
            w34.J(appCompatTextView2, new String[]{"#FFF0DC", "#F2CA91"}, 0);
            appCompatTextView.getClass();
            w34.J(appCompatTextView, new String[]{"#FFF0DC", "#F2CA91"}, 0);
            PlayRetainBean playRetainBean2 = this.l;
            if (playRetainBean2 != null) {
                appCompatTextView2.setText(exitRetainReward2.getTitle());
                appCompatTextView.setText(exitRetainReward2.getSubtitle());
                so5Var.v.setText(exitRetainReward2.getDescription());
                so5Var.z.setText(exitRetainReward2.getButton_text());
                so5Var.w.setText(exitRetainReward2.getExpires_text());
                if (A(Integer.valueOf(playRetainBean2.getType())) == 4) {
                    ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                    layoutParams.getClass();
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = goa.e(54.0f);
                    constraintLayout.setLayoutParams(marginLayoutParams);
                    ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                    layoutParams2.width = goa.e(90.0f);
                    layoutParams2.height = goa.e(120.0f);
                    imageView2.setLayoutParams(layoutParams2);
                    imageView.setVisibility(0);
                    Set set = x94.a;
                    RecommendBook book2 = exitRetainReward2.getBook();
                    String book_pic = book2 != null ? book2.getBook_pic() : null;
                    imageView2.getClass();
                    x94.g(book_pic, imageView2, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(90.0f)), Integer.valueOf(z69.a(120.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(goa.e(90.0f)), null, null, 6, null), 4056);
                    String button_url = exitRetainReward2.getButton_url();
                    imageView.getClass();
                    x94.g(button_url, imageView, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(48.0f)), Integer.valueOf(z69.a(48.0f))), false, false, false, null, 8152);
                } else {
                    Set set2 = x94.a;
                    String button_url2 = exitRetainReward2.getButton_url();
                    imageView2.getClass();
                    x94.g(button_url2, imageView2, numValueOf, null, null, new Pair(Integer.valueOf(z69.a(144.0f)), Integer.valueOf(z69.a(144.0f))), false, false, false, null, 8152);
                }
            }
            goa.n(new gr1(24, this, exitRetainReward2), so5Var.r);
            goa.n(new jx1(this, 14), so5Var.s);
        }
        RecommendBook book3 = exitRetainReward2.getBook();
        String str = (book3 == null || (book_id3 = book3.getBook_id()) == null) ? "" : book_id3;
        BaseEpisodeEntity baseEpisodeEntity = this.m;
        String str2 = (baseEpisodeEntity == null || (book_id2 = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id2;
        BaseEpisodeEntity baseEpisodeEntity2 = this.m;
        String str3 = (baseEpisodeEntity2 == null || (chapter_id2 = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id2;
        BaseEpisodeEntity baseEpisodeEntity3 = this.m;
        int serial_number = baseEpisodeEntity3 != null ? baseEpisodeEntity3.getSerial_number() : 0;
        PlayRetainBean playRetainBean3 = this.l;
        a.a("show", str, str2, str3, serial_number, A(playRetainBean3 != null ? Integer.valueOf(playRetainBean3.getType()) : null), exitRetainReward2.getReward_num());
        PlayRetainBean playRetainBean4 = this.l;
        if (A(playRetainBean4 != null ? Integer.valueOf(playRetainBean4.getType()) : null) != 5) {
            PlayRetainBean playRetainBean5 = this.l;
            if (playRetainBean5 != null && (exitRetainReward = playRetainBean5.getExitRetainReward()) != null && (book = exitRetainReward.getBook()) != null) {
                book_id4 = book.getBook_id();
            }
            String str4 = book_id4;
            c.W(lt8.a, "chap_play_scene", "player", str4, "", 0, (str4 == null || str4.length() == 0) ? "universal_movie_ticket" : "movie_ticket", exitRetainReward2.getExpires(), exitRetainReward2.getReward_num(), "player_exit_reten_get", "user_reten", null, null, 0, null, 0, 31744);
            return;
        }
        l lVar = xxa.a;
        lVar.x0(exitRetainReward2.getReward_num() + lVar.g());
        c cVar = lt8.a;
        BaseEpisodeEntity baseEpisodeEntity4 = this.m;
        String str5 = (baseEpisodeEntity4 == null || (book_id = baseEpisodeEntity4.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity5 = this.m;
        String str6 = (baseEpisodeEntity5 == null || (chapter_id = baseEpisodeEntity5.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity6 = this.m;
        Integer numValueOf2 = Integer.valueOf(baseEpisodeEntity6 != null ? baseEpisodeEntity6.getSerial_number() : 0);
        Integer numValueOf3 = Integer.valueOf(exitRetainReward2.getReward_num());
        Integer numValueOf4 = Integer.valueOf(lVar.g());
        BaseEpisodeEntity baseEpisodeEntity7 = this.m;
        cVar.O("chap_play_scene", "player", str5, str6, numValueOf2, "vc_02", numValueOf3, numValueOf4, "player_exit_reten_get", (baseEpisodeEntity7 == null || (t_book_id = baseEpisodeEntity7.getT_book_id()) == null) ? "" : t_book_id, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : this.n, (13312 & 4096) != 0 ? "" : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : ((h) this.o.getValue()).x1);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.layout_exit_retain_coupon;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }

    @Override // com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog
    public final void y() {
    }
}
