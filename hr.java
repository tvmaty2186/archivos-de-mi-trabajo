package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Pair;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import io.bidmachine.iab.vast.processor.DefaultMediaPicker;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hr implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hr(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.a;
        int i3 = 0;
        int i4 = -1;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = (LinkedHashMap) ((ir) obj3).d;
                gr grVar = (gr) linkedHashMap.get(((String) obj) + ".pb");
                Long lValueOf = Long.valueOf(grVar != null ? grVar.c : 0L);
                gr grVar2 = (gr) linkedHashMap.get(((String) obj2) + ".pb");
                return ti1.b(lValueOf, Long.valueOf(grVar2 != null ? grVar2.c : 0L));
            case 1:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int height = ((MediaFileTag) pair.second).getHeight() * ((MediaFileTag) pair.second).getWidth();
                int height2 = ((MediaFileTag) pair2.second).getHeight() * ((MediaFileTag) pair2.second).getWidth();
                DefaultMediaPicker defaultMediaPicker = (DefaultMediaPicker) obj3;
                int iAbs = Math.abs(height - defaultMediaPicker.a);
                int iAbs2 = Math.abs(height2 - defaultMediaPicker.a);
                uza.a("DefaultMediaPicker", "AreaComparator: obj1 - %d, obj2 - %d", Integer.valueOf(iAbs), Integer.valueOf(iAbs2));
                if (iAbs < iAbs2) {
                    return -1;
                }
                return iAbs > iAbs2 ? 1 : 0;
            case 2:
                ao3 ao3Var = (ao3) obj;
                List list = (List) obj3;
                Iterator it = list.iterator();
                int i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    if (((kotlin.Pair) it.next()).getFirst() == ao3Var.b()) {
                        break;
                    }
                    i5++;
                }
                Integer numValueOf = Integer.valueOf(i5);
                ao3 ao3Var2 = (ao3) obj2;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((kotlin.Pair) it2.next()).getFirst() == ao3Var2.b()) {
                        i4 = i3;
                        break;
                    }
                    i3++;
                }
                return ti1.b(numValueOf, Integer.valueOf(i4));
            case 3:
                int iCompare = ((se7) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : ti1.b((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 4:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                int iCompareTo = Boolean.valueOf(materialButton.o).compareTo(Boolean.valueOf(materialButton2.o));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case 5:
                Spanned spanned = (Spanned) obj3;
                return ti1.b(Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj)), Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj2)));
            default:
                int iCompare2 = ((c79) obj3).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : ti1.b(((a79) obj).a, ((a79) obj2).a);
        }
    }
}
