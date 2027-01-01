package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;
import com.google.android.material.navigation.NavigationBarItemView;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardSlideItemView;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import com.newleaf.app.android.victor.report.entity.ReportRespon;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class sy0 implements Runnable {
    public final /* synthetic */ int a;
    public final int b;
    public final Object c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public sy0(k73 k73Var, int i2) {
        this(Arrays.asList(k73Var), i2, (Throwable) null);
        this.a = 1;
        abc.q(k73Var, "initCallback cannot be null");
    }

    public void a(String str) {
        rv.C("Report", "reportFailNow=".concat(str));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        View view;
        View view2;
        zq8 zq8VarE;
        ValueAnimator valueAnimatorT;
        int i3 = this.a;
        int i4 = 0;
        int i5 = this.b;
        Object obj = this.c;
        switch (i3) {
            case 0:
                lu0 lu0Var = (lu0) ((iy4) obj).a;
                if (lu0Var != null) {
                    lu0Var.f0(i5);
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                if (i5 == 1) {
                    while (i4 < size) {
                        ((k73) arrayList.get(i4)).b();
                        i4++;
                    }
                } else {
                    while (i4 < size) {
                        ((k73) arrayList.get(i4)).a();
                        i4++;
                    }
                }
                break;
            case 2:
                ((MaterialCalendar) obj).j.smoothScrollToPosition(i5);
                break;
            case 3:
                int[] iArr = NavigationBarItemView.G;
                ((NavigationBarItemView) obj).i(i5);
                break;
            case 4:
                wt8 wt8Var = (wt8) obj;
                try {
                    List<PerformanceParams> pendingPerformance = wt8Var.e().getPendingPerformance(20);
                    if (!ji1.s(pendingPerformance)) {
                        Call callA = wt8.a(wt8Var, pendingPerformance);
                        if (callA == null) {
                            a("mService.kissSyncReport call is null");
                        } else {
                            Response responseExecute = callA.execute();
                            if (!responseExecute.isSuccessful()) {
                                a("http errorCode: " + responseExecute.code());
                            } else {
                                ReportRespon reportRespon = (ReportRespon) responseExecute.body();
                                if (reportRespon == null || reportRespon.code != 10000) {
                                    String str = "";
                                    if (reportRespon != null) {
                                        str = reportRespon.message;
                                        i2 = reportRespon.code;
                                    } else {
                                        i2 = -1;
                                    }
                                    rv.C("ReportPerformance", " 同步上报失败 startReport  ======== " + str);
                                    a("errorCode: " + i2 + ", message: " + str);
                                } else {
                                    try {
                                        wt8Var.e().deletePerformance(pendingPerformance);
                                    } catch (Exception e) {
                                        rv.C("ReportPerformance", "  reportSuccessDeal  Exception=" + e);
                                    }
                                    if (i5 < 3 && pendingPerformance.size() >= 20) {
                                        int i6 = i5 + 1;
                                        try {
                                            ExecutorService executorService = (ExecutorService) wt8Var.e;
                                            if (executorService != null) {
                                                executorService.execute(new sy0(wt8Var, i6, 4));
                                            }
                                        } catch (Exception e2) {
                                            e2.toString();
                                            return;
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    rv.C("ReportPerformance", " 同步上报异常  ========  Exception=" + e3);
                    return;
                }
                break;
            case 5:
                RewardVideoCardSlideItemView rewardVideoCardSlideItemView = (RewardVideoCardSlideItemView) obj;
                ArrayList arrayList2 = rewardVideoCardSlideItemView.f2173h;
                if (i5 == rewardVideoCardSlideItemView.e) {
                    float centerX = rewardVideoCardSlideItemView.getCenterX();
                    float centerY = rewardVideoCardSlideItemView.getCenterY();
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        vy8 vy8Var = (vy8) obj2;
                        if (arrayList2.size() == 2) {
                            int i8 = vy8Var.f;
                            if (i8 == 0) {
                                vy8Var.f = 1;
                                of5 of5Var = vy8Var.d;
                                if (of5Var != null && (view2 = of5Var.d) != null) {
                                    RewardVideoCardSlideItemView.j(view2, 1.0f);
                                }
                            } else if (i8 == 1) {
                                vy8Var.f = 0;
                            }
                        } else {
                            int i9 = vy8Var.f;
                            if (i9 == 0) {
                                vy8Var.f = 2;
                                of5 of5Var2 = vy8Var.d;
                                if (of5Var2 != null && (view = of5Var2.d) != null) {
                                    RewardVideoCardSlideItemView.j(view, 1.0f);
                                }
                            } else if (i9 == 1) {
                                vy8Var.f = 0;
                            } else if (i9 == 2) {
                                vy8Var.f = 1;
                            }
                        }
                        Matrix matrix = vy8Var.e;
                        matrix.reset();
                        float fI = RewardVideoCardSlideItemView.i(vy8Var.f);
                        matrix.setScale(fI, fI, centerX, centerY);
                    }
                    rewardVideoCardSlideItemView.f2174i = null;
                    rewardVideoCardSlideItemView.postInvalidate();
                    rewardVideoCardSlideItemView.k();
                    break;
                }
                break;
            case 6:
                ho9 ho9Var = (ho9) obj;
                SmartRefreshLayout smartRefreshLayout = ho9Var.e;
                if (!smartRefreshLayout.N || i5 >= 0) {
                    zq8VarE = null;
                } else {
                    zq8VarE = smartRefreshLayout.v0.e(smartRefreshLayout.b);
                    if (zq8VarE != null) {
                        zq8VarE.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                i5 i5Var = new i5(this, 17);
                si5 si5Var = smartRefreshLayout.y0;
                int i10 = smartRefreshLayout.b;
                if (i10 > 0) {
                    valueAnimatorT = si5Var.t(0);
                } else {
                    if (zq8VarE != null || i10 == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout.I0;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            smartRefreshLayout.I0.cancel();
                            smartRefreshLayout.I0 = null;
                        }
                        smartRefreshLayout.y0.v(0, false);
                        smartRefreshLayout.y0.F(RefreshState.None);
                    } else if (ho9Var.c && smartRefreshLayout.H) {
                        int i11 = -smartRefreshLayout.k0;
                        if (i10 >= i11) {
                            smartRefreshLayout.y(RefreshState.None);
                        } else {
                            valueAnimatorT = si5Var.t(i11);
                        }
                    } else {
                        valueAnimatorT = si5Var.t(0);
                    }
                    valueAnimatorT = null;
                }
                if (valueAnimatorT == null) {
                    i5Var.onAnimationEnd(null);
                } else {
                    valueAnimatorT.addListener(i5Var);
                }
                break;
            default:
                ((RecyclerView) obj).smoothScrollToPosition(i5);
                break;
        }
    }

    public /* synthetic */ sy0(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }

    public /* synthetic */ sy0(View view, int i2, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = view;
    }

    public sy0(List list, int i2, Throwable th) {
        this.a = 1;
        abc.q(list, "initCallbacks cannot be null");
        this.c = new ArrayList(list);
        this.b = i2;
    }
}
