package defpackage;

import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.util.g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wv7 implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ wv7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.a;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                String str = (String) obj2;
                RecommendBook recommendBook = (RecommendBook) obj3;
                int i3 = PlayerContainerView2.m0;
                str.getClass();
                recommendBook.getClass();
                playerContainerView2.f2247h = null;
                playerContainerView2.playerLayoutManager.e = true;
                playerContainerView2.e0(recommendBook, str, iIntValue, null);
                playerContainerView2.getMViewModel().G0 = null;
                return Unit.a;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                String str2 = (String) obj2;
                RecommendBook recommendBook2 = (RecommendBook) obj3;
                int i4 = PlayerContainerView2.m0;
                str2.getClass();
                recommendBook2.getClass();
                playerContainerView2.f2247h = null;
                playerContainerView2.playerLayoutManager.e = true;
                playerContainerView2.e0(recommendBook2, str2, iIntValue2, null);
                playerContainerView2.getMViewModel().G0 = null;
                return Unit.a;
            case 2:
                RecommendBook recommendBook3 = (RecommendBook) obj;
                String str3 = (String) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                int i5 = PlayerContainerView2.m0;
                recommendBook3.getClass();
                str3.getClass();
                playerContainerView2.j = null;
                playerContainerView2.e0(recommendBook3, str3, iIntValue3, null);
                return Unit.a;
            case 3:
                int iIntValue4 = ((Integer) obj).intValue();
                String str4 = (String) obj2;
                RecommendBook recommendBook4 = (RecommendBook) obj3;
                int i6 = PlayerContainerView2.m0;
                str4.getClass();
                recommendBook4.getClass();
                playerContainerView2.g = null;
                try {
                    playerContainerView2.playerLayoutManager.e = true;
                    playerContainerView2.e0(recommendBook4, str4, iIntValue4, null);
                    playerContainerView2.getMViewModel().G0 = null;
                    g gVar = g.a;
                    g58 g58Var = g.b;
                    if (g58Var != null) {
                        g58Var.h(Integer.MAX_VALUE, "exit_recommend_interval_time");
                        return Unit.a;
                    }
                    Intrinsics.h("preferences");
                    throw null;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                RecommendBook recommendBook5 = (RecommendBook) obj;
                String str5 = (String) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                int i7 = PlayerContainerView2.m0;
                recommendBook5.getClass();
                str5.getClass();
                playerContainerView2.e0(recommendBook5, str5, iIntValue5, null);
                return Unit.a;
        }
    }
}
