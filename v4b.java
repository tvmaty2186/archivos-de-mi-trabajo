package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.adapter.BaseForYouVideoListAdapter$NotifyType;
import com.newleaf.app.android.victor.player.view.k;
import com.newleaf.app.android.victor.util.g;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v4b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ HallBookBean b;
    public final /* synthetic */ e5b c;
    public final /* synthetic */ int d;

    public /* synthetic */ v4b(e5b e5bVar, int i2, HallBookBean hallBookBean) {
        this.a = 0;
        this.c = e5bVar;
        this.d = i2;
        this.b = hallBookBean;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = this.d;
        e5b e5bVar = this.c;
        HallBookBean hallBookBean = this.b;
        switch (i2) {
            case 0:
                jw3 jw3Var = e5bVar.u;
                if (jw3Var != null) {
                    jw3Var.invoke(Integer.valueOf(i3), hallBookBean.getBook_id());
                }
                break;
            case 1:
                if (hallBookBean.getIs_like() == 0) {
                    i2b.b();
                }
                e5bVar.n.a(hallBookBean, i3, ji1.j(1, 10001, i3 + 1));
                break;
            default:
                if (hallBookBean.getIs_collect() == 0) {
                    i2b.b();
                }
                g gVar = g.a;
                g.y0();
                k kVar = e5bVar.n;
                FragmentActivity fragmentActivityRequireActivity = e5bVar.k.requireActivity();
                fragmentActivityRequireActivity.getClass();
                int serial_number = hallBookBean.getSerial_number();
                CollectBookEntity collectBookEntityConvertCollectDataBase = hallBookBean.convertCollectDataBase(false);
                String strJ = ji1.j(1, 10001, i3 + 1);
                String report = hallBookBean.getReport();
                kVar.getClass();
                collectBookEntityConvertCollectDataBase.getClass();
                boolean z = hallBookBean.getIs_collect() == 0;
                if (z) {
                    hallBookBean.set_collect(1);
                    hallBookBean.setCollect_count(hallBookBean.getCollect_count() + 1);
                } else {
                    hallBookBean.set_collect(0);
                    hallBookBean.setCollect_count(hallBookBean.getCollect_count() - 1);
                }
                String chapter_id = hallBookBean.getChapter_id();
                Lazy lazy = qy9.a;
                if (chapter_id == null) {
                    chapter_id = "";
                }
                a.b(collectBookEntityConvertCollectDataBase, z, chapter_id, serial_number, "main_play_scene", "for_you", (AppCompatActivity) fragmentActivityRequireActivity, 0, hallBookBean.getVideo_type(), "foryou", strJ, report, 640);
                iw3 iw3Var = e5bVar.t;
                if (iw3Var != null) {
                    iw3Var.invoke();
                }
                e5bVar.notifyItemChanged(i3, BaseForYouVideoListAdapter$NotifyType.COLLECT_ANIMATION);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v4b(HallBookBean hallBookBean, e5b e5bVar, int i2, int i3) {
        this.a = i3;
        this.b = hallBookBean;
        this.c = e5bVar;
        this.d = i2;
    }
}
