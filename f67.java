package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f67 implements rx3, tg3, xu8 {
    public final /* synthetic */ w71 a;

    public /* synthetic */ f67(w71 w71Var) {
        this.a = w71Var;
    }

    @Override // defpackage.tg3
    public void a(ug3 ug3Var, List list) {
        ug3Var.getClass();
        list.getClass();
        Context context = (Context) this.a.j;
        String string = context.getString(R.string.notice_notification_permission_desc);
        string.getClass();
        String string2 = context.getString(R.string.agree);
        string2.getClass();
        ug3Var.a(string, string2, context.getString(R.string.cancel), list);
    }

    @Override // defpackage.xu8
    public void b(boolean z, ArrayList arrayList, ArrayList arrayList2) {
        w71 w71Var = this.a;
        if (z) {
            w71Var.dismiss();
            return;
        }
        rv.B("PermissionDialog: deny permission " + arrayList2);
        w71Var.dismiss();
    }

    @Override // defpackage.rx3
    public void c(qx3 qx3Var, ArrayList arrayList) {
        qx3Var.getClass();
        Context context = (Context) this.a.j;
        String string = context.getString(R.string.notice_notification_permission_desc);
        string.getClass();
        String string2 = context.getString(R.string.setting);
        string2.getClass();
        qx3Var.a(string, string2, context.getString(R.string.cancel), arrayList);
    }
}
