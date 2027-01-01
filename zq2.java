package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zq2 extends le0 {
    public ArrayList f;

    public final ArrayList e() {
        Iterable books = this.b.getBooks();
        if (books == null) {
            books = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = books.iterator();
        while (it.hasNext()) {
            SeriesCombineInfo playList = ((HallBookBean) it.next()).getPlayList();
            if (playList != null) {
                arrayList.add(playList);
            }
        }
        return arrayList;
    }
}
