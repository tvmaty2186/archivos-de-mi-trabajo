package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.player.realPlayer.f;
import defpackage.cd1;
import defpackage.cz7;
import defpackage.e15;
import defpackage.ev7;
import defpackage.goa;
import defpackage.ji1;
import defpackage.ks6;
import defpackage.l25;
import defpackage.r32;
import defpackage.rea;
import defpackage.rl2;
import defpackage.rl9;
import defpackage.rv;
import defpackage.u8b;
import defpackage.w34;
import defpackage.x57;
import defpackage.zo6;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerSubtitleDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lrl2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerSubtitleDialog extends BottomSheetVMDialogFragment<rl2, x57> {
    public Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ev7 f2195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2196i;
    public ArrayList j = new ArrayList();
    public String k = "";
    public int l;

    public final void A(Function1 function1) {
        this.g = function1;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        ev7 ev7Var = this.f2195h;
        if (ev7Var != null) {
            ev7Var.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
        if (this.l == 1) {
            u8b.l(window);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_player_subtitle;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList<String> stringArrayList = arguments.getStringArrayList("arg_items");
            if (stringArrayList != null) {
                this.j = stringArrayList;
            }
            this.k = arguments.getString("arg_cur_option", "");
            this.l = arguments.getInt("arg_view_strategy", 0);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        Context context;
        l();
        rv.Y(this, new ks6(this, 27));
        String strS = r32.s();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.j;
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList(arrayList2);
            if (arrayList2.contains(strS)) {
                arrayList3.remove(strS);
                arrayList3.add(0, strS);
            }
            int size = arrayList3.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                Integer num = (Integer) f.f2233h.get((String) obj);
                if (num != null) {
                    arrayList.add(Integer.valueOf(num.intValue()));
                }
                i2 = i4;
            }
        }
        Integer num2 = (Integer) f.f2233h.get(this.k);
        Integer numValueOf = num2 != null ? Integer.valueOf(num2.intValue()) : null;
        if (numValueOf == null || arrayList.isEmpty() || (context = getContext()) == null) {
            return;
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
        observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) new cz7(numValueOf, context, this, observableListMultiTypeAdapter));
        this.f2196i = observableListMultiTypeAdapter;
        ((rl2) o()).s.setAdapter(this.f2196i);
        ((rl2) o()).s.setLayoutManager(new LinearLayoutManager(context, 1, false));
        ((rl2) o()).s.addItemDecoration(new rl9(0, 0, 0, 0));
        ((LinearLayout) ((rl2) o()).d.findViewById(R.id.more_subtitle_off)).setOnClickListener(new e15(this, 23));
        if (Intrinsics.b(this.k, "off")) {
            ((ImageView) ((rl2) o()).d.findViewById(R.id.iv_off)).setVisibility(0);
            TextView textView = (TextView) ((rl2) o()).d.findViewById(R.id.tv_off);
            textView.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            w34.N(textView, null);
        }
        y();
        goa.n(new l25(this, 24), ((rl2) o()).q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return x57.class;
    }

    public final void y() {
        try {
            ((rl2) o()).d.post(new zo6(this, 28));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void z(String str) {
        rv.S("VideoPlay", "onClick   mCurOption=".concat(str));
        if (!ji1.w(AppConfig.INSTANCE.getApplication())) {
            rea.j(ji1.o(R.string.common_load_fail_network_error));
        } else {
            if (str.equals(this.k)) {
                return;
            }
            Function1 function1 = this.g;
            if (function1 != null) {
                function1.invoke(str);
            }
            dismiss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
    }
}
