package defpackage;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.dialog.web.ComebackWebDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ie1 {
    public static final ie1 b = ge1.a;
    public ComebackWebDialog a;

    public final void a(FragmentActivity fragmentActivity, ds5 ds5Var, ComebackInfo comebackInfo, EpisodeEntity episodeEntity, int i2, ReportBean reportBean, Function2 function2, Function2 function3, Function0 function0) {
        Object next;
        fragmentActivity.getClass();
        ds5Var.getClass();
        reportBean.getClass();
        if (comebackInfo != null) {
            try {
                int count_down = comebackInfo.getCount_down();
                if (count_down > 0) {
                    long j = 0;
                    long jCurrentTimeMillis = ((long) count_down) - (comebackInfo.getResponseTime() > 0 ? (System.currentTimeMillis() - comebackInfo.getResponseTime()) / 1000 : 0L);
                    if (jCurrentTimeMillis >= 0) {
                        j = jCurrentTimeMillis;
                    }
                    c.a.k((int) j);
                }
                ComebackWebDialog comebackWebDialog = new ComebackWebDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("comeback_info", comebackInfo);
                bundle.putSerializable("entity", episodeEntity);
                bundle.putSerializable("report_bean", reportBean);
                bundle.putSerializable("is_record_show_count", Boolean.TRUE);
                bundle.putInt("trigger_scene", i2);
                comebackWebDialog.setArguments(bundle);
                comebackWebDialog.u = function2;
                comebackWebDialog.t = function3;
                comebackWebDialog.v = function0;
                int i3 = 0;
                if (i2 == 1) {
                    HashMap map = nk2.a;
                    b bVarA = nk2.a(TabType.HOME);
                    Iterator it = bVarA.b.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((qk2) next) instanceof ComebackWebDialog));
                    if (((qk2) next) == null) {
                        ComebackWebDialog comebackWebDialog2 = b.a;
                        if (!(comebackWebDialog2 != null ? comebackWebDialog2.c : false)) {
                            bVarA.a(comebackWebDialog);
                        }
                    }
                } else {
                    w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    comebackWebDialog.D(supportFragmentManager);
                }
                this.a = comebackWebDialog;
                ds5Var.getLifecycle().a(new he1(ds5Var, i3));
            } catch (Exception unused) {
                if (function0 != null) {
                    function0.invoke();
                }
                if (function2 != null) {
                    function2.invoke(null, Boolean.FALSE);
                }
            }
        }
    }
}
