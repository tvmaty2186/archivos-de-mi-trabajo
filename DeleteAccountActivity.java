package com.newleaf.app.android.victor.profile.setting.deleteaccount;

import android.content.Intent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.bean.DeleteAccoutInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.AffirmDeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountInfo;
import defpackage.fb;
import defpackage.goa;
import defpackage.id2;
import defpackage.ie2;
import defpackage.j7;
import defpackage.kg;
import defpackage.lt8;
import defpackage.rd0;
import defpackage.rl9;
import defpackage.uw4;
import defpackage.xa;
import defpackage.z69;
import defpackage.zo0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/DeleteAccountActivity;", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/BaseDeleteAccountActivity;", "Lj7;", "Lie2;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteAccountActivity extends BaseDeleteAccountActivity<j7, ie2> {
    public static final /* synthetic */ int H = 0;

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 8;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_delete_account_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        b.k("show", "delete_check", null);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        List<String> arrayList;
        j7 j7Var = (j7) C();
        RecyclerView recyclerView = j7Var.s;
        uw4 uw4Var = j7Var.t;
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(4);
        uw4Var.v.setText(getString(R.string.attention));
        uw4Var.q.setOnClickListener(new kg(this, 21));
        TextView textView = j7Var.u;
        textView.setEnabled(false);
        j7Var.r.setOnClickListener(new zo0(2, this, j7Var));
        goa.n(new a(this, 1), textView);
        DeleteAccoutInfo delete_account_switch = k.k.r().getDelete_account_switch();
        if (delete_account_switch == null || (arrayList = delete_account_switch.getContent()) == null) {
            arrayList = new ArrayList<>();
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(arrayList);
        observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) new id2(null, 4, R.layout.item_delete_account_des_layout));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new rl9(0, 0, 0, z69.a(16.0f)));
        ((rd0) ((ie2) D()).k.getValue()).start();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return ie2.class;
    }

    @Override // com.newleaf.app.android.victor.profile.setting.deleteaccount.BaseDeleteAccountActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        super.J();
        final int i2 = 0;
        ((ie2) D()).l.observe(this, new fb(16, new Function1(this) { // from class: hd2
            public final /* synthetic */ DeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                DeleteAccountActivity deleteAccountActivity = this.b;
                switch (i3) {
                    case 0:
                        DeleteAccountInfo deleteAccountInfo = (DeleteAccountInfo) obj;
                        int i4 = DeleteAccountActivity.H;
                        deleteAccountInfo.getClass();
                        Intent intent = new Intent(deleteAccountActivity, (Class<?>) AffirmDeleteAccountActivity.class);
                        intent.putExtra("_pre_page_name", "delete_check");
                        intent.putExtra("extra_account_info", deleteAccountInfo);
                        deleteAccountActivity.startActivity(intent);
                        break;
                    default:
                        Integer num = (Integer) obj;
                        int i5 = DeleteAccountActivity.H;
                        String string = deleteAccountActivity.getString(R.string.delete_account);
                        string.getClass();
                        if (num.intValue() > 0) {
                            string = string + "（" + num + "s）";
                        } else {
                            ((j7) deleteAccountActivity.C()).u.setEnabled(true);
                            ((j7) deleteAccountActivity.C()).u.setTextColor(ji1.g(R.color.color_white));
                        }
                        ((j7) deleteAccountActivity.C()).u.setText(string);
                        break;
                }
                return Unit.a;
            }
        }));
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_ACCOUNT_SUCCESS, Boolean.TYPE).observe(this, new xa(this, 8));
        final int i3 = 1;
        ((ie2) D()).g.observe(this, new fb(16, new Function1(this) { // from class: hd2
            public final /* synthetic */ DeleteAccountActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                DeleteAccountActivity deleteAccountActivity = this.b;
                switch (i4) {
                    case 0:
                        DeleteAccountInfo deleteAccountInfo = (DeleteAccountInfo) obj;
                        int i5 = DeleteAccountActivity.H;
                        deleteAccountInfo.getClass();
                        Intent intent = new Intent(deleteAccountActivity, (Class<?>) AffirmDeleteAccountActivity.class);
                        intent.putExtra("_pre_page_name", "delete_check");
                        intent.putExtra("extra_account_info", deleteAccountInfo);
                        deleteAccountActivity.startActivity(intent);
                        break;
                    default:
                        Integer num = (Integer) obj;
                        int i6 = DeleteAccountActivity.H;
                        String string = deleteAccountActivity.getString(R.string.delete_account);
                        string.getClass();
                        if (num.intValue() > 0) {
                            string = string + "（" + num + "s）";
                        } else {
                            ((j7) deleteAccountActivity.C()).u.setEnabled(true);
                            ((j7) deleteAccountActivity.C()).u.setTextColor(ji1.g(R.color.color_white));
                        }
                        ((j7) deleteAccountActivity.C()).u.setText(string);
                        break;
                }
                return Unit.a;
            }
        }));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((ie2) D()).g("main_scene", "delete_check");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "delete_check", this.D, null, false, null, null, 120);
        lt8.a.s1("delete_check");
    }
}
