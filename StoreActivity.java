package com.newleaf.app.android.victor.profile.store;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.fcm.b;
import defpackage.h6;
import defpackage.lt8;
import defpackage.zx9;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StoreActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lh6;", "Lzx9;", "<init>", "()V", "ql4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StoreActivity extends BaseVMActivity<h6, zx9> {
    public static final /* synthetic */ int E = 0;

    public StoreActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_store;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        zx9 zx9Var = (zx9) D();
        Intent intent = getIntent();
        if (intent != null && Intrinsics.b(intent.getStringExtra("push_flag"), "comeback_package")) {
            zx9Var.h(null, null, new StoreViewModel$checkComebackPopToast$1(null));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String stringExtra;
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("orderSrc")) == null) {
            stringExtra = "main_scene_shop";
        }
        Intent intent2 = getIntent();
        Serializable serializableExtra = intent2 != null ? intent2.getSerializableExtra("episodeEntity") : null;
        EnterStoreBookData enterStoreBookData = serializableExtra instanceof EnterStoreBookData ? (EnterStoreBookData) serializableExtra : null;
        Intent intent3 = getIntent();
        int intExtra = intent3 != null ? intent3.getIntExtra("requestCode", 0) : 0;
        StoreOldFragment storeOldFragment = new StoreOldFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("requestCode", intExtra);
        bundle.putString("_pre_page_name", this.D);
        bundle.putString("orderSrc", stringExtra);
        bundle.putSerializable("episodeEntity", enterStoreBookData);
        Intent intent4 = getIntent();
        bundle.putInt("unlockFlow", intent4 != null ? intent4.getIntExtra("unlockFlow", 1) : 1);
        Intent intent5 = getIntent();
        bundle.putString("playTraceId", intent5 != null ? intent5.getStringExtra("playTraceId") : null);
        Intent intent6 = getIntent();
        bundle.putString("preFrom", intent6 != null ? intent6.getStringExtra("preFrom") : null);
        Intent intent7 = getIntent();
        bundle.putString("click_clip_id", intent7 != null ? intent7.getStringExtra("click_clip_id") : null);
        Intent intent8 = getIntent();
        bundle.putString("clip_id", intent8 != null ? intent8.getStringExtra("clip_id") : null);
        Intent intent9 = getIntent();
        bundle.putString("report_info", intent9 != null ? intent9.getStringExtra("report_info") : null);
        Intent intent10 = getIntent();
        bundle.putInt("pay_mode", intent10 != null ? intent10.getIntExtra("pay_mode", -1) : -1);
        Intent intent11 = getIntent();
        bundle.putString("appEntry", intent11 != null ? intent11.getStringExtra("appEntry") : null);
        storeOldFragment.setArguments(bundle);
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.d(R.id.fl_container, storeOldFragment, null);
        aVar.g();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return zx9.class;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        List listF = getSupportFragmentManager().c.f();
        listF.getClass();
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(i2, i3, intent);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((zx9) D()).g("main_scene", "store");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "store", this.D, null, false, null, b.d, 56);
        b.d = null;
        lt8.a.s1("store");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
