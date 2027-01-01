package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import io.bidmachine.rendering.measurer.CompositeHtmlMeasurer;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class nl1 implements gl4, af7 {
    public final List a;

    public nl1(List list) {
        this.a = list;
    }

    @Override // defpackage.gl4
    public HtmlMeasurer a(Context context) {
        HtmlMeasurer htmlMeasurerA;
        context.getClass();
        List list = this.a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                htmlMeasurerA = ((yc) it.next()).a(applicationContext);
            } catch (Throwable unused) {
                htmlMeasurerA = null;
            }
            if (htmlMeasurerA != null) {
                arrayList.add(htmlMeasurerA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new CompositeHtmlMeasurer(arrayList);
    }

    @Override // defpackage.af7
    public void q(int i2) {
        RankingPageFilterTag rankingPageFilterTag = (RankingPageFilterTag) CollectionsKt.R(i2, this.a);
        if (rankingPageFilterTag != null) {
            String strH = dv9.h("rank_tab_", rankingPageFilterTag.getType());
            int i3 = FilterRankingBookActivity.G;
            LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "rank");
            linkedHashMapN.put("_element_name", strH);
            c cVar = lt8.a;
            cVar.getClass();
            cVar.I("m_widget_click", "", linkedHashMapN);
        }
    }

    public nl1(List list, FilterRankingBookActivity filterRankingBookActivity) {
        this.a = list;
    }
}
