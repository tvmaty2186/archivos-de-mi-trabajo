package com.newleaf.app.android.victor.profile.preference;

import android.graphics.Color;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import defpackage.asa;
import defpackage.b58;
import defpackage.d58;
import defpackage.f58;
import defpackage.gd7;
import defpackage.goa;
import defpackage.i58;
import defpackage.l53;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.n9;
import defpackage.r58;
import defpackage.s58;
import defpackage.t58;
import defpackage.v48;
import defpackage.va3;
import defpackage.w48;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/preference/PreferencesActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ln9;", "Lcom/newleaf/app/android/victor/profile/preference/c;", "<init>", "()V", "d58", "l53", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PreferencesActivity extends BaseVMActivity<n9, c> {
    public static final /* synthetic */ int H = 0;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;

    public PreferencesActivity() {
        super(0);
        this.E = kotlin.a.b(new b58(this, 0));
        this.F = kotlin.a.b(new b58(this, 2));
        this.G = kotlin.a.b(new b58(this, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_preferences;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        ((c) D()).k();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        a.e("show", "choose_favorite_style", null, null, 12);
        ((n9) C()).w.setBackground(new asa(new float[]{0.0f, 0.36f, 0.6f}, new int[]{Color.parseColor("#610000"), Color.parseColor("#280202"), Color.parseColor("#000000")}));
        goa.n(new b58(this, 4), ((n9) C()).q);
        goa.n(new b58(this, 5), ((n9) C()).u);
        goa.n(new Function0() { // from class: com.newleaf.app.android.victor.profile.preference.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = PreferencesActivity.H;
                a.e("reset", "choose_favorite_style", null, null, 12);
                c cVar = (c) this.a.D();
                if (!cVar.m && !cVar.n) {
                    cVar.n = true;
                    cVar.h("/api/ms/contentPreference/reset", new t58(cVar, 3), new PreferencesViewModel$resetPreferenceData$2(cVar, null));
                }
                return Unit.a;
            }
        }, ((n9) C()).t);
        ((n9) C()).r.setAsyncBackground(true);
        ((n9) C()).r.setOnClickRefresh(new b58(this, 1));
        Lazy lazy = this.F;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = (ObservableListMultiTypeAdapter) lazy.getValue();
        observableListMultiTypeAdapter.register(i58.class, (ItemViewDelegate) new d58(null, 0, R.layout.item_preference_header));
        observableListMultiTypeAdapter.register(s58.class, (ItemViewDelegate) new w48(this, 0, R.layout.item_preference_title));
        observableListMultiTypeAdapter.register(r58.class, (ItemViewDelegate) new v48(this, new PreferencesActivity$initRecyclerView$1$1(D())));
        RecyclerView recyclerView = ((n9) C()).s;
        recyclerView.setItemAnimator(null);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        gridLayoutManager.g = (f58) this.G.getValue();
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter((ObservableListMultiTypeAdapter) lazy.getValue());
        lb0.Y(recyclerView, new l53((ObservableListMultiTypeAdapter) lazy.getValue()));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 1;
        ((c) D()).f2278h.observe(this, new va3(22, new Function1(this) { // from class: c58
            public final /* synthetic */ PreferencesActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3;
                int i4 = i2;
                PreferencesActivity preferencesActivity = this.b;
                switch (i4) {
                    case 0:
                        Lazy lazy = preferencesActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i5 = PreferencesActivity.H;
                        i3 = uIStatus != null ? e58.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i3 == 4) {
                            ((xw5) lazy.getValue()).dismiss();
                            rea.g(R.string.network_exception_des);
                        } else if (i3 == 5) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i3 != 6) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i6 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            i3 = uIStatus2 != null ? e58.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                            if (i3 == 1) {
                                ((n9) preferencesActivity.C()).r.k();
                            } else if (i3 == 2) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else if (i3 == 3) {
                                ((n9) preferencesActivity.C()).r.h();
                            } else if (i3 != 4) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else {
                                rea.g(R.string.network_exception_des);
                                ((n9) preferencesActivity.C()).r.i();
                            }
                        }
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        int i7 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            AppCompatTextView appCompatTextView = ((n9) preferencesActivity.C()).u;
                            bool.getClass();
                            appCompatTextView.setEnabled(bool.booleanValue());
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i8 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            ((n9) preferencesActivity.C()).t.setVisibility(bool2.booleanValue() ? 0 : 8);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 2;
        ((c) D()).j.observe(this, new va3(22, new Function1(this) { // from class: c58
            public final /* synthetic */ PreferencesActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4;
                int i5 = i3;
                PreferencesActivity preferencesActivity = this.b;
                switch (i5) {
                    case 0:
                        Lazy lazy = preferencesActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i6 = PreferencesActivity.H;
                        i4 = uIStatus != null ? e58.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i4 == 4) {
                            ((xw5) lazy.getValue()).dismiss();
                            rea.g(R.string.network_exception_des);
                        } else if (i4 == 5) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i4 != 6) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i7 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            i4 = uIStatus2 != null ? e58.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                            if (i4 == 1) {
                                ((n9) preferencesActivity.C()).r.k();
                            } else if (i4 == 2) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else if (i4 == 3) {
                                ((n9) preferencesActivity.C()).r.h();
                            } else if (i4 != 4) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else {
                                rea.g(R.string.network_exception_des);
                                ((n9) preferencesActivity.C()).r.i();
                            }
                        }
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        int i8 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            AppCompatTextView appCompatTextView = ((n9) preferencesActivity.C()).u;
                            bool.getClass();
                            appCompatTextView.setEnabled(bool.booleanValue());
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i9 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            ((n9) preferencesActivity.C()).t.setVisibility(bool2.booleanValue() ? 0 : 8);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 3;
        ((c) D()).k.observe(this, new va3(22, new Function1(this) { // from class: c58
            public final /* synthetic */ PreferencesActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5;
                int i6 = i4;
                PreferencesActivity preferencesActivity = this.b;
                switch (i6) {
                    case 0:
                        Lazy lazy = preferencesActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i7 = PreferencesActivity.H;
                        i5 = uIStatus != null ? e58.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i5 == 4) {
                            ((xw5) lazy.getValue()).dismiss();
                            rea.g(R.string.network_exception_des);
                        } else if (i5 == 5) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i5 != 6) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i8 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            i5 = uIStatus2 != null ? e58.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                            if (i5 == 1) {
                                ((n9) preferencesActivity.C()).r.k();
                            } else if (i5 == 2) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else if (i5 == 3) {
                                ((n9) preferencesActivity.C()).r.h();
                            } else if (i5 != 4) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else {
                                rea.g(R.string.network_exception_des);
                                ((n9) preferencesActivity.C()).r.i();
                            }
                        }
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        int i9 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            AppCompatTextView appCompatTextView = ((n9) preferencesActivity.C()).u;
                            bool.getClass();
                            appCompatTextView.setEnabled(bool.booleanValue());
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i10 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            ((n9) preferencesActivity.C()).t.setVisibility(bool2.booleanValue() ? 0 : 8);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
        ((c) D()).l.observe(this, new va3(22, new gd7(17)));
        final int i5 = 0;
        ((c) D()).f2279i.observe(this, new va3(22, new Function1(this) { // from class: c58
            public final /* synthetic */ PreferencesActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6;
                int i7 = i5;
                PreferencesActivity preferencesActivity = this.b;
                switch (i7) {
                    case 0:
                        Lazy lazy = preferencesActivity.E;
                        UIStatus uIStatus = (UIStatus) obj;
                        int i8 = PreferencesActivity.H;
                        i6 = uIStatus != null ? e58.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                        if (i6 == 4) {
                            ((xw5) lazy.getValue()).dismiss();
                            rea.g(R.string.network_exception_des);
                        } else if (i6 == 5) {
                            ((xw5) lazy.getValue()).show();
                        } else if (i6 != 6) {
                            ((xw5) lazy.getValue()).dismiss();
                        } else {
                            ((xw5) lazy.getValue()).dismiss();
                        }
                        break;
                    case 1:
                        UIStatus uIStatus2 = (UIStatus) obj;
                        int i9 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            i6 = uIStatus2 != null ? e58.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                            if (i6 == 1) {
                                ((n9) preferencesActivity.C()).r.k();
                            } else if (i6 == 2) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else if (i6 == 3) {
                                ((n9) preferencesActivity.C()).r.h();
                            } else if (i6 != 4) {
                                ((n9) preferencesActivity.C()).r.f();
                            } else {
                                rea.g(R.string.network_exception_des);
                                ((n9) preferencesActivity.C()).r.i();
                            }
                        }
                        break;
                    case 2:
                        Boolean bool = (Boolean) obj;
                        int i10 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            AppCompatTextView appCompatTextView = ((n9) preferencesActivity.C()).u;
                            bool.getClass();
                            appCompatTextView.setEnabled(bool.booleanValue());
                        }
                        break;
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i11 = PreferencesActivity.H;
                        if (preferencesActivity.C != null) {
                            ((n9) preferencesActivity.C()).t.setVisibility(bool2.booleanValue() ? 0 : 8);
                        }
                        break;
                }
                return Unit.a;
            }
        }));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((c) D()).g("main_scene", "choose_favorite_style");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "choose_favorite_style", this.D, null, false, null, null, 120);
        lt8.a.s1("choose_favorite_style");
    }
}
