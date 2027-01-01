package com.newleaf.app.android.victor.hall.plantgrass;

import android.content.Intent;
import android.content.res.ColorStateList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity$observe$lambda$4$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity$observe$lambda$5$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity$observe$lambda$6$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity$observe$lambda$7$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.hall.plantgrass.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.gd7;
import defpackage.goa;
import defpackage.ir7;
import defpackage.jc7;
import defpackage.jg8;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.kr7;
import defpackage.l9;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.nu4;
import defpackage.ob;
import defpackage.pq1;
import defpackage.qd2;
import defpackage.va3;
import defpackage.xw5;
import defpackage.zo6;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/plantgrass/PlantGrassSeriesDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ll9;", "Lcom/newleaf/app/android/victor/hall/plantgrass/b;", "<init>", "()V", "ol4", "qd2", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlantGrassSeriesDetailActivity extends BaseVMActivity<l9, b> {
    public static final /* synthetic */ int G = 0;
    public xw5 E;
    public final Lazy F;

    public PlantGrassSeriesDetailActivity() {
        super(0);
        this.F = kotlin.a.b(new a(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_plant_grass_series_detail;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        b bVar = (b) D();
        Intent intent = getIntent();
        intent.getClass();
        String stringExtra = intent.getStringExtra("extra_playlist_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        bVar.m = stringExtra;
        bVar.n = intent.getIntExtra("extra_hall_id", 0);
        bVar.j();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        nu4.c(((l9) C()).s, ColorStateList.valueOf(pq1.getColor(this, R.color.rs_texticon_default_disabled)));
        ((l9) C()).s.setScaleX(ji1.x() ? -1.0f : 1.0f);
        goa.n(new ir7(this, 0), ((l9) C()).q);
        int i2 = 2;
        goa.n(new ir7(this, i2), ((l9) C()).s);
        goa.n(new a(this, i2), ((l9) C()).r);
        RecyclerView recyclerView = ((l9) C()).u;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        Lazy lazy = this.F;
        recyclerView.setAdapter((ObservableListMultiTypeAdapter) lazy.getValue());
        lb0.Y(recyclerView, new qd2((ObservableListMultiTypeAdapter) lazy.getValue()));
        recyclerView.addOnScrollListener(new ob(this, 26));
        recyclerView.post(new zo6(this, 22));
        LoadFailView loadFailView = ((l9) C()).t;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyErrorMsg(getString(R.string.common_no_data));
        loadFailView.setOnClickRefresh(new ir7(this, 3));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 2;
        ((b) D()).f2060i.observe(this, new va3(17, new kr7(this, i2)));
        final int i3 = 3;
        ((b) D()).k.observe(this, new va3(17, new gd7(i3)));
        ((b) D()).j.observe(this, new va3(17, new kr7(this, i3)));
        ((b) D()).l.observe(this, new va3(17, new kr7(this, 4)));
        LiveEventBus.get(EventBusConfigKt.EVENT_REPORT_SUCCESS, String.class).observe(this, new jc7(this) { // from class: jr7
            public final /* synthetic */ PlantGrassSeriesDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        int i5 = PlantGrassSeriesDetailActivity.G;
                        String string = StringsKt.x0(str != null ? str : "").toString();
                        if (string.length() > 0 && string.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$5$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                            break;
                        }
                        break;
                    case 1:
                        int i6 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$6$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity, (String) obj), 3);
                        break;
                    case 2:
                        int i7 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$7$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        break;
                    default:
                        String str2 = (String) obj;
                        int i8 = PlantGrassSeriesDetailActivity.G;
                        String string2 = StringsKt.x0(str2 != null ? str2 : "").toString();
                        if (string2.length() != 0 && string2.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$4$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        }
                        break;
                }
            }
        });
        final int i4 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new jc7(this) { // from class: jr7
            public final /* synthetic */ PlantGrassSeriesDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
                switch (i5) {
                    case 0:
                        String str = (String) obj;
                        int i6 = PlantGrassSeriesDetailActivity.G;
                        String string = StringsKt.x0(str != null ? str : "").toString();
                        if (string.length() > 0 && string.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$5$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                            break;
                        }
                        break;
                    case 1:
                        int i7 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$6$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity, (String) obj), 3);
                        break;
                    case 2:
                        int i8 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$7$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        break;
                    default:
                        String str2 = (String) obj;
                        int i9 = PlantGrassSeriesDetailActivity.G;
                        String string2 = StringsKt.x0(str2 != null ? str2 : "").toString();
                        if (string2.length() != 0 && string2.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$4$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        }
                        break;
                }
            }
        });
        final int i5 = 1;
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: jr7
            public final /* synthetic */ PlantGrassSeriesDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        int i7 = PlantGrassSeriesDetailActivity.G;
                        String string = StringsKt.x0(str != null ? str : "").toString();
                        if (string.length() > 0 && string.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$5$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                            break;
                        }
                        break;
                    case 1:
                        int i8 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$6$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity, (String) obj), 3);
                        break;
                    case 2:
                        int i9 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$7$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        break;
                    default:
                        String str2 = (String) obj;
                        int i10 = PlantGrassSeriesDetailActivity.G;
                        String string2 = StringsKt.x0(str2 != null ? str2 : "").toString();
                        if (string2.length() != 0 && string2.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$4$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        }
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new jc7(this) { // from class: jr7
            public final /* synthetic */ PlantGrassSeriesDetailActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i2;
                PlantGrassSeriesDetailActivity plantGrassSeriesDetailActivity = this.b;
                switch (i6) {
                    case 0:
                        String str = (String) obj;
                        int i7 = PlantGrassSeriesDetailActivity.G;
                        String string = StringsKt.x0(str != null ? str : "").toString();
                        if (string.length() > 0 && string.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$5$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                            break;
                        }
                        break;
                    case 1:
                        int i8 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$6$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity, (String) obj), 3);
                        break;
                    case 2:
                        int i9 = PlantGrassSeriesDetailActivity.G;
                        ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$7$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        break;
                    default:
                        String str2 = (String) obj;
                        int i10 = PlantGrassSeriesDetailActivity.G;
                        String string2 = StringsKt.x0(str2 != null ? str2 : "").toString();
                        if (string2.length() != 0 && string2.equals(StringsKt.x0(((b) plantGrassSeriesDetailActivity.D()).m).toString())) {
                            ki1.C(androidx.lifecycle.b.a(plantGrassSeriesDetailActivity), null, null, new PlantGrassSeriesDetailActivity$observe$lambda$4$$inlined$withOnResumed$1(plantGrassSeriesDetailActivity, null, plantGrassSeriesDetailActivity), 3);
                        }
                        break;
                }
            }
        });
        ((b) D()).f2059h.observe(this, new va3(17, new kr7(this, i4)));
    }

    public final void K(boolean z) {
        ki1.C(androidx.lifecycle.b.a(this), null, null, new PlantGrassSeriesDetailActivity$updateLoadingDialog$$inlined$withOnResumedTryCatch$1(this, null, z, this), 3);
    }

    public final void L() {
        int height = ((l9) C()).x.getHeight();
        if (height <= 0) {
            return;
        }
        float fC = jg8.c(((l9) C()).u.computeVerticalScrollOffset() / height, 0.0f, 1.0f);
        if (((l9) C()).x.getAlpha() != fC) {
            ((l9) C()).x.setAlpha(fC);
        }
        if (((l9) C()).w.getAlpha() == fC) {
            return;
        }
        ((l9) C()).w.setAlpha(fC);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        xw5 xw5Var = this.E;
        if (xw5Var != null) {
            xw5Var.dismiss();
        }
        this.E = null;
        super.onDestroy();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((b) D()).g("main_scene", "watch_list_detail");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        b bVar = (b) D();
        c cVar = lt8.a;
        bVar.k("show", cVar.a);
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "watch_list_detail", this.D, 50020, false, null, com.newleaf.app.android.victor.fcm.b.d, 48);
        com.newleaf.app.android.victor.fcm.b.d = null;
        cVar.s1("watch_list_detail");
    }
}
