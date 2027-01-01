package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.sequences.a;
import kotlin.text.MatchGroup;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class n1 extends j0 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ n1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public MatchGroup b(int i2) {
        Matcher matcher = ((l86) this.b).a;
        IntRange intRangeJ = jg8.j(matcher.start(i2), matcher.end(i2));
        if (intRangeJ.a < 0) {
            return null;
        }
        String strGroup = matcher.group(i2);
        strGroup.getClass();
        return new MatchGroup(strGroup, intRangeJ);
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((o1) obj2).containsValue(obj);
            case 1:
                if (obj == null ? true : obj instanceof MatchGroup) {
                    return super.contains((MatchGroup) obj);
                }
                return false;
            default:
                return ((dp7) obj2).containsValue(obj);
        }
    }

    @Override // defpackage.j0
    public final int getSize() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((o1) obj).c();
            case 1:
                return ((l86) obj).a.groupCount() + 1;
            default:
                return ((dp7) obj).e;
        }
    }

    @Override // defpackage.j0, java.util.Collection
    public boolean isEmpty() {
        switch (this.a) {
            case 1:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.a;
        Object obj = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                return new l1(((kp7) ((o1) obj).a()).iterator(), i3);
            case 1:
                return new bja(a.j(new nz(cd1.g(this), i3), new nd4(this, 22)));
            default:
                pka pkaVar = ((dp7) obj).d;
                qka[] qkaVarArr = new qka[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    qkaVarArr[i4] = new rka(2);
                }
                return new lp7(pkaVar, qkaVarArr);
        }
    }
}
