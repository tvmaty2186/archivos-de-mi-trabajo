package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountPageStatus;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.bbb;
import defpackage.be2;
import defpackage.c6;
import defpackage.cw1;
import defpackage.d7b;
import defpackage.ebb;
import defpackage.ee2;
import defpackage.fb;
import defpackage.fe2;
import defpackage.goa;
import defpackage.he2;
import defpackage.jz3;
import defpackage.l52;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.nq5;
import defpackage.p6b;
import defpackage.pq1;
import defpackage.r6b;
import defpackage.ts9;
import defpackage.uw4;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xd2;
import defpackage.zab;
import defpackage.zd2;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountReasonFragmentV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ljz3;", "Lx57;", "<init>", "()V", "fe2", "ee2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountReasonFragmentV2 extends BaseVMFragment<jz3, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f2291i;
    public int j;
    public int k;
    public int l;
    public nq5 m;
    public final be2 n;
    public final be2 o;
    public final c6 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v5, types: [be2] */
    /* JADX WARN: Type inference failed for: r1v6, types: [be2] */
    public DeleteAccountReasonFragmentV2() {
        super(true);
        final int i2 = 1;
        final Function0 function0 = null;
        this.g = new zab(wq8.a(b.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2$special$$inlined$activityViewModels$default$2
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
        this.f2291i = new int[2];
        this.k = Integer.MAX_VALUE;
        final int i3 = 0;
        this.n = new Runnable(this) { // from class: be2
            public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindFocus;
                View viewFindContainingItemView;
                View viewFindViewById;
                nq5 nq5Var;
                int i4 = i3;
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
                switch (i4) {
                    case 0:
                        int[] iArr = deleteAccountReasonFragmentV2.f2291i;
                        if (deleteAccountReasonFragmentV2.isAdded() && deleteAccountReasonFragmentV2.q() && deleteAccountReasonFragmentV2.k != Integer.MAX_VALUE && (viewFindFocus = ((jz3) deleteAccountReasonFragmentV2.k()).d.findFocus()) != null) {
                            if (viewFindFocus.getId() != R.id.et_other_description) {
                                viewFindFocus = null;
                            }
                            if (viewFindFocus != null && (viewFindContainingItemView = ((jz3) deleteAccountReasonFragmentV2.k()).r.findContainingItemView(viewFindFocus)) != null && (viewFindViewById = viewFindContainingItemView.findViewById(R.id.v_other_input_bg)) != null) {
                                viewFindViewById.getLocationInWindow(iArr);
                                int iE = (goa.e(8.0f) + (viewFindViewById.getHeight() + iArr[1])) - deleteAccountReasonFragmentV2.k;
                                if (iE < 0) {
                                    iE = 0;
                                }
                                if (iE > 0) {
                                    ((jz3) deleteAccountReasonFragmentV2.k()).s.getLocationInWindow(iArr);
                                    int iE2 = goa.e(8.0f) + ((((jz3) deleteAccountReasonFragmentV2.k()).s.getHeight() + iArr[1]) - deleteAccountReasonFragmentV2.k);
                                    if (iE2 < 0) {
                                        iE2 = 0;
                                    }
                                    int i5 = deleteAccountReasonFragmentV2.j + iE2;
                                    if (((jz3) deleteAccountReasonFragmentV2.k()).s.getPaddingBottom() != i5) {
                                        NestedScrollView nestedScrollView = ((jz3) deleteAccountReasonFragmentV2.k()).s;
                                        nestedScrollView.getClass();
                                        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), i5);
                                    }
                                    ((jz3) deleteAccountReasonFragmentV2.k()).s.scrollBy(0, iE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (deleteAccountReasonFragmentV2.isAdded() && deleteAccountReasonFragmentV2.q() && (nq5Var = deleteAccountReasonFragmentV2.m) != null) {
                            View view = ((jz3) deleteAccountReasonFragmentV2.k()).d;
                            view.getClass();
                            FragmentActivity fragmentActivity = nq5Var.a;
                            if (!nq5Var.isShowing() && view.getWindowToken() != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                                try {
                                    nq5Var.showAtLocation(view, 0, 0, 0);
                                } catch (WindowManager.BadTokenException unused) {
                                    nq5Var.a();
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.o = new Runnable(this) { // from class: be2
            public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindFocus;
                View viewFindContainingItemView;
                View viewFindViewById;
                nq5 nq5Var;
                int i4 = i2;
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
                switch (i4) {
                    case 0:
                        int[] iArr = deleteAccountReasonFragmentV2.f2291i;
                        if (deleteAccountReasonFragmentV2.isAdded() && deleteAccountReasonFragmentV2.q() && deleteAccountReasonFragmentV2.k != Integer.MAX_VALUE && (viewFindFocus = ((jz3) deleteAccountReasonFragmentV2.k()).d.findFocus()) != null) {
                            if (viewFindFocus.getId() != R.id.et_other_description) {
                                viewFindFocus = null;
                            }
                            if (viewFindFocus != null && (viewFindContainingItemView = ((jz3) deleteAccountReasonFragmentV2.k()).r.findContainingItemView(viewFindFocus)) != null && (viewFindViewById = viewFindContainingItemView.findViewById(R.id.v_other_input_bg)) != null) {
                                viewFindViewById.getLocationInWindow(iArr);
                                int iE = (goa.e(8.0f) + (viewFindViewById.getHeight() + iArr[1])) - deleteAccountReasonFragmentV2.k;
                                if (iE < 0) {
                                    iE = 0;
                                }
                                if (iE > 0) {
                                    ((jz3) deleteAccountReasonFragmentV2.k()).s.getLocationInWindow(iArr);
                                    int iE2 = goa.e(8.0f) + ((((jz3) deleteAccountReasonFragmentV2.k()).s.getHeight() + iArr[1]) - deleteAccountReasonFragmentV2.k);
                                    if (iE2 < 0) {
                                        iE2 = 0;
                                    }
                                    int i5 = deleteAccountReasonFragmentV2.j + iE2;
                                    if (((jz3) deleteAccountReasonFragmentV2.k()).s.getPaddingBottom() != i5) {
                                        NestedScrollView nestedScrollView = ((jz3) deleteAccountReasonFragmentV2.k()).s;
                                        nestedScrollView.getClass();
                                        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), i5);
                                    }
                                    ((jz3) deleteAccountReasonFragmentV2.k()).s.scrollBy(0, iE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (deleteAccountReasonFragmentV2.isAdded() && deleteAccountReasonFragmentV2.q() && (nq5Var = deleteAccountReasonFragmentV2.m) != null) {
                            View view = ((jz3) deleteAccountReasonFragmentV2.k()).d;
                            view.getClass();
                            FragmentActivity fragmentActivity = nq5Var.a;
                            if (!nq5Var.isShowing() && view.getWindowToken() != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed()) {
                                try {
                                    nq5Var.showAtLocation(view, 0, 0, 0);
                                } catch (WindowManager.BadTokenException unused) {
                                    nq5Var.a();
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        this.p = new c6(this, 16);
    }

    public static final void v(DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2) {
        c6 c6Var = deleteAccountReasonFragmentV2.p;
        if (Build.VERSION.SDK_INT < 30) {
            return;
        }
        ((jz3) deleteAccountReasonFragmentV2.k()).s.removeCallbacks(c6Var);
        deleteAccountReasonFragmentV2.l = 0;
        ((jz3) deleteAccountReasonFragmentV2.k()).s.postOnAnimation(c6Var);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_delete_account_reason_v2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        w().n();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        jz3 jz3Var = (jz3) k();
        uw4 uw4Var = jz3Var.t;
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        uw4Var.v.setText(getString(R.string.delete_account));
        final int i2 = 1;
        goa.n(new Function0(this) { // from class: ae2
            public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
                switch (i3) {
                    case 0:
                        deleteAccountReasonFragmentV2.w().n();
                        break;
                    case 1:
                        FragmentActivity activity = deleteAccountReasonFragmentV2.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    default:
                        deleteAccountReasonFragmentV2.w();
                        Account account = deleteAccountReasonFragmentV2.w().x;
                        b.p("confirm_click", "delete_questionnaire_page", "main_page", new DeleteAccountPageStatus(account != null ? account.getCoins() : 0, account != null ? account.getBonus() : 0, account != null ? account.getVipPoints() : 0, account != null ? account.getVip_status() : 0, account != null ? account.getVip_expire() : 0), deleteAccountReasonFragmentV2.w().m());
                        b bVarW = deleteAccountReasonFragmentV2.w();
                        if (Intrinsics.b(bVarW.p.getValue(), Boolean.TRUE) && !bVarW.m.isEmpty()) {
                            bVarW.v = true;
                            bVarW.s.setValue(null);
                        }
                        break;
                }
                return Unit.a;
            }
        }, uw4Var.q);
        AppCompatTextView appCompatTextView = jz3Var.u;
        appCompatTextView.setEnabled(Intrinsics.b(w().p.getValue(), Boolean.TRUE));
        final int i3 = 2;
        goa.n(new Function0(this) { // from class: ae2
            public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
                switch (i4) {
                    case 0:
                        deleteAccountReasonFragmentV2.w().n();
                        break;
                    case 1:
                        FragmentActivity activity = deleteAccountReasonFragmentV2.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    default:
                        deleteAccountReasonFragmentV2.w();
                        Account account = deleteAccountReasonFragmentV2.w().x;
                        b.p("confirm_click", "delete_questionnaire_page", "main_page", new DeleteAccountPageStatus(account != null ? account.getCoins() : 0, account != null ? account.getBonus() : 0, account != null ? account.getVipPoints() : 0, account != null ? account.getVip_status() : 0, account != null ? account.getVip_expire() : 0), deleteAccountReasonFragmentV2.w().m());
                        b bVarW = deleteAccountReasonFragmentV2.w();
                        if (Intrinsics.b(bVarW.p.getValue(), Boolean.TRUE) && !bVarW.m.isEmpty()) {
                            bVarW.v = true;
                            bVarW.s.setValue(null);
                        }
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView);
        LoadFailView loadFailView = ((jz3) k()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyErrorMsg(getString(R.string.common_no_data));
        loadFailView.g(getViewLifecycleOwner().getLifecycle());
        final int i4 = 0;
        loadFailView.setOnClickRefresh(new Function0(this) { // from class: ae2
            public final /* synthetic */ DeleteAccountReasonFragmentV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.b;
                switch (i5) {
                    case 0:
                        deleteAccountReasonFragmentV2.w().n();
                        break;
                    case 1:
                        FragmentActivity activity = deleteAccountReasonFragmentV2.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    default:
                        deleteAccountReasonFragmentV2.w();
                        Account account = deleteAccountReasonFragmentV2.w().x;
                        b.p("confirm_click", "delete_questionnaire_page", "main_page", new DeleteAccountPageStatus(account != null ? account.getCoins() : 0, account != null ? account.getBonus() : 0, account != null ? account.getVipPoints() : 0, account != null ? account.getVip_status() : 0, account != null ? account.getVip_expire() : 0), deleteAccountReasonFragmentV2.w().m());
                        b bVarW = deleteAccountReasonFragmentV2.w();
                        if (Intrinsics.b(bVarW.p.getValue(), Boolean.TRUE) && !bVarW.m.isEmpty()) {
                            bVarW.v = true;
                            bVarW.s.setValue(null);
                        }
                        break;
                }
                return Unit.a;
            }
        });
        Context context = getContext();
        if (context != null) {
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(w().l);
            observableListMultiTypeAdapter.register(he2.class, (ItemViewDelegate) new fe2(this));
            observableListMultiTypeAdapter.register(xd2.class, (ItemViewDelegate) new ee2(this));
            this.f2290h = observableListMultiTypeAdapter;
            RecyclerView recyclerView = ((jz3) k()).r;
            recyclerView.setItemAnimator(null);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = this.f2290h;
            if (observableListMultiTypeAdapter2 == null) {
                Intrinsics.h("reasonAdapter");
                throw null;
            }
            recyclerView.setAdapter(observableListMultiTypeAdapter2);
            lb0.Y(recyclerView, new ts9(goa.g(1.0f), pq1.getColor(context, R.color.line_divider)));
        }
        this.j = ((jz3) k()).s.getPaddingBottom();
        if (Build.VERSION.SDK_INT >= 30) {
            View view = ((jz3) k()).d;
            l52 l52Var = new l52(this, 3);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(view, l52Var);
            p6b.c(((jz3) k()).d);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.m = new nq5(activity, new zd2(this, 4));
        ((jz3) k()).d.post(this.o);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (this.f2290h != null) {
            ((jz3) k()).r.setAdapter(null);
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2290h;
            if (observableListMultiTypeAdapter == null) {
                Intrinsics.h("reasonAdapter");
                throw null;
            }
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        ((jz3) k()).s.removeCallbacks(this.n);
        ((jz3) k()).s.removeCallbacks(this.p);
        ((jz3) k()).d.removeCallbacks(this.o);
        View view = ((jz3) k()).d;
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(view, null);
        nq5 nq5Var = this.m;
        if (nq5Var != null) {
            nq5Var.a();
        }
        this.m = null;
        this.k = Integer.MAX_VALUE;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        w().g("main_scene", "delete_questionnaire_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        b bVarW = w();
        c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(bVarW, "main_scene", "delete_questionnaire_page", cVar.a, null, true, null, null, 104);
        cVar.s1("delete_questionnaire_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        w().n.observe(getViewLifecycleOwner(), new fb(19, new zd2(this, 0)));
        w().p.observe(getViewLifecycleOwner(), new fb(19, new zd2(this, 1)));
        w().o.observe(getViewLifecycleOwner(), new fb(19, new zd2(this, 2)));
        w().r.observe(getViewLifecycleOwner(), new fb(19, new zd2(this, 3)));
    }

    public final b w() {
        return (b) this.g.getValue();
    }

    public final void x(int i2, boolean z) {
        if (isAdded() && q()) {
            be2 be2Var = this.n;
            if (!z) {
                ((jz3) k()).s.removeCallbacks(be2Var);
                this.k = Integer.MAX_VALUE;
                NestedScrollView nestedScrollView = ((jz3) k()).s;
                nestedScrollView.getClass();
                nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), this.j);
                return;
            }
            View view = ((jz3) k()).d;
            int[] iArr = this.f2291i;
            view.getLocationInWindow(iArr);
            this.k = (((jz3) k()).d.getHeight() + iArr[1]) - i2;
            ((jz3) k()).s.removeCallbacks(be2Var);
            ((jz3) k()).s.post(be2Var);
        }
    }
}
