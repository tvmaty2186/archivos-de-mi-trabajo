package defpackage;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a02 implements on3 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f70 f13i;
    public final kd6 j;
    public final Uri k;
    public final j98 l;
    public final List m;

    public a02(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, j98 j98Var, f70 f70Var, kd6 kd6Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.f12h = j7;
        this.l = j98Var;
        this.f13i = f70Var;
        this.k = uri;
        this.j = kd6Var;
        this.m = arrayList;
    }

    public final bo7 a(int i2) {
        return (bo7) this.m.get(i2);
    }

    public final long b(int i2) {
        long j;
        long j2;
        List list = this.m;
        if (i2 == list.size() - 1) {
            j = this.b;
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            j2 = ((bo7) list.get(i2)).b;
        } else {
            j = ((bo7) list.get(i2 + 1)).b;
            j2 = ((bo7) list.get(i2)).b;
        }
        return j - j2;
    }

    public final long c(int i2) {
        return jya.O(b(i2));
    }

    @Override // defpackage.on3
    public final Object copy(List list) {
        long j;
        long j2;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j3 = 0;
        int i2 = 0;
        while (true) {
            int size = this.m.size();
            j = C.TIME_UNSET;
            if (i2 >= size) {
                break;
            }
            if (((StreamKey) linkedList.peek()).periodIndex != i2) {
                long jB = b(i2);
                if (jB != C.TIME_UNSET) {
                    j3 += jB;
                }
            } else {
                bo7 bo7VarA = a(i2);
                List list2 = bo7VarA.c;
                StreamKey streamKey = (StreamKey) linkedList.poll();
                int i3 = streamKey.periodIndex;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i4 = streamKey.groupIndex;
                    mf mfVar = (mf) list2.get(i4);
                    List list3 = mfVar.c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((ku8) list3.get(streamKey.streamIndex));
                        streamKey = (StreamKey) linkedList.poll();
                        if (streamKey.periodIndex != i3) {
                            break;
                        }
                    } while (streamKey.groupIndex == i4);
                    j2 = j3;
                    arrayList2.add(new mf(mfVar.a, mfVar.b, arrayList3, mfVar.d, mfVar.e, mfVar.f));
                    if (streamKey.periodIndex != i3) {
                        break;
                    }
                    j3 = j2;
                }
                linkedList.addFirst(streamKey);
                arrayList.add(new bo7(bo7VarA.a, bo7VarA.b - j2, arrayList2, bo7VarA.d));
                j3 = j2;
            }
            i2++;
        }
        long j4 = j3;
        long j5 = this.b;
        if (j5 != C.TIME_UNSET) {
            j = j5 - j4;
        }
        return new a02(this.a, j, this.c, this.d, this.e, this.f, this.g, this.f12h, this.l, this.f13i, this.j, this.k, arrayList);
    }
}
