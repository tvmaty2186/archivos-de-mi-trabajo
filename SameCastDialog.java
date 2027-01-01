package com.newleaf.app.android.victor.hall.discover.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.player.bean.Cast;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.aj0;
import defpackage.da8;
import defpackage.goa;
import defpackage.j49;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.k08;
import defpackage.o57;
import defpackage.p08;
import defpackage.qc4;
import defpackage.rl9;
import defpackage.rv;
import defpackage.rz7;
import defpackage.sl2;
import defpackage.sp4;
import defpackage.u08;
import defpackage.u8b;
import defpackage.vc8;
import defpackage.vk;
import defpackage.xla;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/dialog/SameCastDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lsl2;", "Lcom/newleaf/app/android/victor/hall/foryou/viewmodel/g;", "<init>", "()V", "mq5", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SameCastDialog extends BottomSheetVMDialogFragment<sl2, g> {
    public LinearLayoutManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2016i = kotlin.a.b(new vc8(21));
    public int j = -1;
    public final vk k = new vk(this, 7);

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int n() {
        return 4;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((sl2) o()).d.getViewTreeObserver().removeOnGlobalLayoutListener(this.k);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        Function0 function0 = this.f2015h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        this.j = bottomSheetBehavior != null ? bottomSheetBehavior.L : -1;
        super.onPause();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        BottomSheetBehavior bottomSheetBehavior;
        super.onStart();
        int i2 = this.j;
        if ((i2 == 3 || i2 == 4) && (bottomSheetBehavior = this.d) != null) {
            bottomSheetBehavior.N(i2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int q() {
        return (int) (z69.h() * 0.6f);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_playing_detail_samecast;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((g) p()).l = xla.b(arguments.getSerializable("actors"));
            ((g) p()).o = arguments.getString("curPageName");
            ((g) p()).p = arguments.getString("_pre_page_name");
            g gVar = (g) p();
            String string = arguments.getString("_scene_name");
            if (string == null) {
                string = "";
            }
            gVar.n = string;
            ((g) p()).j = arguments.getInt("enterType");
            g gVar2 = (g) p();
            Serializable serializable = arguments.getSerializable("playletEntity");
            gVar2.q = serializable instanceof sp4 ? (sp4) serializable : null;
            ((g) p()).r = arguments.getString("report_info");
            ((g) p()).s = arguments.getString("currentActorId");
            ArrayList arrayList = new ArrayList();
            List<Cast> list = ((g) p()).l;
            if (list != null) {
                for (Cast cast : list) {
                    if (cast != null) {
                        String actor_id = cast.getActor_id();
                        if (actor_id == null) {
                            actor_id = "";
                        }
                        arrayList.add(actor_id);
                    }
                }
            }
            g gVar3 = (g) p();
            String json = qc4.a.toJson(arrayList);
            json.getClass();
            gVar3.k = json;
        }
        ((sl2) o()).t.post(new j49(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        l();
        rv.Y(this, new rz7(this, 20));
        ((sl2) o()).v.getClass();
        ((sl2) o()).v.setText(R.string.cast);
        Lazy lazy = this.f2016i;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            ((sl2) o()).d.setBackgroundResource(R.drawable.bg_rs_fills_backgrounds_bg_2_top_corner24);
            ((sl2) o()).u.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_2_corner12);
            ((sl2) o()).v.setTextAppearance(R.style.rs_headline_semibold);
            ((sl2) o()).v.setTextColor(ji1.g(R.color.rs_texticon_default_primary));
        }
        y();
        BottomSheetBehavior bottomSheetBehavior = this.d;
        int i2 = 4;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.w(new aj0(this, i2));
        }
        final int i3 = 0;
        goa.n(new Function0(this) { // from class: i49
            public final /* synthetic */ SameCastDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                SameCastDialog sameCastDialog = this.b;
                switch (i4) {
                    case 0:
                        sameCastDialog.dismiss();
                        break;
                    default:
                        ((g) sameCastDialog.p()).j(true);
                        break;
                }
                return Unit.a;
            }
        }, ((sl2) o()).q);
        ((sl2) o()).r.getLayoutParams().height = (q() / 4) * 3;
        final int i4 = 1;
        ((sl2) o()).r.setOnClickRefresh(new Function0(this) { // from class: i49
            public final /* synthetic */ SameCastDialog b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                SameCastDialog sameCastDialog = this.b;
                switch (i5) {
                    case 0:
                        sameCastDialog.dismiss();
                        break;
                    default:
                        ((g) sameCastDialog.p()).j(true);
                        break;
                }
                return Unit.a;
            }
        });
        ((sl2) o()).r.setAsyncBackground(true);
        ((sl2) o()).r.setEmptyErrorMsg(getString(R.string.common_no_data));
        ((sl2) o()).t.setNestedScrollingEnabled(false);
        ((sl2) o()).t.D(new RefreshFooterView(getContext(), null));
        ((sl2) o()).t.B = false;
        ((sl2) o()).t.A(false);
        ((sl2) o()).t.L = false;
        ((sl2) o()).t.K = false;
        ((sl2) o()).t.C(new da8(this, 11));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((g) p()).f2055h);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(this, 4, R.layout.foot_view_no_more_data_layout));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            observableListMultiTypeAdapter.register(k08.class, (ItemViewDelegate) new p08(this, (g) p()));
        } else {
            observableListMultiTypeAdapter.register(k08.class, (ItemViewDelegate) new u08(this, (g) p()));
        }
        ((sl2) o()).s.addItemDecoration(new rl9(0, 0, z69.a(24.0f), true));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            ((sl2) o()).s.setPadding(((sl2) o()).s.getPaddingLeft(), ((sl2) o()).s.getPaddingTop(), ((sl2) o()).s.getPaddingRight(), z69.a(34.0f));
        }
        this.g = new LinearLayoutManager(((sl2) o()).s.getContext(), 1, false);
        RecyclerView recyclerView = ((sl2) o()).s;
        LinearLayoutManager linearLayoutManager = this.g;
        if (linearLayoutManager == null) {
            Intrinsics.h("layoutManager");
            throw null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        ((sl2) o()).s.setAdapter(observableListMultiTypeAdapter);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return g.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
        final int i2 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_ADD, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.discover.dialog.d
            public final /* synthetic */ SameCastDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                SameCastDialog sameCastDialog = this.b;
                String str = (String) obj;
                switch (i3) {
                    case 0:
                        if (sameCastDialog.isAdded() && sameCastDialog.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            sameCastDialog.p().h(null, null, new SameCastDialog$notifyItemFollow$1(str, sameCastDialog, true, null));
                            break;
                        }
                        break;
                    default:
                        if (sameCastDialog.isAdded() && sameCastDialog.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            sameCastDialog.p().h(null, null, new SameCastDialog$notifyItemFollow$1(str, sameCastDialog, false, null));
                            break;
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_ACTOR_FOLLOW_CHANGE_DEL, String.class).observe(this, new jc7(this) { // from class: com.newleaf.app.android.victor.hall.discover.dialog.d
            public final /* synthetic */ SameCastDialog b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                SameCastDialog sameCastDialog = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        if (sameCastDialog.isAdded() && sameCastDialog.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            sameCastDialog.p().h(null, null, new SameCastDialog$notifyItemFollow$1(str, sameCastDialog, true, null));
                            break;
                        }
                        break;
                    default:
                        if (sameCastDialog.isAdded() && sameCastDialog.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            sameCastDialog.p().h(null, null, new SameCastDialog$notifyItemFollow$1(str, sameCastDialog, false, null));
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void y() {
        int iH = z69.h();
        FragmentActivity activity = getActivity();
        int i2 = 1;
        if (activity != null) {
            u8b.n(activity);
        }
        ((sl2) o()).d.getLayoutParams().height = (int) (((double) iH) * 0.8d);
        ((sl2) o()).d.requestLayout();
        BottomSheetBehavior bottomSheetBehavior = this.d;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.M((int) (z69.h() * 0.6f));
        }
        ((sl2) o()).t.post(new j49(this, i2));
    }
}
