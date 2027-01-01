package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.search.SearchView;
import com.newleaf.app.android.victor.dialog.VictorNoticeDialog;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.view.ContinueToWatchTopHintView;
import com.newleaf.app.android.victor.view.HDExperienceToWatchTopHintView;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.ui.view.j;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tm implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tm(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws IOException {
        Integer numValueOf;
        op0 op0Var;
        nd4 nd4Var;
        iw3 iw3Var;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return AndroidWebViewContainer._init_$lambda$1((AndroidWebViewContainer) obj, view, motionEvent);
            case 1:
                ContinueToWatchTopHintView continueToWatchTopHintView = (ContinueToWatchTopHintView) obj;
                int i3 = ContinueToWatchTopHintView.f;
                numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    continueToWatchTopHintView.b = motionEvent.getX();
                    continueToWatchTopHintView.c = motionEvent.getY();
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(y - continueToWatchTopHintView.c) > Math.abs(x - continueToWatchTopHintView.b)) {
                        float f = continueToWatchTopHintView.c;
                        if (y < f && f - y > continueToWatchTopHintView.d && (op0Var = continueToWatchTopHintView.e) != null) {
                            op0Var.invoke(1);
                        }
                    }
                }
                return true;
            case 2:
                t23 t23Var = (t23) obj;
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - t23Var.o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        t23Var.m = false;
                    }
                    t23Var.t();
                    t23Var.m = true;
                    t23Var.o = System.currentTimeMillis();
                }
                return false;
            case 3:
                HDExperienceToWatchTopHintView hDExperienceToWatchTopHintView = (HDExperienceToWatchTopHintView) obj;
                int i4 = HDExperienceToWatchTopHintView.f;
                numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    hDExperienceToWatchTopHintView.b = motionEvent.getX();
                    hDExperienceToWatchTopHintView.c = motionEvent.getY();
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    if (Math.abs(y2 - hDExperienceToWatchTopHintView.c) > Math.abs(x2 - hDExperienceToWatchTopHintView.b)) {
                        float f2 = hDExperienceToWatchTopHintView.c;
                        if (y2 > f2 && y2 - f2 > hDExperienceToWatchTopHintView.d && (nd4Var = hDExperienceToWatchTopHintView.e) != null) {
                            nd4Var.invoke(1);
                        }
                    }
                }
                return true;
            case 4:
                ((b35) obj).t.onTouchEvent(motionEvent);
                return true;
            case 5:
                SearchView searchView = (SearchView) obj;
                int i5 = SearchView.D;
                if (searchView.g()) {
                    searchView.f();
                }
                return false;
            case 6:
                GestureDetector gestureDetector = ((VictorNoticeDialog) obj).l;
                if (gestureDetector != null) {
                    gestureDetector.onTouchEvent(motionEvent);
                }
                return true;
            case 7:
                e5b e5bVar = (e5b) obj;
                int action = motionEvent.getAction();
                if (action == 1) {
                    if (e5bVar.B) {
                        iw3Var = e5bVar.x;
                        if (iw3Var != null) {
                            iw3Var.invoke();
                        }
                        e5bVar.B = false;
                    }
                } else if (action == 2) {
                    e5bVar.A = view.getWidth();
                } else if (action == 3) {
                    if (e5bVar.B) {
                        iw3Var = e5bVar.x;
                        if (iw3Var != null) {
                            iw3Var.invoke();
                        }
                        e5bVar.B = false;
                    }
                }
                e5bVar.C.onTouchEvent(motionEvent);
                return true;
            case 8:
                l lVar = (l) obj;
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    if (lVar.C) {
                        lVar.s.invoke();
                        lVar.C = false;
                    }
                } else if (action2 == 2) {
                    lVar.B = view.getWidth();
                } else if (action2 == 3) {
                    if (lVar.C) {
                        lVar.s.invoke();
                        lVar.C = false;
                    }
                }
                lVar.H.onTouchEvent(motionEvent);
                return true;
            case 9:
                return j.a((j) obj, view, motionEvent);
            default:
                return o1.a((o1) obj, view, motionEvent);
        }
    }
}
