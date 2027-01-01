package defpackage;

import android.app.Activity;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.notice.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s67 implements rx3, tg3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ s67(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // defpackage.tg3
    public void a(ug3 ug3Var, List list) {
        c cVar = this.b;
        Activity activity = cVar.b;
        ug3Var.getClass();
        list.getClass();
        if (Intrinsics.b(Build.MODEL, "OPPO A83")) {
            xm1 xm1Var = new xm1(activity);
            String string = ((AppCompatActivity) activity).getString(R.string.notice_notification_permission_desc);
            string.getClass();
            ((ek2) xm1Var.f4572i.getValue()).r.setText(string);
            xm1Var.k = new o67(cVar, 3);
            xm1Var.show();
            return;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
        String string2 = appCompatActivity.getString(R.string.notice_notification_permission_desc);
        string2.getClass();
        String string3 = appCompatActivity.getString(R.string.agree);
        string3.getClass();
        ug3Var.a(string2, string3, appCompatActivity.getString(R.string.cancel), list);
    }

    @Override // defpackage.rx3
    public void c(qx3 qx3Var, ArrayList arrayList) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                qx3Var.getClass();
                Activity activity = cVar.b;
                String string = ((AppCompatActivity) activity).getString(R.string.notice_calendar_permission_desc);
                string.getClass();
                AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                String string2 = appCompatActivity.getString(R.string.setting);
                string2.getClass();
                qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), arrayList);
                break;
            default:
                qx3Var.getClass();
                Activity activity2 = cVar.b;
                String string3 = ((AppCompatActivity) activity2).getString(R.string.notice_notification_permission_desc);
                string3.getClass();
                AppCompatActivity appCompatActivity2 = (AppCompatActivity) activity2;
                String string4 = appCompatActivity2.getString(R.string.setting);
                string4.getClass();
                qx3Var.a(string3, string4, appCompatActivity2.getString(R.string.cancel), arrayList);
                break;
        }
    }
}
