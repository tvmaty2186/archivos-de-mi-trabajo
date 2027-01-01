package com.newleaf.app.android.victor.player.exitRecommend;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayRetainBean;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.b72;
import defpackage.be;
import defpackage.ds5;
import defpackage.ei1;
import defpackage.goa;
import defpackage.jr0;
import defpackage.kp2;
import defpackage.ld2;
import defpackage.n09;
import defpackage.nt2;
import defpackage.pk1;
import defpackage.po5;
import defpackage.qr5;
import defpackage.rv;
import defpackage.sd0;
import defpackage.te3;
import defpackage.u8b;
import defpackage.wi;
import defpackage.x20;
import defpackage.x94;
import defpackage.z69;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/player/exitRecommend/ExitPlayRetainDialog;", "Lcom/newleaf/app/android/victor/player/exitRecommend/ExitRecommendDialog;", "Lpo5;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExitPlayRetainDialog extends ExitRecommendDialog<po5> {
    public final Lazy k = a.b(new te3(this, 0));
    public final Lazy l = a.b(new nt2(17));
    public RecommendBook m;
    public boolean n;
    public PlayRetainBean o;
    public BaseEpisodeEntity p;
    public final sd0 q;

    public ExitPlayRetainDialog() {
        this.e = false;
        this.q = new sd0(this, 2);
    }

    public final void A() {
        try {
            po5 po5Var = (po5) this.c;
            if (po5Var != null) {
                po5Var.d.post(new ld2(10, po5Var, this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final wi B() {
        return (wi) this.k.getValue();
    }

    public final void C(String str) {
        BaseEpisodeEntity baseEpisodeEntity;
        if (this.n) {
            return;
        }
        this.n = true;
        wi wiVarB = B();
        if (wiVarB != null) {
            wiVarB.z();
        }
        dismissAllowingStateLoss();
        if (this.m != null) {
            if (str.equals("watch_click") && (baseEpisodeEntity = this.p) != null) {
                com.newleaf.app.android.victor.player.report.a.a(str, "", baseEpisodeEntity.getBook_id(), baseEpisodeEntity.getChapter_id(), baseEpisodeEntity.getSerial_number(), 2, 0);
            }
            Function1 function1 = this.f2208i;
            if (function1 != null) {
                function1.invoke(2);
            }
        }
    }

    public final void D() {
        FrameLayout frameLayout;
        RoundImageView roundImageView;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout2;
        ViewGroup.LayoutParams layoutParams2;
        FragmentActivity activity;
        try {
            int iE = goa.e(247.0f);
            int iE2 = goa.e(330.0f);
            if (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) {
                iE = goa.e(300.0f);
                iE2 = (int) (((double) iE) * 1.33d);
            }
            po5 po5Var = (po5) this.c;
            if (po5Var != null && (frameLayout2 = po5Var.v) != null && (layoutParams2 = frameLayout2.getLayoutParams()) != null) {
                layoutParams2.width = iE;
                layoutParams2.height = iE2;
            }
            po5 po5Var2 = (po5) this.c;
            if (po5Var2 != null && (roundImageView = po5Var2.s) != null && (layoutParams = roundImageView.getLayoutParams()) != null) {
                layoutParams.width = iE;
                layoutParams.height = iE2;
            }
            po5 po5Var3 = (po5) this.c;
            if (po5Var3 == null || (frameLayout = po5Var3.v) == null) {
                return;
            }
            frameLayout.requestLayout();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        y();
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        wi wiVarB = B();
        if (wiVarB != null) {
            wiVarB.o();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        wi wiVarB = B();
        if (wiVarB != null) {
            wiVarB.s();
        }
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

    /* JADX WARN: Code duplicated, block: B:123:0x0237  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r8v0 */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String chapter_id;
        String book_id;
        FrameLayout frameLayout;
        int i2;
        ExpandableFlowLayout expandableFlowLayout;
        ExpandableFlowLayout expandableFlowLayout2;
        FragmentActivity activity;
        String title;
        List<RecommendBook> books;
        b bVar;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("extra_param_retain_bean");
            this.o = serializable instanceof PlayRetainBean ? (PlayRetainBean) serializable : null;
            Serializable serializable2 = arguments.getSerializable("extra_param_current_entity");
            this.p = serializable2 instanceof BaseEpisodeEntity ? (BaseEpisodeEntity) serializable2 : null;
            arguments.getString("play_trace_id");
        }
        rv.Y(this, new kp2(this, 19));
        boolean z = false;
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
            bVar.a(viewLifecycleOwner, this.q);
        }
        if (getContext() == null || this.p == null) {
            dismissAllowingStateLoss();
            z = false;
        } else {
            PlayRetainBean playRetainBean = this.o;
            List<RecommendBook> books2 = playRetainBean != null ? playRetainBean.getBooks() : null;
            if (books2 == null || books2.isEmpty()) {
                dismissAllowingStateLoss();
            } else {
                PlayRetainBean playRetainBean2 = this.o;
                this.m = (playRetainBean2 == null || (books = playRetainBean2.getBooks()) == null) ? null : (RecommendBook) CollectionsKt.R(0, books);
                Context context = getContext();
                if (context != null) {
                    po5 po5Var = (po5) this.c;
                    if (po5Var != null) {
                        RoundImageView roundImageView = po5Var.s;
                        FrameLayout frameLayout2 = po5Var.v;
                        PlayRetainBean playRetainBean3 = this.o;
                        if (playRetainBean3 != null && (title = playRetainBean3.getTitle()) != null && title.length() != 0) {
                            AppCompatTextView appCompatTextView = po5Var.x;
                            PlayRetainBean playRetainBean4 = this.o;
                            appCompatTextView.setText(playRetainBean4 != null ? playRetainBean4.getTitle() : null);
                        }
                        wi wiVarB = B();
                        if (wiVarB != null) {
                            wiVarB.q = new b72(10, this, po5Var);
                        }
                        wi wiVarB2 = B();
                        TextureView textureViewM = wiVarB2 != null ? wiVarB2.m() : null;
                        if (textureViewM != null) {
                            textureViewM.setOutlineProvider(new n09(z69.a(8.0f)));
                        }
                        if (textureViewM != null) {
                            textureViewM.setClipToOutline(true);
                        }
                        int iE = goa.e(247.0f);
                        int iE2 = goa.e(330.0f);
                        if (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) {
                            iE = goa.e(300.0f);
                            iE2 = (int) (((double) iE) * 1.33d);
                        }
                        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                        layoutParams.width = iE;
                        layoutParams.height = iE2;
                        ViewGroup.LayoutParams layoutParams2 = roundImageView.getLayoutParams();
                        layoutParams2.width = iE;
                        layoutParams2.height = iE2;
                        frameLayout2.addView(textureViewM, 0, new FrameLayout.LayoutParams(-1, -1));
                        wi wiVarB3 = B();
                        if (wiVarB3 != null) {
                            wiVarB3.e(-1, "exit_play_retain");
                        }
                        wi wiVarB4 = B();
                        if (wiVarB4 != null) {
                            wiVarB4.g((ei1) this.l.getValue());
                        }
                        RecommendBook recommendBook = this.m;
                        if (recommendBook != null) {
                            if (recommendBook.getScreen_mode() == 1) {
                                wi wiVarB5 = B();
                                if (wiVarB5 != null) {
                                    wiVarB5.v(ReelScaleMode.SCALE_ASPECT_FILL);
                                }
                            } else {
                                wi wiVarB6 = B();
                                if (wiVarB6 != null) {
                                    wiVarB6.v(ReelScaleMode.SCALE_ASPECT_FIT);
                                }
                            }
                            Set set = x94.a;
                            frameLayout = frameLayout2;
                            x94.g(recommendBook.getBook_pic(), roundImageView, Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(iE)), Integer.valueOf(z69.a(iE2))), false, false, false, null, 8152);
                            Lazy lazy = c.a;
                            c.c(null, null, null, new ExitPlayRetainDialog$startPlayer$1(this, null));
                        } else {
                            frameLayout = frameLayout2;
                        }
                        RecommendBook recommendBook2 = this.m;
                        List<String> tag = recommendBook2 != null ? recommendBook2.getTag() : null;
                        Context context2 = getContext();
                        if (context2 == null) {
                            i2 = 1;
                        } else {
                            po5 po5Var2 = (po5) this.c;
                            if (po5Var2 == null || (expandableFlowLayout2 = po5Var2.w) == null) {
                                i2 = 1;
                            } else {
                                if (tag != null) {
                                    i2 = 1;
                                    int i3 = tag.isEmpty() ^ true ? 0 : 8;
                                    expandableFlowLayout2.setVisibility(i3);
                                } else {
                                    i2 = 1;
                                }
                                expandableFlowLayout2.setVisibility(i3);
                            }
                            po5 po5Var3 = (po5) this.c;
                            if (po5Var3 != null && (expandableFlowLayout = po5Var3.w) != null) {
                                expandableFlowLayout.post(new be(this, 23, tag, context2));
                            }
                        }
                        jr0.L(new te3(this, i2), frameLayout);
                        goa.n(new te3(this, 2), po5Var.q);
                        goa.n(new te3(this, 3), po5Var.r);
                    }
                    qr5 lifecycle = getLifecycle();
                    lifecycle.getClass();
                    x20.I(context, lifecycle, new te3(this, 4));
                }
            }
            z = false;
        }
        m(z);
        D();
        A();
        BaseEpisodeEntity baseEpisodeEntity = this.p;
        String str = (baseEpisodeEntity == null || (book_id = baseEpisodeEntity.getBook_id()) == null) ? "" : book_id;
        BaseEpisodeEntity baseEpisodeEntity2 = this.p;
        String str2 = (baseEpisodeEntity2 == null || (chapter_id = baseEpisodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
        BaseEpisodeEntity baseEpisodeEntity3 = this.p;
        ?? serial_number = z;
        if (baseEpisodeEntity3 != null) {
            serial_number = baseEpisodeEntity3.getSerial_number();
        }
        com.newleaf.app.android.victor.player.report.a.a("show", "", str, str2, serial_number == true ? 1 : 0, 2, 0);
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.layout_exit_play_retain;
    }

    @Override // com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendDialog
    public final void y() {
        wi wiVarB = B();
        Lazy lazy = this.l;
        if (wiVarB != null) {
            wiVarB.B((ei1) lazy.getValue(), false);
        }
        wi wiVarB2 = B();
        if (wiVarB2 != null) {
            wiVarB2.h();
        }
        ((ei1) lazy.getValue()).a();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
