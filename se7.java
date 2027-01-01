package defpackage;

import android.os.Parcelable;
import android.view.View;
import androidx.compose.ui.focus.d;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.newleaf.app.android.victor.bean.CdnInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.BgmInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.VibInfo;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.sdk.MetricRequirement;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class se7 implements Comparator {
    public static final se7 b = new se7(0);
    public static final /* synthetic */ se7 c = new se7(1);
    public final /* synthetic */ int a;

    public /* synthetic */ se7(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        e eVar;
        e eVar2;
        Integer numValueOf = null;
        switch (this.a) {
            case 0:
                e eVar3 = (e) obj;
                e eVar4 = (e) obj2;
                eVar3.getClass();
                eVar4.getClass();
                int iC = Intrinsics.c(eVar4.f145h, eVar3.f145h);
                return iC != 0 ? iC : Intrinsics.c(eVar3.hashCode(), eVar4.hashCode());
            case 1:
                Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                return ((Scope) obj).getScopeUri().compareTo(((Scope) obj2).getScopeUri());
            case 2:
                return ti1.b(Integer.valueOf(((Rendering.Phase) obj).getSequence()), Integer.valueOf(((Rendering.Phase) obj2).getSequence()));
            case 3:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 4:
                return ti1.b(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 5:
                return ti1.b(((ti7) obj).a, ((ti7) obj2).a);
            case 6:
                return ti1.b(Integer.valueOf(((BgmInfo) obj2).getFrame_start()), Integer.valueOf(((BgmInfo) obj).getFrame_start()));
            case 7:
                return ((byte[]) obj).length - ((byte[]) obj2).length;
            case 8:
                CdnInfo cdnInfo = (CdnInfo) obj;
                CdnInfo cdnInfo2 = (CdnInfo) obj2;
                return ti1.b(Long.valueOf(cdnInfo.getDownloadTime() + cdnInfo.getAskTime()), Long.valueOf(cdnInfo2.getDownloadTime() + cdnInfo2.getAskTime()));
            case 9:
                String str = (String) obj;
                String str2 = (String) obj2;
                if (hya.y(str, str2)) {
                    return 0;
                }
                if (str == null) {
                    return -1;
                }
                if (str2 == null) {
                    return 1;
                }
                return str.compareTo(str2);
            case 10:
                WeakHashMap weakHashMap = d7b.a;
                float fM = r6b.m((View) obj);
                float fM2 = r6b.m((View) obj2);
                if (fM > fM2) {
                    return -1;
                }
                return fM < fM2 ? 1 : 0;
            case 11:
                long jA = ((k72) obj).a();
                long jA2 = ((k72) obj2).a();
                if (jA < jA2) {
                    return -1;
                }
                return jA2 == jA ? 0 : 1;
            case 12:
                e eVar5 = (e) obj;
                e eVar6 = (e) obj2;
                eVar5.getClass();
                eVar6.getClass();
                int iC2 = Intrinsics.c(eVar5.f145h, eVar6.f145h);
                return iC2 != 0 ? iC2 : Intrinsics.c(eVar5.hashCode(), eVar6.hashCode());
            case 13:
                return ((nn2) obj).a - ((nn2) obj2).a;
            case 14:
                Integer numValueOf2 = Integer.valueOf(((SeriesCombineBookInfo) obj).getSort());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                Integer numValueOf3 = Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : Integer.MAX_VALUE);
                Integer numValueOf4 = Integer.valueOf(((SeriesCombineBookInfo) obj2).getSort());
                numValueOf = numValueOf4.intValue() > 0 ? numValueOf4 : null;
                return ti1.b(numValueOf3, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE));
            case 15:
                SeriesCombineBookInfo seriesCombineBookInfo = (SeriesCombineBookInfo) obj;
                SeriesCombineBookInfo seriesCombineBookInfo2 = (SeriesCombineBookInfo) obj2;
                return ti1.b(Integer.valueOf(seriesCombineBookInfo.getSort() > 0 ? seriesCombineBookInfo.getSort() : Integer.MAX_VALUE), Integer.valueOf(seriesCombineBookInfo2.getSort() > 0 ? seriesCombineBookInfo2.getSort() : Integer.MAX_VALUE));
            case 16:
                k64 k64Var = (k64) obj;
                k64 k64Var2 = (k64) obj2;
                RecyclerView recyclerView = k64Var.d;
                if ((recyclerView == null) == (k64Var2.d == null)) {
                    boolean z = k64Var.a;
                    if (z == k64Var2.a) {
                        int i2 = k64Var2.b - k64Var.b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = k64Var.c - k64Var2.c;
                        if (i3 != 0) {
                            return i3;
                        }
                        return 0;
                    }
                    if (!z) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 17:
                return ((yu9) obj).d - ((yu9) obj2).d;
            case 18:
                return ti1.b(Integer.valueOf(((xp) obj).b), Integer.valueOf(((xp) obj2).b));
            case 19:
                return ti1.b((String) obj, (String) obj2);
            case 20:
                return ti1.b(Integer.valueOf(((VibInfo) obj2).getFrame_start()), Integer.valueOf(((VibInfo) obj).getFrame_start()));
            case 21:
                if (obj == null) {
                    throw yz0.d(obj2);
                }
                throw new ClassCastException();
            case 22:
                return ti1.b(Integer.valueOf(((jn5) ((Map.Entry) obj2).getValue()).a), Integer.valueOf(((jn5) ((Map.Entry) obj).getValue()).a));
            case 23:
                return ti1.b(Integer.valueOf(((w36) obj).c), Integer.valueOf(((w36) obj2).c));
            case 24:
                f fVar = ((d) obj).l;
                Integer numValueOf5 = (fVar == null || (eVar2 = fVar.e) == null) ? null : Integer.valueOf(eVar2.u);
                f fVar2 = ((d) obj2).l;
                if (fVar2 != null && (eVar = fVar2.e) != null) {
                    numValueOf = Integer.valueOf(eVar.u);
                }
                return ti1.b(numValueOf5, numValueOf);
            case 25:
                return ((tp9) obj).b - ((tp9) obj2).b;
            case 26:
                return ti1.b(Integer.valueOf(((MetricRequirement) obj).getMeasurementIndex()), Integer.valueOf(((MetricRequirement) obj2).getMeasurementIndex()));
            case 27:
                return ti1.b(((File) obj2).getName(), ((File) obj).getName());
            case 28:
                return ti1.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            default:
                return ti1.b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }
}
