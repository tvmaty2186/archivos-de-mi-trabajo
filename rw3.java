package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.player.realPlayer.MovePlayer;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rw3 implements df7 {
    public final /* synthetic */ a a;

    public rw3(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.df7
    public final void d() {
        a aVar = this.a;
        int i2 = aVar.m;
        RecyclerView recyclerView = aVar.b;
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager = aVar.p;
        int iFindFirstVisibleItemPosition = pagerLayoutWithCacheManager != null ? pagerLayoutWithCacheManager.findFirstVisibleItemPosition() : -1;
        if (iFindFirstVisibleItemPosition == -1) {
            View childAt = recyclerView.getChildAt(0);
            iFindFirstVisibleItemPosition = childAt == null ? -1 : recyclerView.getChildAdapterPosition(childAt);
        }
        boolean zB = ox7.b();
        StringBuilder sbM = jl5.m(i2, iFindFirstVisibleItemPosition, "onInitComplete previousPos=", ",resolvedPos=", ",isHitBlack=");
        sbM.append(zB);
        rv.S("PlayForYou", sbM.toString());
        if (iFindFirstVisibleItemPosition == -1) {
            rv.C("PlayForYou", "onInitComplete current position unavailable");
            return;
        }
        aVar.m = iFindFirstVisibleItemPosition;
        f fVar = aVar.d;
        fVar.t = iFindFirstVisibleItemPosition;
        PagerLayoutWithCacheManager pagerLayoutWithCacheManager2 = aVar.p;
        if (pagerLayoutWithCacheManager2 != null) {
            pagerLayoutWithCacheManager2.d = iFindFirstVisibleItemPosition;
        }
        fVar.p.l();
        aVar.z = null;
        aVar.A(aVar.m, MovePlayer.MOVE_TO_PREV);
        aVar.o = -1;
    }

    @Override // defpackage.df7
    public final void e(View view, int i2, boolean z) {
        HallBookBean hallBookBeanF;
        rv.S("PlayForYou", "onPageRelease pos=" + i2 + ",curPos=" + this.a.m);
        a aVar = this.a;
        if (aVar.m == i2) {
            HallBookBean hallBookBeanF2 = aVar.f(i2);
            if (hallBookBeanF2 != null && hallBookBeanF2.getItem_type() == 9) {
                a aVar2 = this.a;
                aVar2.A = 7;
                aVar2.u.removeCallbacks(aVar2.v);
                a aVar3 = this.a;
                aVar3.o = i2;
                aVar3.y.a();
                this.a.d.r.d(i2);
                return;
            }
            a aVar4 = this.a;
            int i3 = aVar4.A;
            if (i3 != 6 && i3 != 7) {
                aVar4.o("other");
            }
            this.a.D();
            j8c j8cVarI = this.a.i(i2);
            if (j8cVarI != null) {
                rf5 rf5Var = (rf5) j8cVarI.b;
                ImageView imageView = rf5Var != null ? rf5Var.s : null;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
            a aVar5 = this.a;
            if (aVar5.o != Integer.MIN_VALUE && (hallBookBeanF = aVar5.f(aVar5.m)) != null) {
                a aVar6 = this.a;
                long duration = hallBookBeanF.getDuration();
                long j = a.Q;
                if (duration - (j / 1000) < 5) {
                    j = 0;
                }
                hallBookBeanF.setStartPlayPosition(j);
                b bVar = aVar6.d.r;
                int startPlayPosition = (int) hallBookBeanF.getStartPlayPosition();
                synchronized (bVar.d) {
                    try {
                        PlayInfo playInfo = (PlayInfo) bVar.d.get(i2);
                        if (playInfo != null) {
                            playInfo.setStartPlayPostion(startPlayPosition);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            a aVar7 = this.a;
            aVar7.o = i2;
            aVar7.y.a();
            this.a.d.r.d(i2);
            this.a.j = false;
        }
    }

    @Override // defpackage.df7
    public final void k(int i2) {
        this.a.d.p.k(i2);
    }

    @Override // defpackage.df7
    public final void onPageSelected(int i2) {
        a aVar = this.a;
        int i3 = aVar.m;
        int i4 = aVar.o;
        StringBuilder sbM = jl5.m(i2, i3, "onPageSelected pos=", ",curPos=", ",last=");
        sbM.append(i4);
        rv.S("PlayForYou", sbM.toString());
        if (aVar.m != i2 || aVar.o == i2) {
            aVar.d.p.l();
            aVar.z = null;
            int i5 = i2 - aVar.m;
            if (i5 == 1) {
                aVar.A(i2, MovePlayer.MOVE_TO_NEXT);
            } else if (i5 == -1) {
                aVar.A(i2, MovePlayer.MOVE_TO_PREV);
            } else {
                aVar.A(i2, MovePlayer.MOVE_TO);
            }
            if (ji1.w(aVar.a.requireActivity())) {
                return;
            }
            rea.g(R.string.network_exception_des);
        }
    }

    @Override // defpackage.df7
    public final void g(int i2) {
    }
}
