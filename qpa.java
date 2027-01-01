package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.foryou.adapterMul.a;
import com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent;
import com.newleaf.app.android.victor.player.ad.view.VipSubscribeVideoCardView;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.engine.android.AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1;
import io.ktor.http.HttpHeaders;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qpa implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qpa(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        int i2 = this.a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                List list = (List) obj2;
                List list2 = URLParserKt.a;
                str.getClass();
                list.getClass();
                ((URLBuilder) obj3).f3304i.c(list, str);
                return Unit.a;
            case 1:
                UgcPlaylistEditFragment ugcPlaylistEditFragment = (UgcPlaylistEditFragment) obj3;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = iIntValue - 1;
                int i4 = iIntValue2 - 1;
                if (i3 < 0 || i3 >= ugcPlaylistEditFragment.w().l.size() || i4 < 0 || i4 >= ugcPlaylistEditFragment.w().l.size()) {
                    z = false;
                } else {
                    ugcPlaylistEditFragment.f2298h.move(iIntValue, iIntValue2);
                    ugcPlaylistEditFragment.w().l.move(i3, i4);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1 androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1 = (AndroidClientEngine$execute$lambda$1$$inlined$forEachHeader$1) obj3;
                String str2 = (String) obj;
                List list3 = (List) obj2;
                Set set = UtilsKt.a;
                str2.getClass();
                list3.getClass();
                HttpHeaders.a.getClass();
                if (Intrinsics.b(HttpHeaders.f3300i, str2)) {
                    return Unit.a;
                }
                if (Intrinsics.b(HttpHeaders.k, str2)) {
                    return Unit.a;
                }
                if (UtilsKt.a.contains(str2)) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1.invoke(str2, (String) it.next());
                    }
                } else {
                    androidClientEngine$execute$lambda$1$$inlined$forEachHeader$1.invoke(str2, CollectionsKt.U(list3, Intrinsics.b(HttpHeaders.l, str2) ? "; " : ",", null, null, null, 62));
                }
                return Unit.a;
            case 3:
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
                Integer num = (Integer) obj2;
                num.getClass();
                seriesCombineBookInfo.getClass();
                ((a) obj3).q.invoke(seriesCombineBookInfo, num);
                return Unit.a;
            case 4:
                View view = (View) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i5 = VipListViewV2.p;
                view.getClass();
                ((VipListViewV2) obj3).f(iIntValue3, view);
                return Unit.a;
            default:
                return VipSubscribeVideoCardView.v((VipSubscribeVideoCardView) obj3, (VipSubscribeVideoCardContent) obj, ((Integer) obj2).intValue());
        }
    }
}
