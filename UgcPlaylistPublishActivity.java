package com.newleaf.app.android.victor.profile.ugcPlayList;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import defpackage.h6;
import defpackage.r04;
import defpackage.sd0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/UgcPlaylistPublishActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lh6;", "Lcom/newleaf/app/android/victor/profile/ugcPlayList/a;", "<init>", "()V", "k53", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UgcPlaylistPublishActivity extends BaseVMActivity<h6, a> {
    public static final /* synthetic */ int E = 0;

    public UgcPlaylistPublishActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_ugc_playlist_publish;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Intent intent = getIntent();
        if ((intent != null ? intent.getIntExtra("extra_mode", 0) : 0) != 1) {
            ((a) D()).g = 0;
            return;
        }
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra("extra_playlist_id") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((a) D()).k(stringExtra);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        if (getSupportFragmentManager().C(R.id.fragment_container) == null) {
            Fragment ugcPlaylistEditFragment = ((a) D()).g == 1 ? new UgcPlaylistEditFragment() : new UgcSelectSeriesFragment();
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            aVar.d(R.id.fragment_container, ugcPlaylistEditFragment, null);
            aVar.f(true);
        }
        getOnBackPressedDispatcher().a(this, new sd0(this, 11));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    public final void K() {
        w supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.d.size() + (supportFragmentManager.f238h != null ? 1 : 0) <= 0) {
            finish();
            return;
        }
        w supportFragmentManager2 = getSupportFragmentManager();
        supportFragmentManager2.getClass();
        supportFragmentManager2.x(new r04(supportFragmentManager2, -1, 0), false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
