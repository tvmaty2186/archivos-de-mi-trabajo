package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.realPlayer.f;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.SwitchButton;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cd1;
import defpackage.ev7;
import defpackage.fr7;
import defpackage.goa;
import defpackage.ji1;
import defpackage.ks6;
import defpackage.kw3;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.ly7;
import defpackage.ol2;
import defpackage.oq7;
import defpackage.pe;
import defpackage.rv;
import defpackage.tp4;
import defpackage.u8b;
import defpackage.v10;
import defpackage.w34;
import defpackage.x57;
import defpackage.xxa;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerMoreDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lol2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerMoreDialog extends BottomSheetVMDialogFragment<ol2, x57> {
    public Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public pe f2188i;
    public ev7 j;
    public ev7 k;
    public ev7 l;
    public PlayerContainerView2 m;
    public int n = 1;
    public float o = 1.0f;
    public String p = "720p";
    public String q = "";
    public int r;

    public static void A(PlayerMoreDialog playerMoreDialog, int i2, float f, String str, int i3) {
        if ((i3 & 2) != 0) {
            f = 1.0f;
        }
        if ((i3 & 4) != 0) {
            str = "720p";
        }
        String str2 = (i3 & 8) != 0 ? "" : "English";
        playerMoreDialog.n = i2;
        playerMoreDialog.o = f;
        playerMoreDialog.p = str;
        playerMoreDialog.q = str2;
        playerMoreDialog.r = 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        Function0 function0 = this.g;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.m = null;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        FragmentActivity activity = getActivity();
        boolean z = false;
        if (activity != null && u8b.n(activity)) {
            z = true;
        }
        if ((this.r != 1 && !z) || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        u8b.l(window);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_player_more;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        tp4 r;
        l();
        y();
        rv.Y(this, new ks6(this, 24));
        TextView textView = ((ol2) o()).Q;
        textView.getClass();
        Boolean boolQ = null;
        w34.P(textView, null);
        TextView textView2 = ((ol2) o()).O;
        textView2.getClass();
        w34.P(textView2, null);
        TextView textView3 = ((ol2) o()).N;
        textView3.getClass();
        w34.P(textView3, null);
        TextView textView4 = ((ol2) o()).P;
        textView4.getClass();
        w34.P(textView4, null);
        TextView textView5 = ((ol2) o()).I;
        textView5.getClass();
        w34.P(textView5, null);
        TextView textView6 = ((ol2) o()).H;
        textView6.getClass();
        w34.P(textView6, null);
        TextView textView7 = ((ol2) o()).M;
        textView7.getClass();
        w34.P(textView7, null);
        if (ji1.x()) {
            for (ImageView imageView : cd1.i(((ol2) o()).q, ((ol2) o()).r, ((ol2) o()).s, ((ol2) o()).t, ((ol2) o()).u, ((ol2) o()).v)) {
                imageView.setImageResource(R.drawable.icon_more_arrow_left);
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(0);
                }
            }
        }
        int i2 = this.n;
        int i3 = 2;
        if (i2 == 0 || i2 == 2) {
            LinearLayout linearLayout = ((ol2) o()).y;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = ((ol2) o()).B;
            linearLayout2.getClass();
            linearLayout2.setVisibility(8);
            View view = ((ol2) o()).U;
            view.getClass();
            view.setVisibility(8);
            LinearLayout linearLayout3 = ((ol2) o()).x;
            linearLayout3.getClass();
            linearLayout3.setVisibility(8);
        }
        if (this.n == 0) {
            xxa.a.getClass();
            if (l.l0()) {
                LinearLayout linearLayout4 = ((ol2) o()).A;
                linearLayout4.getClass();
                linearLayout4.setVisibility(0);
                View view2 = ((ol2) o()).V;
                view2.getClass();
                view2.setVisibility(0);
            } else {
                LinearLayout linearLayout5 = ((ol2) o()).A;
                linearLayout5.getClass();
                linearLayout5.setVisibility(8);
                View view3 = ((ol2) o()).V;
                view3.getClass();
                view3.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout6 = ((ol2) o()).A;
            linearLayout6.getClass();
            linearLayout6.setVisibility(8);
            View view4 = ((ol2) o()).V;
            view4.getClass();
            view4.setVisibility(8);
        }
        AtomicBoolean atomicBoolean = oq7.o;
        if (!lb0.E()) {
            LinearLayout linearLayout7 = ((ol2) o()).B;
            linearLayout7.getClass();
            linearLayout7.setVisibility(8);
            View view5 = ((ol2) o()).U;
            view5.getClass();
            view5.setVisibility(8);
        }
        PlayerContainerView2 playerContainerView2 = this.m;
        if (playerContainerView2 != null && (r = playerContainerView2.getR()) != null) {
            boolQ = r.q();
        }
        if (Intrinsics.b(boolQ, Boolean.FALSE)) {
            rv.C("PlayerContainerDialog", "ali MediaPlay get SubtitleList is null.");
            this.q = "";
        }
        if (this.q.length() > 0) {
            Integer num = (Integer) f.f2233h.get(this.q);
            if (num != null) {
                ((ol2) o()).J.setText(getString(num.intValue()));
            }
        } else {
            LinearLayout linearLayout8 = ((ol2) o()).x;
            linearLayout8.getClass();
            linearLayout8.setVisibility(8);
        }
        LinearLayout linearLayout9 = ((ol2) o()).x;
        linearLayout9.getClass();
        int i4 = 1;
        boolean z = linearLayout9.getVisibility() == 0;
        String str = this.q;
        rv.S("PlayerContainerDialog", "dialogMore0=" + z + "  subtitleLanguage=" + str + "  item=" + f.f2233h.get(str));
        if (Intrinsics.b(this.p, TJAdUnitConstants.String.FALSE)) {
            LinearLayout linearLayout10 = ((ol2) o()).C;
            linearLayout10.getClass();
            linearLayout10.setVisibility(8);
            View view6 = ((ol2) o()).T;
            view6.getClass();
            view6.setVisibility(8);
        } else {
            String str2 = this.p;
            this.p = Intrinsics.b(str2, "1440p") ? "2K" : Intrinsics.b(str2, "2160p") ? "4K" : this.p;
            ((ol2) o()).H.setText(this.p);
        }
        goa.n(new ly7(this, i4), ((ol2) o()).z);
        goa.n(new ly7(this, i3), ((ol2) o()).D);
        goa.n(new ly7(this, 3), ((ol2) o()).A);
        ((ol2) o()).I.setText(this.o + "x");
        goa.n(new ly7(this, 4), ((ol2) o()).E);
        goa.n(new ly7(this, 5), ((ol2) o()).C);
        goa.n(new ly7(this, 6), ((ol2) o()).F);
        SwitchButton switchButton = ((ol2) o()).K;
        g gVar = g.a;
        switchButton.g = g.S();
        switchButton.m = false;
        switchButton.a(false);
        z("panel_show", ((ol2) o()).K.g);
        ((ol2) o()).K.setSwitchListener(new kw3(this, 25));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return x57.class;
    }

    public final void y() {
        try {
            ol2 ol2Var = (ol2) o();
            ol2Var.d.post(new fr7(7, ol2Var, this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void z(String str, boolean z) {
        String book_id;
        String chapter_id;
        PlayerContainerView2 playerContainerView2 = this.m;
        if (playerContainerView2 != null) {
            LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "chap_play_scene");
            linkedHashMapN.put("_page_name", "player");
            EpisodeEntity episodeEntity = playerContainerView2.getViewModel().F;
            String str2 = "";
            if (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) {
                book_id = "";
            }
            linkedHashMapN.put("_story_id", book_id);
            EpisodeEntity episodeEntity2 = playerContainerView2.getViewModel().F;
            if (episodeEntity2 != null && (chapter_id = episodeEntity2.getChapter_id()) != null) {
                str2 = chapter_id;
            }
            linkedHashMapN.put("_chap_id", str2);
            EpisodeEntity episodeEntity3 = playerContainerView2.getViewModel().F;
            linkedHashMapN.put("_chap_order_id", Integer.valueOf(episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0));
            linkedHashMapN.put("PIP_stat", Integer.valueOf(z ? 1 : 0));
            lt8.a.I("m_custom_event", "play_PIP_panel", linkedHashMapN);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
    }
}
