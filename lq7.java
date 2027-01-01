package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import com.newleaf.app.android.victor.dialog.SubscribeSuccessDialog;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lq7 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lq7(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        rp4 rp4Var;
        AutoPollRecyclerView autoPollRecyclerView;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Context context = ((View) obj2).getContext();
                if (context instanceof Activity) {
                    if ((Build.VERSION.SDK_INT >= 31 ? ((Activity) context).isInPictureInPictureMode() : false) && (rp4Var = ((oq7) obj).g) != null) {
                        ((PlayerContainerView2) rp4Var).R.C();
                        rv.S("PipManager", "OnGlobalLayoutListener surfaceChanged");
                        break;
                    }
                }
                break;
            default:
                ((rm2) obj2).w.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                try {
                    rm2 rm2Var = (rm2) ((SubscribeSuccessDialog) obj).c;
                    if (rm2Var != null && (autoPollRecyclerView = rm2Var.w) != null) {
                        if (autoPollRecyclerView.c) {
                            autoPollRecyclerView.c = false;
                            autoPollRecyclerView.removeCallbacks(autoPollRecyclerView.autoPollTask);
                        }
                        autoPollRecyclerView.d = true;
                        autoPollRecyclerView.c = true;
                        autoPollRecyclerView.postDelayed(autoPollRecyclerView.autoPollTask, autoPollRecyclerView.firstInterval);
                        break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
    }
}
