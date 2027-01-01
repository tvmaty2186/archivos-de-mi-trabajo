package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListActivity;
import com.newleaf.app.android.victor.view.SwitchButton;
import defpackage.hb;
import defpackage.lt8;
import defpackage.o60;
import defpackage.p60;
import defpackage.r60;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q60 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ AutoUnlockListActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q60(AutoUnlockListActivity autoUnlockListActivity) {
        super(autoUnlockListActivity, 0, R.layout.item_auto_unlock_setting);
        this.a = autoUnlockListActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, final o60 o60Var) {
        String strO;
        holder.getClass();
        o60Var.getClass();
        super.onBindViewHolder(holder, o60Var);
        int i2 = o60Var.a;
        if (i2 == 1) {
            strO = ji1.o(R.string.content_short_dramas);
        } else if (i2 != 3) {
            strO = i2 != 4 ? "" : ji1.o(R.string.content_novels);
        } else {
            strO = ji1.o(R.string.content_comics);
        }
        ((e65) holder.getDataBinding()).r.setText(strO);
        ((e65) holder.getDataBinding()).q.setCheckedNotAnim(o60Var.b == 1);
        SwitchButton switchButton = ((e65) holder.getDataBinding()).q;
        boolean z = ((e65) holder.getDataBinding()).q.g;
        final AutoUnlockListActivity autoUnlockListActivity = this.a;
        switchButton.setContentDescription(z ? autoUnlockListActivity.getString(R.string.description_autolock_switch_close) : autoUnlockListActivity.getString(R.string.description_autolock_switch_open));
        ((e65) holder.getDataBinding()).q.setSwitchListener(new u3a() { // from class: com.newleaf.app.android.victor.profile.autounlock.b
            @Override // defpackage.u3a
            public final void g(boolean z2) {
                Object obj;
                Object obj2;
                Object obj3;
                o60 o60Var2 = o60Var;
                o60Var2.b = z2 ? 1 : 0;
                int i3 = AutoUnlockListActivity.G;
                r60 r60Var = (r60) autoUnlockListActivity.D();
                int i4 = o60Var2.a;
                int i5 = 0;
                p60 p60Var = new p60(o60Var2, z2, holder, 0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ObservableArrayList observableArrayList = r60Var.g;
                int size = observableArrayList.size();
                int i6 = 0;
                do {
                    if (i6 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = observableArrayList.get(i6);
                        i6++;
                    }
                } while (((o60) obj).a != 1);
                o60 o60Var3 = (o60) obj;
                linkedHashMap2.put("episode", o60Var3 != null ? Integer.valueOf(o60Var3.b) : null);
                int size2 = observableArrayList.size();
                int i7 = 0;
                do {
                    if (i7 >= size2) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = observableArrayList.get(i7);
                        i7++;
                    }
                } while (((o60) obj2).a != 4);
                o60 o60Var4 = (o60) obj2;
                linkedHashMap2.put("novel", o60Var4 != null ? Integer.valueOf(o60Var4.b) : null);
                int size3 = observableArrayList.size();
                do {
                    if (i5 >= size3) {
                        obj3 = null;
                        break;
                    } else {
                        obj3 = observableArrayList.get(i5);
                        i5++;
                    }
                } while (((o60) obj3).a != 3);
                o60 o60Var5 = (o60) obj3;
                linkedHashMap2.put("comic", o60Var5 != null ? Integer.valueOf(o60Var5.b) : null);
                linkedHashMap.put("auto_unlock_status", linkedHashMap2);
                lt8.a.I("m_custom_event", "auto_unlock_setting", linkedHashMap);
                r60Var.f4017i.setValue(Boolean.TRUE);
                r60Var.h("api/comm/profile/autoUnlockSetting", new hb(3, r60Var, p60Var), new AutoUnlockListViewModel$setAutoUnlock$2(i4, z2, r60Var, null));
            }
        });
    }
}
