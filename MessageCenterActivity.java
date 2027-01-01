package com.newleaf.app.android.victor.profile.message;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.flyco.tablayout.widget.MsgView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import defpackage.cd1;
import defpackage.e15;
import defpackage.goa;
import defpackage.lt8;
import defpackage.m8;
import defpackage.nd4;
import defpackage.pq1;
import defpackage.zi6;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/message/MessageCenterActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lm8;", "<init>", "()V", "zi6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageCenterActivity extends BaseActivity<m8> {
    public static final /* synthetic */ int F = 0;
    public boolean E;

    public MessageCenterActivity() {
        super(true);
        this.E = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_message_center_layout;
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
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        Intent intent = getIntent();
        int i2 = 0;
        int intExtra = intent != null ? intent.getIntExtra("system_msg_count", 0) : 0;
        m8 m8Var = (m8) B();
        XSlidingTabLayout2 xSlidingTabLayout2 = m8Var.s;
        ViewPager2 viewPager2 = m8Var.t;
        m8Var.q.setOnClickListener(new e15(this, 6));
        View childAt = viewPager2.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
        }
        ArrayList arrayListE = cd1.e(getString(R.string.msg_new_drama_tab), getString(R.string.msg_system_tab));
        xSlidingTabLayout2.setSnapOnTabClick(true);
        xSlidingTabLayout2.g(viewPager2, null, new zi6(this, arrayListE.size(), i2));
        xSlidingTabLayout2.f(0, arrayListE);
        xSlidingTabLayout2.setOnPageSelectedAction(new nd4(this, 23));
        Intent intent2 = getIntent();
        boolean zB = Intrinsics.b(intent2 != null ? intent2.getStringExtra("switch_channel") : null, "system");
        if (viewPager2.getCurrentItem() != zB) {
            viewPager2.d(zB ? 1 : 0, false);
        }
        if (intExtra > 0) {
            ((m8) B()).s.h(1);
            XSlidingTabLayout2 xSlidingTabLayout3 = ((m8) B()).s;
            int i3 = xSlidingTabLayout3.tabCount;
            View viewFindViewById = xSlidingTabLayout3.d.getChildAt(1 >= i3 ? i3 - 1 : 1).findViewById(R.id.rtv_msg_tip);
            viewFindViewById.getClass();
            MsgView msgView = (MsgView) viewFindViewById;
            msgView.setBackgroundColor(pq1.getColor(this, R.color.red_red_5));
            ViewGroup.LayoutParams layoutParams = msgView.getLayoutParams();
            layoutParams.width = goa.e(8.0f);
            layoutParams.height = goa.e(8.0f);
            msgView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G("internal_message_center");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVar = lt8.a;
        cVar.a0("main_scene", "internal_message_center", 0, this.E ? this.D : "", "", null, null);
        cVar.s1("internal_message_center");
        this.E = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
    }
}
