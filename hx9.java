package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class hx9 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ StoreOldFragment b;

    public /* synthetic */ hx9(StoreOldFragment storeOldFragment, int i2) {
        this.a = i2;
        this.b = storeOldFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String bookId;
        String chapterId;
        String tBookId;
        int i2 = this.a;
        int i3 = 3;
        StoreOldFragment storeOldFragment = this.b;
        switch (i2) {
            case 0:
                try {
                    Context contextRequireContext = storeOldFragment.requireContext();
                    contextRequireContext.getClass();
                    return new xw5(contextRequireContext);
                } catch (Exception unused) {
                    return null;
                }
            case 1:
                return new cx9((zx9) storeOldFragment.l(), z69.c ? 3 : 2, z69.a(16.0f), z69.a(12.0f), z69.a(8.0f));
            case 2:
                return new qx9(storeOldFragment);
            case 3:
                return new fx9(storeOldFragment, i3);
            case 4:
                ReportBean reportBean = new ReportBean();
                EnterStoreBookData enterStoreBookData = ((zx9) storeOldFragment.l()).m;
                String str = "";
                if (enterStoreBookData == null || (bookId = enterStoreBookData.getBookId()) == null) {
                    bookId = "";
                }
                reportBean.setBookId(bookId);
                EnterStoreBookData enterStoreBookData2 = ((zx9) storeOldFragment.l()).m;
                if (enterStoreBookData2 == null || (chapterId = enterStoreBookData2.getChapterId()) == null) {
                    chapterId = "";
                }
                reportBean.setChapterId(chapterId);
                EnterStoreBookData enterStoreBookData3 = ((zx9) storeOldFragment.l()).m;
                reportBean.setChapterOrderId(enterStoreBookData3 != null ? Integer.valueOf(enterStoreBookData3.getSerialNumber()) : 0);
                EnterStoreBookData enterStoreBookData4 = ((zx9) storeOldFragment.l()).m;
                if (enterStoreBookData4 != null && (tBookId = enterStoreBookData4.getTBookId()) != null) {
                    str = tBookId;
                }
                reportBean.setTBookId(str);
                reportBean.setPlayTraceId(((zx9) storeOldFragment.l()).r);
                reportBean.setReportInfo(((zx9) storeOldFragment.l()).s);
                reportBean.setPageName("store");
                reportBean.setPrePage(((zx9) storeOldFragment.l()).k);
                reportBean.setSceneName("main_scene");
                reportBean.setOrderSrc("main_scene_shop");
                reportBean.setPopPosition(PopPosition.STORE.getValue());
                reportBean.setUnlockFlow(Integer.valueOf(((zx9) storeOldFragment.l()).n));
                reportBean.setPayMode(Integer.valueOf(((zx9) storeOldFragment.l()).t));
                return reportBean;
            case 5:
                ((zx9) storeOldFragment.l()).k(false);
                return Boolean.TRUE;
            case 6:
                FragmentActivity activity = storeOldFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 7:
                ((zx9) storeOldFragment.l()).k(true);
                return Unit.a;
            case 8:
                xw5 xw5VarV = storeOldFragment.v();
                if (xw5VarV != null) {
                    xw5VarV.dismiss();
                }
                return Unit.a;
            case 9:
                storeOldFragment.w(true);
                if (storeOldFragment.g == 102) {
                    FragmentActivity activity2 = storeOldFragment.getActivity();
                    if (activity2 != null) {
                        activity2.setResult(103);
                        activity2.finish();
                    }
                } else {
                    ((zx9) storeOldFragment.l()).k(false);
                }
                return Unit.a;
            default:
                xw5 xw5VarV2 = storeOldFragment.v();
                if (xw5VarV2 != null) {
                    xw5VarV2.dismiss();
                }
                return Unit.a;
        }
    }
}
