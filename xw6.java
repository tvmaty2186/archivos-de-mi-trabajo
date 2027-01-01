package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.cmsrn.bridge.permission.NativePermissionModule;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xw6 implements tg3, rx3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppCompatActivity b;

    public /* synthetic */ xw6(AppCompatActivity appCompatActivity, int i2) {
        this.a = i2;
        this.b = appCompatActivity;
    }

    @Override // defpackage.tg3
    public void a(ug3 ug3Var, List list) {
        int i2 = this.a;
        AppCompatActivity appCompatActivity = this.b;
        switch (i2) {
            case 0:
                NativePermissionModule.requestAndroidPermission$lambda$1(appCompatActivity, ug3Var, list);
                break;
            case 7:
                ug3Var.getClass();
                list.getClass();
                String string = appCompatActivity.getString(R.string.notice_notification_permission_desc);
                string.getClass();
                String string2 = appCompatActivity.getString(R.string.agree);
                string2.getClass();
                ug3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), list);
                break;
            default:
                Regex regex = WebFragment2.M;
                ug3Var.getClass();
                list.getClass();
                String string3 = appCompatActivity.getString(R.string.notice_notification_permission_desc);
                string3.getClass();
                String string4 = appCompatActivity.getString(R.string.agree);
                string4.getClass();
                ug3Var.a(string3, string4, appCompatActivity.getString(R.string.cancel), list);
                break;
        }
    }

    @Override // defpackage.rx3
    public void c(qx3 qx3Var, ArrayList arrayList) {
        int i2 = this.a;
        AppCompatActivity appCompatActivity = this.b;
        switch (i2) {
            case 1:
                NativePermissionModule.requestAndroidPermission$lambda$3(appCompatActivity, qx3Var, arrayList);
                break;
            case 2:
                NativePermissionModule.requestPhotoPermission$lambda$0(appCompatActivity, qx3Var, arrayList);
                break;
            case 3:
                NativePermissionModule.requestPhotoPermission$lambda$2(appCompatActivity, qx3Var, arrayList);
                break;
            case 4:
                NativePermissionModule.requestPhotoPermission$lambda$4(appCompatActivity, qx3Var, arrayList);
                break;
            case 5:
                NativePermissionModule.requestAndroidPermission$lambda$0(appCompatActivity, qx3Var, arrayList);
                break;
            case 6:
                qx3Var.getClass();
                String string = appCompatActivity.getString(R.string.notice_notification_permission_desc);
                string.getClass();
                String string2 = appCompatActivity.getString(R.string.setting);
                string2.getClass();
                qx3Var.a(string, string2, appCompatActivity.getString(R.string.cancel), arrayList);
                break;
            case 7:
            default:
                Regex regex = WebFragment2.M;
                qx3Var.getClass();
                String string3 = appCompatActivity.getString(R.string.notice_calendar_permission_desc);
                string3.getClass();
                String string4 = appCompatActivity.getString(R.string.setting);
                string4.getClass();
                qx3Var.a(string3, string4, appCompatActivity.getString(R.string.cancel), arrayList);
                break;
            case 8:
                Regex regex2 = WebFragment2.M;
                qx3Var.getClass();
                String string5 = appCompatActivity.getString(R.string.notice_notification_permission_desc);
                string5.getClass();
                String string6 = appCompatActivity.getString(R.string.setting);
                string6.getClass();
                qx3Var.a(string5, string6, appCompatActivity.getString(R.string.cancel), arrayList);
                break;
        }
    }
}
