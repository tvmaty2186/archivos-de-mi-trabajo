package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.newleaf.app.android.victor.bean.BannerJumpParam;
import com.newleaf.app.android.victor.common.VictorNoticeData;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t2b implements GestureDetector.OnGestureListener {
    public final /* synthetic */ VictorNoticeDialog a;
    public final /* synthetic */ Ref$BooleanRef b;

    public t2b(VictorNoticeDialog victorNoticeDialog, Ref$BooleanRef ref$BooleanRef) {
        this.a = victorNoticeDialog;
        this.b = ref$BooleanRef;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        Ref$BooleanRef ref$BooleanRef = this.b;
        if (!ref$BooleanRef.element && f2 > 0.0f) {
            ref$BooleanRef.element = true;
            VictorNoticeDialog victorNoticeDialog = this.a;
            victorNoticeDialog.J("slide_up");
            victorNoticeDialog.dismissAllowingStateLoss();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        VictorNoticeDialog victorNoticeDialog = this.a;
        VictorNoticeData victorNoticeData = victorNoticeDialog.f1964h;
        if (victorNoticeData != null) {
            BannerJumpParam jumpParam = victorNoticeData.getJumpParam();
            i.a(victorNoticeData, 99004, null, null, 0, 0, 0, jumpParam != null ? jumpParam.getStart_play() : null, null, null, null, 0, 0, null, null, null, 130812);
        }
        victorNoticeDialog.J("click");
        victorNoticeDialog.dismissAllowingStateLoss();
        return true;
    }
}
