package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.newleaf.app.android.victor.common.WebActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tmb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ tmb(WebActivity webActivity, String str, int i2) {
        this.a = i2;
        this.b = webActivity;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        WebActivity webActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = WebActivity.R;
                str.getClass();
                try {
                    String strJ = iw6.J(str, "", "", "", "");
                    if (strJ != null) {
                        webActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strJ)));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 1:
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    intent.setPackage("com.android.vending");
                    webActivity.startActivity(intent);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 2:
                webActivity.N("javascript:nativeCallback('" + str + "')");
                break;
            default:
                webActivity.N("javascript:nativeCallback('" + str + "')");
                break;
        }
    }
}
