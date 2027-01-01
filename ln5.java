package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.LandControlView;
import com.newleaf.app.android.victor.player.view.h;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ln5 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeEntity b;
    public final /* synthetic */ PlayletEntity c;
    public final /* synthetic */ h d;

    public /* synthetic */ ln5(EpisodeEntity episodeEntity, PlayletEntity playletEntity, h hVar, int i2) {
        this.a = i2;
        this.b = episodeEntity;
        this.c = playletEntity;
        this.d = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<CatalogBean> catalogList;
        int i2 = this.a;
        h hVar = this.d;
        PlayletEntity playletEntity = this.c;
        EpisodeEntity episodeEntity = this.b;
        v23 v23Var = (v23) obj;
        switch (i2) {
            case 0:
                int i3 = LandControlView.l;
                v23Var.getClass();
                if (episodeEntity.getVideo_type() == 1) {
                    Locale locale = Locale.ENGLISH;
                    String strO = ji1.o(R.string.ep_d);
                    strO.getClass();
                    v23Var.a(String.format(locale, strO, Arrays.copyOf(new Object[]{Integer.valueOf(episodeEntity.getSerial_number())}, 1)), null);
                } else {
                    String strO2 = ji1.o(R.string.trailer);
                    strO2.getClass();
                    v23Var.a(strO2, null);
                }
                if (!playletEntity.getIsInstanceEntity()) {
                    if (episodeEntity.getVideo_type() == 1 || (catalogList = playletEntity.getCatalogList()) == null || catalogList.size() != 1) {
                        Locale locale2 = Locale.ENGLISH;
                        String strO3 = ji1.o(R.string.ep_d);
                        strO3.getClass();
                        CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                        v23Var.a("/".concat(String.format(locale2, strO3, Arrays.copyOf(new Object[]{Integer.valueOf(catalogBean != null ? catalogBean.getSerial_number() : playletEntity.getChapter_count())}, 1))), new c35(6));
                    }
                }
                break;
            default:
                v23Var.getClass();
                if (episodeEntity.getVideo_type() == 1) {
                    Locale locale3 = Locale.ENGLISH;
                    String strO4 = ji1.o(R.string.ep_d);
                    strO4.getClass();
                    v23Var.a(String.format(locale3, strO4, Arrays.copyOf(new Object[]{Integer.valueOf(episodeEntity.getSerial_number())}, 1)), null);
                } else {
                    String strO5 = ji1.o(R.string.trailer);
                    strO5.getClass();
                    v23Var.a(strO5, null);
                }
                if (!playletEntity.getIsInstanceEntity()) {
                    if (episodeEntity.getVideo_type() == 1 || hVar.t.size() != 1) {
                        Locale locale4 = Locale.ENGLISH;
                        String strO6 = ji1.o(R.string.ep_d);
                        strO6.getClass();
                        CatalogBean catalogBean2 = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                        v23Var.a("/".concat(String.format(locale4, strO6, Arrays.copyOf(new Object[]{Integer.valueOf(catalogBean2 != null ? catalogBean2.getSerial_number() : playletEntity.getChapter_count())}, 1))), new p2b(15));
                    }
                }
                break;
        }
        return Unit.a;
    }
}
