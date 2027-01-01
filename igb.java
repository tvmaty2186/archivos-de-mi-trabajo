package defpackage;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.dialog.web.WebCustomDialog;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.marketing.BundleDialogArgs;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class igb {
    public static final igb d = hgb.a;
    public VipLimitTimeDiscountInfo a;
    public final SparseArray b = new SparseArray();
    public WeakReference c;

    public static void c(igb igbVar, FragmentActivity fragmentActivity, ds5 ds5Var, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, EpisodeEntity episodeEntity, VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene, ReportBean reportBean, boolean z, Function2 function2, Function2 function3, Function0 function0, BundleDialogArgs bundleDialogArgs, int i2) {
        int i3 = 1;
        boolean z2 = (i2 & 64) != 0 ? true : z;
        Function0 function1 = (i2 & 512) != 0 ? null : function0;
        BundleDialogArgs bundleDialogArgs2 = (i2 & 1024) != 0 ? null : bundleDialogArgs;
        SparseArray sparseArray = igbVar.b;
        fragmentActivity.getClass();
        ds5Var.getClass();
        vipLimitTimeDiscountInfo.getClass();
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        reportBean.getClass();
        try {
            int countDown = vipLimitTimeDiscountInfo.getCountDown();
            if (bundleDialogArgs2 == null && countDown > 0) {
                long j = 0;
                long jCurrentTimeMillis = ((long) countDown) - (vipLimitTimeDiscountInfo.getResponseTime() > 0 ? (System.currentTimeMillis() - vipLimitTimeDiscountInfo.getResponseTime()) / 1000 : 0L);
                if (jCurrentTimeMillis >= 0) {
                    j = jCurrentTimeMillis;
                }
                p.a.A((int) j);
            }
            igbVar.a = vipLimitTimeDiscountInfo;
            VipDialogBean popConfig = vipLimitTimeDiscountInfo.getPopConfig();
            if (popConfig == null || popConfig.getApp_type() != 1) {
                if (function1 != null) {
                    function1.invoke();
                }
                if (function2 != null) {
                    function2.invoke(null, Boolean.FALSE);
                    return;
                }
                return;
            }
            qn4 qn4Var = (qn4) sparseArray.get(vipLimitTimeDiscountManager$DialogShowScene.getValue());
            if (qn4Var == null || !(qn4Var instanceof WebCustomDialog)) {
                WebCustomDialog webCustomDialog = new WebCustomDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("vip_discount_dialog_info", igbVar.a);
                bundle.putSerializable("entity", episodeEntity);
                bundle.putSerializable("report_bean", reportBean);
                bundle.putInt(CampaignEx.KEY_SHOW_TYPE, 2);
                bundle.putSerializable("is_record_show_count", Boolean.valueOf(z2));
                bundle.putSerializable("trigger_scene", vipLimitTimeDiscountManager$DialogShowScene);
                if (bundleDialogArgs2 != null) {
                    bundle.putSerializable("bundle_args", bundleDialogArgs2);
                }
                webCustomDialog.setArguments(bundle);
                webCustomDialog.K();
                webCustomDialog.I(function2);
                webCustomDialog.L(function3);
                webCustomDialog.J(function1);
                if (vipLimitTimeDiscountManager$DialogShowScene == VipLimitTimeDiscountManager$DialogShowScene.DISCOVER) {
                    HashMap map = nk2.a;
                    nk2.a(TabType.HOME).e(webCustomDialog);
                } else {
                    w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    webCustomDialog.D(supportFragmentManager);
                }
                sparseArray.put(vipLimitTimeDiscountManager$DialogShowScene.getValue(), webCustomDialog);
            } else if (!((WebCustomDialog) qn4Var).getC()) {
                if (vipLimitTimeDiscountManager$DialogShowScene == VipLimitTimeDiscountManager$DialogShowScene.DISCOVER) {
                    HashMap map2 = nk2.a;
                    nk2.a(TabType.HOME).e((WebCustomDialog) qn4Var);
                } else {
                    w supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    ((WebCustomDialog) qn4Var).D(supportFragmentManager2);
                }
            }
            ds5Var.getLifecycle().a(new he1(ds5Var, i3));
        } catch (Exception unused) {
            if (function1 != null) {
                function1.invoke();
            }
            if (function2 != null) {
                function2.invoke(null, Boolean.FALSE);
            }
        }
    }

    public final boolean a(VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene) {
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        try {
            qn4 qn4Var = (qn4) this.b.get(vipLimitTimeDiscountManager$DialogShowScene.getValue());
            if (qn4Var != null) {
                return qn4Var.a();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void b(VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene) {
        vipLimitTimeDiscountManager$DialogShowScene.getClass();
        try {
            qn4 qn4Var = (qn4) this.b.get(vipLimitTimeDiscountManager$DialogShowScene.getValue());
            if (qn4Var != null) {
                qn4Var.c(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void d(AppCompatActivity appCompatActivity, ReportBean reportBean, EnterStoreBookData enterStoreBookData, VipDialogBean vipDialogBean, Function0 function0, ay8 ay8Var, Function2 function2, BundleDialogArgs bundleDialogArgs) {
        appCompatActivity.getClass();
        reportBean.getClass();
        vipDialogBean.getClass();
        if (vipDialogBean.getProduct() != null) {
            Unit unit = null;
            try {
                if (vipDialogBean.getApp_type() == 1) {
                    WebCustomDialog webCustomDialog = new WebCustomDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("entity", enterStoreBookData);
                    bundle.putInt(CampaignEx.KEY_SHOW_TYPE, 1);
                    bundle.putSerializable("report_bean", reportBean);
                    bundle.putSerializable("vip_sku_detail", vipDialogBean);
                    if (bundleDialogArgs != null) {
                        bundle.putSerializable("bundle_args", bundleDialogArgs);
                    }
                    webCustomDialog.setArguments(bundle);
                    webCustomDialog.L(function2);
                    webCustomDialog.I(ay8Var);
                    this.c = new WeakReference(webCustomDialog);
                    w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    webCustomDialog.D(supportFragmentManager);
                    unit = Unit.a;
                } else if (function0 != null) {
                    function0.invoke();
                    unit = Unit.a;
                }
            } catch (Exception unused) {
                if (function0 != null) {
                    function0.invoke();
                    unit = Unit.a;
                }
            }
            if (unit != null) {
                return;
            }
        }
        if (function0 != null) {
            function0.invoke();
            Unit unit2 = Unit.a;
        }
    }
}
