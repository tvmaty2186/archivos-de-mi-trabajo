package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.util.SparseArray;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.ad.i;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.tapjoy.TJPlacement;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyConnectFlag;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rc7 {
    public static final SparseArray a = new SparseArray();
    public static String b = "";
    public static String c = "";

    public static void a(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        int iHashCode = activity.hashCode();
        SparseArray sparseArray = a;
        i iVar = (i) sparseArray.get(iHashCode);
        if (iVar != null) {
            xw5 xw5Var = iVar.f;
            if (xw5Var != null) {
                xw5Var.dismiss();
            }
            xw5 xw5Var2 = new xw5(activity);
            xw5Var2.setCancelable(false);
            xw5Var2.show();
            iVar.f = xw5Var2;
            iVar.a = false;
            iVar.b = true;
        }
        if (Tapjoy.isConnected()) {
            b((Activity) weakReference.get());
            return;
        }
        Activity activity2 = (Activity) weakReference.get();
        if (activity2 != null) {
            WeakReference weakReference2 = new WeakReference(activity2);
            i iVar2 = (i) sparseArray.get(activity2.hashCode());
            Hashtable hashtable = new Hashtable();
            b = "4UIoh29PR5OCYJc5qTbr-wECbsGEyxQVTbZHBQ5e69av7-zLrZR9Nl5Rv6ow";
            hashtable.put(TapjoyConnectFlag.USER_ID, Long.valueOf(xxa.a.z()));
            Tapjoy.connect(activity2.getApplicationContext(), b, hashtable, new qc7(weakReference2, iVar2));
        }
    }

    public static void b(Activity activity) {
        if (activity != null) {
            WeakReference weakReference = new WeakReference(activity);
            i iVar = (i) a.get(activity.hashCode());
            if (iVar != null) {
                String str = c;
                l lVar = xxa.a;
                if (Intrinsics.b(str, lVar.A())) {
                    c((Activity) weakReference.get(), iVar);
                } else {
                    Tapjoy.setUserID(lVar.A(), new ah6(4, new r55(24, iVar, weakReference), iVar));
                }
            }
        }
    }

    public static void c(Activity activity, i iVar) {
        Handler mainHandler;
        UserInfoDetail user_info;
        if (activity != null) {
            Tapjoy.setActivity(activity);
        }
        UserInfo userInfoB = xxa.a.B();
        String str = (userInfoB == null || (user_info = userInfoB.getUser_info()) == null || user_info.getIs_pay() != 1) ? "offerwall-free" : "offerwall-spenders";
        TJPlacement placement = iVar.e;
        if (placement == null) {
            placement = Tapjoy.getPlacement(str, new du4(iVar));
        }
        iVar.e = placement;
        if (placement.isContentReady() && iVar.b) {
            placement.showContent();
            return;
        }
        placement.requestContent();
        if (!iVar.b || (mainHandler = AppConfig.INSTANCE.getMainHandler()) == null) {
            return;
        }
        pc7 pc7Var = new pc7(iVar);
        iVar.d = pc7Var;
        mainHandler.postDelayed(pc7Var, 33000L);
    }
}
