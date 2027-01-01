package com.newleaf.app.android.victor.profile.ugcPlayList.edit;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.b;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.a;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.view.DrawableLeftTextView;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.ao1;
import defpackage.bbb;
import defpackage.bf5;
import defpackage.bh7;
import defpackage.bqa;
import defpackage.cw1;
import defpackage.dqa;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.fo4;
import defpackage.goa;
import defpackage.gy1;
import defpackage.he9;
import defpackage.hqa;
import defpackage.hr1;
import defpackage.iqa;
import defpackage.ji1;
import defpackage.k24;
import defpackage.kqa;
import defpackage.lg3;
import defpackage.lqa;
import defpackage.lt8;
import defpackage.mqa;
import defpackage.pq1;
import defpackage.qe5;
import defpackage.qo8;
import defpackage.qpa;
import defpackage.re5;
import defpackage.rea;
import defpackage.sd0;
import defpackage.ue5;
import defpackage.vk;
import defpackage.we5;
import defpackage.wq8;
import defpackage.wt9;
import defpackage.x57;
import defpackage.xw5;
import defpackage.zab;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/edit/UgcPlaylistEditFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lk24;", "Lx57;", "<init>", "()V", "iqa", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcPlaylistEditFragment extends BaseVMFragment<k24, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ObservableListMultiTypeAdapter f2299i;
    public we5 j;
    public bf5 k;
    public boolean l;
    public int m;
    public boolean n;
    public xw5 o;
    public ao1 p;
    public String q;
    public final mqa r;
    public final mqa s;

    public UgcPlaylistEditFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(a.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment$special$$inlined$activityViewModels$default$2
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
        this.f2298h = new ObservableArrayList();
        this.n = true;
        this.q = "";
        this.r = new mqa(this, 1);
        this.s = new mqa(this, 0);
    }

    public final boolean A() {
        return w().g == 1;
    }

    public final boolean B() {
        return (A() || w().u) ? false : true;
    }

    public final void C() {
        if (w().s) {
            return;
        }
        if (B() && !this.n) {
            rea.g(R.string.ugc_privacy_uncheck_toast);
            return;
        }
        if (StringsKt.V(w().m)) {
            rea.g(R.string.ugc_title_required);
            return;
        }
        if (StringsKt.M(w().n, "\n\n\n", false)) {
            rea.g(R.string.ugc_desc_blank_lines_toast);
            return;
        }
        if (w().l.isEmpty()) {
            rea.g(R.string.ugc_min_series_required_toast);
            return;
        }
        a aVarW = w();
        if (aVarW.g == 1 && aVarW.f2295i == 3 && !aVarW.l()) {
            rea.g(R.string.ugc_no_change_toast);
            return;
        }
        if (w().m()) {
            xw5 xw5Var = this.o;
            if (xw5Var == null) {
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                xw5Var = new xw5(contextRequireContext);
                this.o = xw5Var;
            }
            if (!xw5Var.isShowing()) {
                xw5Var.show();
            }
            E(A() ? "save_click" : "publish_click");
            w().p();
        }
    }

    public final void D(boolean z) {
        ObservableArrayList observableArrayList = this.f2298h;
        if (z || observableArrayList.isEmpty() || !Intrinsics.b(CollectionsKt.J(observableArrayList, 1), w().l)) {
            ArrayList arrayList = new ArrayList(w().l.size() + 1);
            arrayList.add(iqa.a);
            arrayList.addAll(w().l);
            observableArrayList.setNewData(arrayList);
        }
    }

    public final void E(String str) {
        Lazy lazy = c.a;
        c.a(new UgcPlaylistEditFragment$reportPageClick$1(str, this, null));
    }

    public final void F() {
        this.l = false;
        TextView textView = ((k24) k()).r;
        textView.getClass();
        goa.i(textView);
        TextView textView2 = ((k24) k()).q;
        textView2.getClass();
        goa.s(textView2);
        FrameLayout frameLayout = ((k24) k()).s;
        frameLayout.getClass();
        goa.i(frameLayout);
        ((k24) k()).s.setTranslationY(0.0f);
        K();
    }

    public final void H(bf5 bf5Var) {
        boolean z = w().l.size() >= 12;
        DrawableLeftTextView drawableLeftTextView = bf5Var.q;
        drawableLeftTextView.setBackgroundResource(z ? R.drawable.bg_rs_fills_default_fill_5_corner20 : R.drawable.bg_rs_fills_default_fill_4_corner20);
        Context context = getContext();
        if (context != null) {
            drawableLeftTextView.setTextColor(pq1.getColor(context, z ? R.color.rs_texticon_default_disabled : R.color.rs_texticon_default_primary));
        }
        drawableLeftTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(z ? R.drawable.ic_rs_texticon_default_disabled_add_16 : R.drawable.ic_rs_texticon_default_primary_add_16, 0, 0, 0);
    }

    public final void I(bf5 bf5Var) {
        boolean zIsEmpty = w().l.isEmpty();
        DrawableLeftTextView drawableLeftTextView = bf5Var.r;
        drawableLeftTextView.setBackgroundResource(zIsEmpty ? R.drawable.bg_rs_fills_default_fill_5_corner20 : R.drawable.bg_rs_fills_default_fill_4_corner20);
        Context context = getContext();
        if (context != null) {
            drawableLeftTextView.setTextColor(pq1.getColor(context, zIsEmpty ? R.color.rs_texticon_default_disabled : R.color.rs_texticon_default_primary));
        }
        drawableLeftTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(zIsEmpty ? R.drawable.ic_rs_texticon_default_disabled_ugc_edit_16 : R.drawable.ic_rs_texticon_default_primary_ugc_edit_16, 0, 0, 0);
    }

    public final void J(bf5 bf5Var) {
        LoadFailView loadFailView = bf5Var.t;
        if (!w().l.isEmpty()) {
            loadFailView.f();
            loadFailView.setVisibility(8);
            return;
        }
        loadFailView.setEmptyErrorMsg(getString(R.string.ugc_no_shows_selected));
        loadFailView.setShowButtonToEmpty(false);
        loadFailView.setErrorContentWrapContent(true);
        loadFailView.setVisibility(0);
        loadFailView.h();
    }

    public final void K() {
        boolean zB = B();
        boolean z = w().m() && (!zB || this.n);
        ((k24) k()).q.setBackgroundResource(z ? R.drawable.bg_rs_fills_brand_default_corner24 : R.drawable.bg_rs_fills_brand_disabled_corner24);
        ((k24) k()).r.setBackgroundResource(z ? R.drawable.bg_rs_fills_brand_default_corner16 : R.drawable.bg_rs_fills_brand_disabled_corner16);
        Context context = getContext();
        if (context != null) {
            int color = pq1.getColor(context, z ? R.color.rs_texticon_fixed_primary : R.color.rs_texticon_fixed_disabled);
            ((k24) k()).q.setTextColor(color);
            ((k24) k()).r.setTextColor(color);
        }
        LinearLayout linearLayout = ((k24) k()).w;
        linearLayout.getClass();
        if (zB) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
        DrawableLeftTextView drawableLeftTextView = ((k24) k()).C;
        if (zB || w().l.size() >= 5) {
            drawableLeftTextView.getClass();
            drawableLeftTextView.setVisibility(8);
        } else {
            drawableLeftTextView.getClass();
            drawableLeftTextView.setVisibility(0);
        }
        bf5 bf5Var = this.k;
        if (bf5Var != null) {
            H(bf5Var);
            I(bf5Var);
            J(bf5Var);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_ugc_playlist_edit;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        this.q = lt8.a.a;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        final int i2 = 0;
        goa.n(new dqa(this, i2), ((k24) k()).t);
        if (A()) {
            ((k24) k()).q.setText(getString(R.string.preference_save));
            ((k24) k()).r.setText(getString(R.string.preference_save));
        } else {
            ((k24) k()).q.setText(getString(R.string.ugc_create));
            ((k24) k()).r.setText(getString(R.string.ugc_create));
        }
        int i3 = 7;
        goa.n(new dqa(this, i3), ((k24) k()).q);
        goa.n(new dqa(this, 8), ((k24) k()).r);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2298h);
        observableListMultiTypeAdapter.register(iqa.class, (ItemViewDelegate) new lqa(this, getViewLifecycleOwner()));
        observableListMultiTypeAdapter.register(UgcDraftBook.class, (ItemViewDelegate) new kqa(this, getViewLifecycleOwner()));
        this.f2299i = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((k24) k()).y;
        recyclerView.setLayoutManager(new UgcPlaylistEditFragment$initRecyclerView$2$1(recyclerView.getContext()));
        recyclerView.setAdapter(this.f2299i);
        recyclerView.addOnScrollListener(new qo8(this, i3));
        final int i4 = 1;
        we5 we5Var = new we5(new bqa(new qpa(this, i4), new dqa(this, 2)));
        RecyclerView recyclerView2 = ((k24) k()).y;
        RecyclerView recyclerView3 = we5Var.q;
        if (recyclerView3 != recyclerView2) {
            qe5 qe5Var = we5Var.y;
            if (recyclerView3 != null) {
                recyclerView3.removeItemDecoration(we5Var);
                we5Var.q.removeOnItemTouchListener(qe5Var);
                we5Var.q.removeOnChildAttachStateChangeListener(we5Var);
                ArrayList arrayList = we5Var.p;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    re5 re5Var = (re5) arrayList.get(0);
                    re5Var.g.cancel();
                    we5Var.m.e(we5Var.q, re5Var.e);
                }
                arrayList.clear();
                we5Var.v = null;
                VelocityTracker velocityTracker = we5Var.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    we5Var.s = null;
                }
                ue5 ue5Var = we5Var.x;
                if (ue5Var != null) {
                    ue5Var.a = false;
                    we5Var.x = null;
                }
                if (we5Var.w != null) {
                    we5Var.w = null;
                }
            }
            we5Var.q = recyclerView2;
            if (recyclerView2 != null) {
                Resources resources = recyclerView2.getResources();
                we5Var.f = resources.getDimension(androidx.recyclerview.R.dimen.item_touch_helper_swipe_escape_velocity);
                we5Var.g = resources.getDimension(androidx.recyclerview.R.dimen.item_touch_helper_swipe_escape_max_velocity);
                ViewConfiguration.get(we5Var.q.getContext()).getScaledTouchSlop();
                we5Var.q.addItemDecoration(we5Var);
                we5Var.q.addOnItemTouchListener(qe5Var);
                we5Var.q.addOnChildAttachStateChangeListener(we5Var);
                we5Var.x = new ue5(we5Var);
                we5Var.w = new wt9(we5Var.q.getContext(), we5Var.x);
            }
        }
        this.j = we5Var;
        goa.n(new dqa(this, i4), ((k24) k()).A);
        ao1 ao1Var = this.p;
        if (ao1Var != null) {
            ((View) ao1Var.c).getViewTreeObserver().removeOnGlobalLayoutListener((vk) ao1Var.e);
            ao1Var.d = null;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fo4 fo4Var = new fo4(this);
        ao1 ao1Var2 = new ao1();
        vk vkVar = new vk(ao1Var2, 9);
        ao1Var2.e = vkVar;
        View decorView = fragmentActivityRequireActivity.getWindow().getDecorView();
        ao1Var2.c = decorView;
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(vkVar);
        ao1Var2.d = fo4Var;
        this.p = ao1Var2;
        b onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        ds5 viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        int i5 = 10;
        onBackPressedDispatcher.a(viewLifecycleOwner, new sd0(this, i5));
        if (B()) {
            goa.n(new dqa(this, i5), ((k24) k()).u);
            int iG = ji1.g(R.color.color_6ea2f8);
            String string = getString(R.string.login_bottom_text);
            string.getClass();
            String string2 = getString(R.string.user_protocol1);
            string2.getClass();
            String string3 = getString(R.string.user_protocol2);
            string3.getClass();
            int iT = StringsKt.T(string, string2, 0, false, 6);
            int iT2 = StringsKt.T(string, string3, 0, false, 6);
            final TextView textView = ((k24) k()).B;
            gy1 gy1Var = gy1.b;
            textView.setMovementMethod(bh7.t());
            textView.setHighlightColor(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            if (iT != -1) {
                spannableStringBuilder.setSpan(new lg3(iG, new Function0() { // from class: eqa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i4;
                        UgcPlaylistEditFragment ugcPlaylistEditFragment = this;
                        TextView textView2 = textView;
                        switch (i6) {
                            case 0:
                                Context context = textView2.getContext();
                                if (context != null) {
                                    int i7 = WebActivity.R;
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageTitle(ugcPlaylistEditFragment.getString(R.string.privacy_policy));
                                    webPageConfig.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                                    Unit unit = Unit.a;
                                    Intent intent = new Intent(context, (Class<?>) WebActivity.class);
                                    intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    context.startActivity(intent);
                                }
                                break;
                            default:
                                Context context2 = textView2.getContext();
                                if (context2 != null) {
                                    int i8 = WebActivity.R;
                                    WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig2.setPageTitle(ugcPlaylistEditFragment.getString(R.string.terms_of_service));
                                    webPageConfig2.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                                    Unit unit2 = Unit.a;
                                    Intent intent2 = new Intent(context2, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                                    context2.startActivity(intent2);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }, true), iT, string2.length() + iT, 33);
            }
            if (iT2 != -1) {
                spannableStringBuilder.setSpan(new lg3(iG, new Function0() { // from class: eqa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i2;
                        UgcPlaylistEditFragment ugcPlaylistEditFragment = this;
                        TextView textView2 = textView;
                        switch (i6) {
                            case 0:
                                Context context = textView2.getContext();
                                if (context != null) {
                                    int i7 = WebActivity.R;
                                    WebPageConfig webPageConfig = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig.setPageTitle(ugcPlaylistEditFragment.getString(R.string.privacy_policy));
                                    webPageConfig.setPageUrl(AppConstants.INSTANCE.getPRIVACY_POLICY_URL());
                                    Unit unit = Unit.a;
                                    Intent intent = new Intent(context, (Class<?>) WebActivity.class);
                                    intent.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig);
                                    context.startActivity(intent);
                                }
                                break;
                            default:
                                Context context2 = textView2.getContext();
                                if (context2 != null) {
                                    int i8 = WebActivity.R;
                                    WebPageConfig webPageConfig2 = new WebPageConfig(null, null, null, false, null, null, null, false, null, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE, null);
                                    webPageConfig2.setPageTitle(ugcPlaylistEditFragment.getString(R.string.terms_of_service));
                                    webPageConfig2.setPageUrl(AppConstants.INSTANCE.getTERMS_SERVICE_URL());
                                    Unit unit2 = Unit.a;
                                    Intent intent2 = new Intent(context2, (Class<?>) WebActivity.class);
                                    intent2.putExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageConfig2);
                                    context2.startActivity(intent2);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }, true), iT2, string3.length() + iT2, 33);
            }
            textView.setText(spannableStringBuilder);
        }
        D(false);
        K();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (q()) {
            if (this.l) {
                y();
            }
            F();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final Animation onCreateAnimation(int i2, boolean z, int i3) {
        Context context;
        if (i3 != R.anim.anim_hold_300 || (context = getContext()) == null) {
            return super.onCreateAnimation(i2, z, i3);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i3);
        animationLoadAnimation.setAnimationListener(new hr1(this, 3));
        return animationLoadAnimation;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.k = null;
        View view = getView();
        if (view != null) {
            view.setLayerType(0, null);
        }
        xw5 xw5Var = this.o;
        if (xw5Var != null && xw5Var.isShowing()) {
            xw5Var.dismiss();
        }
        this.o = null;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.f2299i;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        ao1 ao1Var = this.p;
        if (ao1Var != null) {
            ((View) ao1Var.c).getViewTreeObserver().removeOnGlobalLayoutListener((vk) ao1Var.e);
            ao1Var.d = null;
        }
        this.p = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((x57) l()).g("main_scene", "wl_create_edit");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        UgcPlaylistPublishActivity ugcPlaylistPublishActivityZ;
        super.onResume();
        a aVarW = w();
        if (aVarW.g == 1 && aVarW.f2295i == 1) {
            rea.l(R.string.ugc_under_review_cannot_edit);
            if (!isAdded() || (ugcPlaylistPublishActivityZ = z()) == null) {
                return;
            }
            ugcPlaylistPublishActivityZ.K();
            return;
        }
        D(false);
        K();
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "wl_create_edit", cVar.a, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        com.newleaf.app.android.victor.fcm.b.d = null;
        cVar.s1("wl_create_edit");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        w().o.observe(getViewLifecycleOwner(), new he9(3, new hqa(this, 0)));
        w().p.observe(getViewLifecycleOwner(), new he9(3, new hqa(this, 1)));
        w().q.observe(getViewLifecycleOwner(), new he9(3, new hqa(this, 2)));
        ((k24) k()).x.setOnClickRefresh(new dqa(this, 9));
    }

    public final void v() {
        bf5 bf5Var;
        LinearLayout linearLayout;
        Layout layout;
        if (!this.l || this.m <= 0 || (bf5Var = this.k) == null || (linearLayout = bf5Var.x) == null || !linearLayout.isAttachedToWindow()) {
            return;
        }
        int height = (this.m - ((k24) k()).s.getHeight()) - goa.e(8.0f);
        int[] iArr = new int[2];
        linearLayout.getLocationInWindow(iArr);
        int height2 = (linearLayout.getHeight() + iArr[1]) - height;
        if (height2 < 0) {
            height2 = 0;
        }
        bf5 bf5Var2 = this.k;
        EditText editText = null;
        if (bf5Var2 != null) {
            EditText editText2 = bf5Var2.u;
            EditText editText3 = bf5Var2.v;
            if (editText3.isFocused()) {
                editText = editText3;
            } else if (editText2.isFocused()) {
                editText = editText2;
            }
        }
        if (editText != null && (layout = editText.getLayout()) != null) {
            int selectionStart = editText.getSelectionStart();
            if (selectionStart < 0) {
                selectionStart = 0;
            }
            int lineForOffset = layout.getLineForOffset(selectionStart);
            int[] iArr2 = new int[2];
            editText.getLocationInWindow(iArr2);
            int lineTop = layout.getLineTop(lineForOffset) + editText.getTotalPaddingTop() + iArr2[1];
            int lineBottom = layout.getLineBottom(lineForOffset) + editText.getTotalPaddingTop() + iArr2[1];
            int[] iArr3 = new int[2];
            ((k24) k()).y.getLocationInWindow(iArr3);
            int iE = lineTop - (goa.e(15.0f) + iArr3[1]);
            int i2 = lineBottom - height;
            if (height2 > iE) {
                height2 = iE;
            }
            if (height2 < i2) {
                height2 = i2;
            }
        }
        if (height2 != 0) {
            ((k24) k()).y.scrollBy(0, height2);
        }
    }

    public final a w() {
        return (a) this.g.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r2.equals(r0.z) == false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            r6 = this;
            java.lang.String r0 = "back_click"
            r6.E(r0)
            boolean r0 = r6.A()
            if (r0 == 0) goto L6a
            com.newleaf.app.android.victor.profile.ugcPlayList.a r0 = r6.w()
            int r1 = r0.g
            r2 = 1
            if (r1 == r2) goto L15
            goto L6a
        L15:
            java.lang.String r1 = r0.m
            java.lang.String r2 = r0.x
            boolean r1 = kotlin.jvm.internal.Intrinsics.b(r1, r2)
            if (r1 == 0) goto L55
            java.lang.String r1 = r0.n
            java.lang.String r2 = r0.y
            boolean r1 = kotlin.jvm.internal.Intrinsics.b(r1, r2)
            if (r1 == 0) goto L55
            com.newleaf.app.android.victor.base.multitype.ObservableArrayList r1 = r0.l
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = defpackage.dd1.o(r1, r3)
            r2.<init>(r3)
            int r3 = r1.size()
            r4 = 0
        L3b:
            if (r4 >= r3) goto L4d
            java.lang.Object r5 = r1.get(r4)
            int r4 = r4 + 1
            com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook r5 = (com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook) r5
            java.lang.String r5 = r5.getBookId()
            r2.add(r5)
            goto L3b
        L4d:
            java.util.List r0 = r0.z
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6a
        L55:
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto L73
            w17 r1 = new w17
            hqa r2 = new hqa
            r3 = 3
            r2.<init>(r6, r3)
            r1.<init>(r0, r2)
            r1.show()
            return
        L6a:
            com.newleaf.app.android.victor.profile.ugcPlayList.UgcPlaylistPublishActivity r6 = r6.z()
            if (r6 == 0) goto L73
            r6.K()
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment.x():void");
    }

    public final void y() {
        View currentFocus;
        View currentFocus2;
        FragmentActivity activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            currentFocus = ((k24) k()).d;
            currentFocus.getClass();
        }
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (currentFocus2 = activity2.getCurrentFocus()) == null) {
            return;
        }
        currentFocus2.clearFocus();
    }

    public final UgcPlaylistPublishActivity z() {
        FragmentActivity activity = getActivity();
        if (activity instanceof UgcPlaylistPublishActivity) {
            return (UgcPlaylistPublishActivity) activity;
        }
        return null;
    }
}
