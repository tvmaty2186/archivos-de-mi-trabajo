package com.newleaf.app.android.victor.profile.myprops;

import android.content.Intent;
import androidx.viewpager2.widget.ViewPager2;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.fcm.b;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.cd1;
import defpackage.cu6;
import defpackage.dv9;
import defpackage.e15;
import defpackage.goa;
import defpackage.l25;
import defpackage.lt8;
import defpackage.o8;
import defpackage.zi6;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/MyPropsManageActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lo8;", "Lcu6;", "<init>", "()V", "p57", "zi6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPropsManageActivity extends BaseVMActivity<o8, cu6> {
    public static final /* synthetic */ int E = 0;

    public MyPropsManageActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_my_props_manage_layout;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        o8 o8Var = (o8) C();
        o8Var.q.setOnClickListener(new e15(this, 9));
        goa.n(new l25(this, 7), o8Var.t);
        ArrayList arrayListE = cd1.e(getString(R.string.coupons), getString(R.string.redemption));
        XSlidingTabLayout2 xSlidingTabLayout2 = o8Var.r;
        xSlidingTabLayout2.setSnapOnTabClick(true);
        ViewPager2 viewPager2 = o8Var.v;
        xSlidingTabLayout2.g(viewPager2, null, new zi6(this, arrayListE.size(), 1));
        xSlidingTabLayout2.f(0, arrayListE);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("switch_channel") : null;
        boolean zB = Intrinsics.b(stringExtra, "coupons");
        if (viewPager2.getCurrentItem() != zB) {
            viewPager2.d(zB ? 1 : 0, false);
        }
        dv9.v("switchChannel:", stringExtra, "MyPropsManageActivity");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return cu6.class;
    }

    @Override // android.app.Activity
    public final void finish() {
        setResult(AppConstants.COUPONS_ACTIVITY_RESULT_CODE);
        super.finish();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((cu6) D()).g("main_scene", "props_management");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        a.f(D(), "main_scene", "props_management", this.D, null, false, null, b.d, 56);
        b.d = null;
        lt8.a.s1("props_management");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
