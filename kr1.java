package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.cmsrn.bridge.appstate.NativeAppStateModule;
import com.newleaf.app.android.victor.hall.bean.ContinueBook;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.statistics.b;
import com.newleaf.app.android.victor.view.LoadFailView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kr1 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kr1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ContinuousWatchView2 continuousWatchView2 = (ContinuousWatchView2) obj;
                nr1 nr1Var = continuousWatchView2.J;
                int i3 = ContinuousWatchView2.M;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i4 = lr1.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i4 == 1) {
                    if (continuousWatchView2.F == null) {
                        nr1Var.removeMessages(256);
                        continuousWatchView2.s();
                    }
                    break;
                } else if (i4 == 2) {
                    ContinueBook continueBook = continuousWatchView2.u;
                    if (continueBook != null) {
                        if (continuousWatchView2.F == null) {
                            int second = continueBook.getSecond();
                            nr1Var.removeMessages(256);
                            if (second == 0) {
                                continuousWatchView2.v();
                            } else {
                                nr1Var.sendEmptyMessageDelayed(256, ((long) second) * 1000);
                            }
                        }
                        String book_id = continueBook.getBook_id();
                        if (book_id == null) {
                            book_id = "";
                        }
                        String chapter_id = continueBook.getChapter_id();
                        String str = chapter_id != null ? chapter_id : "";
                        int i5 = aa4.f + 1;
                        aa4.f = i5;
                        l8c.s(i5, continueBook.getRead_progress(), "show", book_id, str);
                    }
                    break;
                } else if (i4 == 3) {
                    yt9 yt9Var = continuousWatchView2.I;
                    if (yt9Var != null) {
                        yt9Var.h(null);
                    }
                    continuousWatchView2.I = null;
                    break;
                }
                break;
            case 1:
                LoadFailView.a((LoadFailView) obj, ds5Var, lifecycle$Event);
                break;
            case 2:
                NativeAppStateModule.lifecycleObserver$lambda$0((NativeAppStateModule) obj, ds5Var, lifecycle$Event);
                break;
            case 3:
                PlayStatisticsFloatContainer playStatisticsFloatContainer = (PlayStatisticsFloatContainer) obj;
                int i6 = PlayStatisticsFloatContainer.I;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                int i7 = b.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i7 == 1) {
                    playStatisticsFloatContainer.s();
                    break;
                } else if (i7 == 2) {
                    playStatisticsFloatContainer.C = false;
                    playStatisticsFloatContainer.r();
                    playStatisticsFloatContainer.s.setActive(false);
                    break;
                } else if (i7 == 3) {
                    playStatisticsFloatContainer.t();
                    break;
                }
                break;
            default:
                p59 p59Var = (p59) obj;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    p59Var.f3859h = true;
                } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    p59Var.f3859h = false;
                }
                break;
        }
    }
}
