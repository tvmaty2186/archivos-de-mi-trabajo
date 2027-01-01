package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsItem;
import com.newleaf.app.android.victor.view.SwitchButton;
import defpackage.d78;
import defpackage.p60;
import defpackage.sl4;
import defpackage.t97;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c78 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ PrivacySettingsDetailActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c78(PrivacySettingsDetailActivity privacySettingsDetailActivity) {
        super(privacySettingsDetailActivity, 0, R.layout.item_privacy_settings_detail);
        this.a = privacySettingsDetailActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, final PrivacySettingsItem privacySettingsItem) {
        holder.getClass();
        privacySettingsItem.getClass();
        super.onBindViewHolder(holder, privacySettingsItem);
        AppCompatTextView appCompatTextView = ((dd5) holder.getDataBinding()).s;
        String title = privacySettingsItem.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = ((dd5) holder.getDataBinding()).r;
        String content = privacySettingsItem.getContent();
        appCompatTextView2.setText(content != null ? content : "");
        ((dd5) holder.getDataBinding()).q.setCheckedNotAnim(privacySettingsItem.getPrivacy_switch() == 1);
        SwitchButton switchButton = ((dd5) holder.getDataBinding()).q;
        final PrivacySettingsDetailActivity privacySettingsDetailActivity = this.a;
        switchButton.setSwitchListener(new u3a() { // from class: com.newleaf.app.android.victor.profile.setting.privacy.b
            @Override // defpackage.u3a
            public final void g(boolean z) {
                PrivacySettingsItem privacySettingsItem2 = privacySettingsItem;
                privacySettingsItem2.setPrivacy_switch(z ? 1 : 0);
                int i2 = PrivacySettingsDetailActivity.F;
                PrivacySettingsDetailActivity privacySettingsDetailActivity2 = privacySettingsDetailActivity;
                d78 d78Var = (d78) privacySettingsDetailActivity2.D();
                int type = privacySettingsItem2.getType();
                sl4 sl4Var = new sl4(z, privacySettingsDetailActivity2);
                p60 p60Var = new p60(privacySettingsItem2, z, holder, 1);
                d78Var.f2598i.setValue(Boolean.TRUE);
                d78Var.h(null, new t97(14, d78Var, p60Var), new PrivacySettingsDetailViewModel$setPrivacySettings$2(type, z ? 1 : 0, d78Var, sl4Var, null));
            }
        });
    }
}
