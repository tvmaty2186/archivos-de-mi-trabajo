package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.notice.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class o67 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ o67(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                wd0 wd0Var = cVar.c;
                if (wd0Var != null) {
                    wd0Var.invoke(Boolean.FALSE);
                }
                break;
            case 1:
                wd0 wd0Var2 = cVar.c;
                if (wd0Var2 != null) {
                    wd0Var2.invoke(Boolean.FALSE);
                }
                break;
            case 2:
                wd0 wd0Var3 = cVar.c;
                if (wd0Var3 != null) {
                    wd0Var3.invoke(Boolean.FALSE);
                }
                break;
            case 3:
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                Activity activity = cVar.b;
                intent.setData(Uri.fromParts("package", ((AppCompatActivity) activity).getPackageName(), null));
                ((AppCompatActivity) activity).startActivity(intent);
                break;
            case 4:
                wd0 wd0Var4 = cVar.c;
                if (wd0Var4 != null) {
                    wd0Var4.invoke(Boolean.FALSE);
                }
                break;
            case 5:
                wd0 wd0Var5 = cVar.c;
                if (wd0Var5 != null) {
                    wd0Var5.invoke(Boolean.FALSE);
                }
                break;
            case 6:
                wd0 wd0Var6 = cVar.c;
                if (wd0Var6 != null) {
                    wd0Var6.invoke(Boolean.TRUE);
                }
                break;
            default:
                wd0 wd0Var7 = cVar.c;
                if (wd0Var7 != null) {
                    wd0Var7.invoke(Boolean.TRUE);
                }
                break;
        }
        return Unit.a;
    }
}
