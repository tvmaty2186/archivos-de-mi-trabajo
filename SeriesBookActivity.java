package com.newleaf.app.android.victor.hall.series;

import android.content.Intent;
import android.widget.ImageView;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import defpackage.ck6;
import defpackage.goa;
import defpackage.la;
import defpackage.u58;
import defpackage.y02;
import defpackage.yc9;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/series/SeriesBookActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lla;", "Lyc9;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesBookActivity extends BaseActivity<la> implements yc9 {
    public static final /* synthetic */ int E = 0;

    public SeriesBookActivity() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_series_book;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("_pre_page_name")) == null) {
            stringExtra = "discover";
        }
        String str = stringExtra;
        ((la) B()).q.w.setText("");
        ((la) B()).q.w.setTextSize(16.0f);
        goa.n(new u58(this, 20), ((la) B()).q.q);
        ImageView imageView = ((la) B()).q.r;
        imageView.getClass();
        imageView.setVisibility(8);
        if (getSupportFragmentManager().C(R.id.fragment_container) == null) {
            w supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.a aVarG = y02.g(supportFragmentManager, supportFragmentManager);
            Intent intent2 = getIntent();
            int intExtra = intent2 != null ? intent2.getIntExtra("shelf_id", 0) : 0;
            Intent intent3 = getIntent();
            int intExtra2 = intent3 != null ? intent3.getIntExtra("shelf_id_position", 0) : 0;
            Intent intent4 = getIntent();
            int intExtra3 = intent4 != null ? intent4.getIntExtra("channel_id", -1) : -1;
            Intent intent5 = getIntent();
            if (intent5 == null || (stringExtra2 = intent5.getStringExtra("book_id")) == null) {
                stringExtra2 = "";
            }
            Intent intent6 = getIntent();
            aVarG.d(R.id.fragment_container, ck6.p(str, intExtra, intExtra2, intExtra3, null, stringExtra2, (intent6 == null || (stringExtra3 = intent6.getStringExtra("series_id")) == null) ? "" : stringExtra3, 1, null, 0, 0, 3856), null);
            aVarG.f(true);
        }
    }

    @Override // defpackage.yc9
    public final void g(String str) {
        String string = StringsKt.x0(str).toString();
        if (string.length() > 0) {
            ((la) B()).q.w.setText(string);
        } else {
            ((la) B()).q.w.setText(getString(R.string.series_book_title));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
