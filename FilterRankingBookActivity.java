package com.newleaf.app.android.victor.hall.ranking;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.an3;
import defpackage.cd1;
import defpackage.f0;
import defpackage.f6c;
import defpackage.goa;
import defpackage.jx1;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.pq1;
import defpackage.qo2;
import defpackage.tx1;
import defpackage.u8b;
import defpackage.ux1;
import defpackage.w69;
import defpackage.wx1;
import defpackage.ya;
import defpackage.ym3;
import defpackage.z7;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/ranking/FilterRankingBookActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lz7;", "Lcom/newleaf/app/android/victor/hall/ranking/b;", "<init>", "()V", "p57", "eb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FilterRankingBookActivity extends BaseVMActivity<z7, b> {
    public static final /* synthetic */ int G = 0;
    public Triple E;
    public boolean F;

    public FilterRankingBookActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_filter_ranking_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Integer intOrNull;
        b bVar = (b) D();
        String str = this.D;
        str.getClass();
        bVar.x = str;
        Intent intent = getIntent();
        if (intent != null) {
            b bVar2 = (b) D();
            String stringExtra = intent.getStringExtra("hall_show_session_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            bVar2.v = stringExtra;
            int iIntValue = 0;
            intent.getIntExtra("rule_style", 0);
            ((b) D()).n = intent.getIntExtra("shelf_id", 0);
            ((b) D()).p = intent.getIntExtra("see_all_jump_mode", 0);
            ((b) D()).o = intent.getIntExtra("shelf_id_position", 0);
            ((b) D()).q = intent.getIntExtra("channel_id", 0);
            ((b) D()).u = intent.getIntExtra("ranking_rule", 87);
            ((b) D()).s = intent.getIntExtra("ranking_period", -1);
            b bVar3 = (b) D();
            String stringExtra2 = intent.getStringExtra("rank_id");
            if (stringExtra2 != null && (intOrNull = StringsKt.toIntOrNull(stringExtra2)) != null) {
                iIntValue = intOrNull.intValue();
            }
            bVar3.w = iIntValue;
        }
        b bVar4 = (b) D();
        bVar4.j.setValue(UIStatus.STATE_SHOW_LOADING);
        bVar4.h("api/ms/hall/getLeaderboardPageV4", new kp2(bVar4, 23), new FilterRankingBookViewModel$getFirstNetData$2(bVar4, null));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        goa.n(new jx1(this, 17), ((z7) C()).B.q);
        ImageView imageView = ((z7) C()).B.r;
        imageView.getClass();
        imageView.setVisibility(8);
        ((z7) C()).B.w.setAlpha(0.0f);
        View view = ((z7) C()).B.d;
        ColorDrawable colorDrawable = new ColorDrawable(pq1.getColor(this, R.color.rs_fills_backgrounds_bg_1));
        final int i2 = 0;
        colorDrawable.setAlpha(0);
        view.setBackground(colorDrawable);
        ((z7) C()).q.setBackground(new wx1(kotlin.collections.a.b(new ux1(cd1.i(new tx1(0, 0.0f), new tx1(pq1.getColor(this, R.color.rs_fills_backgrounds_bg_1), 0.7f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), 0.0f, null, null, 0.0f, 62));
        ((z7) C()).r.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: zm3
            public final /* synthetic */ FilterRankingBookActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                int i11 = i2;
                FilterRankingBookActivity filterRankingBookActivity = this.b;
                switch (i11) {
                    case 0:
                        int i12 = FilterRankingBookActivity.G;
                        if (i5 - i3 != i9 - i7 || i6 - i4 != i10 - i8) {
                            filterRankingBookActivity.K(false);
                        }
                        break;
                    case 1:
                        int i13 = FilterRankingBookActivity.G;
                        if (i5 - i3 != i9 - i7 || i6 - i4 != i10 - i8) {
                            filterRankingBookActivity.M();
                            filterRankingBookActivity.N();
                        }
                        break;
                    case 2:
                        int i14 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                    default:
                        int i15 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                }
            }
        });
        final int i3 = 1;
        ((z7) C()).x.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: zm3
            public final /* synthetic */ FilterRankingBookActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                int i12 = i3;
                FilterRankingBookActivity filterRankingBookActivity = this.b;
                switch (i12) {
                    case 0:
                        int i13 = FilterRankingBookActivity.G;
                        if (i6 - i4 != i10 - i8 || i7 - i5 != i11 - i9) {
                            filterRankingBookActivity.K(false);
                        }
                        break;
                    case 1:
                        int i14 = FilterRankingBookActivity.G;
                        if (i6 - i4 != i10 - i8 || i7 - i5 != i11 - i9) {
                            filterRankingBookActivity.M();
                            filterRankingBookActivity.N();
                        }
                        break;
                    case 2:
                        int i15 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                    default:
                        int i16 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                }
            }
        });
        final int i4 = 2;
        ((z7) C()).u.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: zm3
            public final /* synthetic */ FilterRankingBookActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                int i13 = i4;
                FilterRankingBookActivity filterRankingBookActivity = this.b;
                switch (i13) {
                    case 0:
                        int i14 = FilterRankingBookActivity.G;
                        if (i7 - i5 != i11 - i9 || i8 - i6 != i12 - i10) {
                            filterRankingBookActivity.K(false);
                        }
                        break;
                    case 1:
                        int i15 = FilterRankingBookActivity.G;
                        if (i7 - i5 != i11 - i9 || i8 - i6 != i12 - i10) {
                            filterRankingBookActivity.M();
                            filterRankingBookActivity.N();
                        }
                        break;
                    case 2:
                        int i16 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                    default:
                        int i17 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                }
            }
        });
        final int i5 = 3;
        ((z7) C()).B.d.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: zm3
            public final /* synthetic */ FilterRankingBookActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                int i14 = i5;
                FilterRankingBookActivity filterRankingBookActivity = this.b;
                switch (i14) {
                    case 0:
                        int i15 = FilterRankingBookActivity.G;
                        if (i8 - i6 != i12 - i10 || i9 - i7 != i13 - i11) {
                            filterRankingBookActivity.K(false);
                        }
                        break;
                    case 1:
                        int i16 = FilterRankingBookActivity.G;
                        if (i8 - i6 != i12 - i10 || i9 - i7 != i13 - i11) {
                            filterRankingBookActivity.M();
                            filterRankingBookActivity.N();
                        }
                        break;
                    case 2:
                        int i17 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                    default:
                        int i18 = FilterRankingBookActivity.G;
                        filterRankingBookActivity.N();
                        break;
                }
            }
        });
        FrameLayout frameLayout = ((z7) C()).x;
        frameLayout.getClass();
        if (!frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
            frameLayout.addOnLayoutChangeListener(new an3(this, 0));
        } else {
            M();
            N();
        }
        new w69(this, new ym3(this, i5));
        ((z7) C()).A.setSnapOnTabClick(true);
        ((z7) C()).E.setSaveEnabled(false);
        ((z7) C()).w.setOnClickRefresh(new Function0() { // from class: com.newleaf.app.android.victor.hall.ranking.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = FilterRankingBookActivity.G;
                b bVar = (b) this.a.D();
                bVar.j.setValue(UIStatus.STATE_SHOW_LOADING);
                bVar.h("api/ms/hall/getLeaderboardPageV4", new kp2(bVar, 23), new FilterRankingBookViewModel$getFirstNetData$2(bVar, null));
                return Unit.a;
            }
        });
        ((z7) C()).y.setCanIntercept(new ya(this, 10));
        ((z7) C()).y.setOnScroll(new ym3(this, i4));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((b) D()).l.observe(this, new f0(26, new ym3(this, 0)));
    }

    public final void K(boolean z) {
        RankingPageResponse rankingPageResponse;
        if (isDestroyed() || isFinishing() || (rankingPageResponse = (RankingPageResponse) ((b) D()).l.getValue()) == null) {
            return;
        }
        int width = ((z7) C()).r.getWidth();
        int height = ((z7) C()).r.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        Triple triple = new Triple(rankingPageResponse.getBack_img(), Integer.valueOf(width), Integer.valueOf(height));
        if (z || !Intrinsics.b(this.E, triple)) {
            this.E = triple;
            f6c.A(((z7) C()).r, rankingPageResponse.getBack_img(), Integer.valueOf(R.drawable.bg_transparent), null, null, new Pair(Integer.valueOf(width), Integer.valueOf(height)), false, null, 8120);
        }
    }

    public final int L() {
        XSlidingTabLayout2 xSlidingTabLayout2 = ((z7) C()).A;
        xSlidingTabLayout2.getClass();
        int top = (((z7) C()).u.getTop() - ((z7) C()).B.d.getHeight()) - (xSlidingTabLayout2.getVisibility() == 0 ? goa.e(8.0f) : 0);
        if (top < 1) {
            return 1;
        }
        return top;
    }

    public final void M() {
        boolean z = ((z7) C()).v.getLayoutDirection() == 1;
        ((z7) C()).t.setScaleX(z ? -1.0f : 1.0f);
        ((z7) C()).s.setScaleX(z ? 1.0f : -1.0f);
        if (((z7) C()).x.getWidth() <= 0) {
            return;
        }
        ImageView imageView = ((z7) C()).r;
        imageView.getClass();
        int iE = goa.e(320.0f);
        if (imageView.getLayoutParams().height != iE) {
            u8b.a(imageView, Integer.valueOf(imageView.getLayoutParams().width), Integer.valueOf(iE));
        }
        View view = ((z7) C()).q;
        view.getClass();
        int iE2 = goa.e(130.0f);
        if (view.getLayoutParams().height != iE2) {
            u8b.a(view, Integer.valueOf(view.getLayoutParams().width), Integer.valueOf(iE2));
        }
    }

    public final void N() {
        if (this.F) {
            return;
        }
        this.F = true;
        ((z7) C()).x.post(new qo2(this, 24));
    }

    public final void O(float f) {
        float f2 = 1.0f - f;
        ((z7) C()).C.setAlpha(f2);
        ((z7) C()).v.setAlpha(f2);
        ((z7) C()).B.d.getBackground().setAlpha((int) (255.0f * f));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((b) D()).g("main_scene", "rank");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "rank", this.D, Integer.valueOf(((b) D()).p == 5 ? ((b) D()).l() : ((b) D()).n), false, ((b) D()).p == 4 ? 1 : null, com.newleaf.app.android.victor.fcm.b.d, 16);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("rank");
    }
}
