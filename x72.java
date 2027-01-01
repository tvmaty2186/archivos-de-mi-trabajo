package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class x72 implements a6b, k1a {
    public static x72 g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public x72(int i2) {
        this.a = 0;
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new z68("FrescoIoBoundExecutor"));
        executorServiceNewFixedThreadPool.getClass();
        this.b = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i2, new z68("FrescoDecodeExecutor"));
        executorServiceNewFixedThreadPool2.getClass();
        this.c = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i2, new z68("FrescoBackgroundExecutor"));
        executorServiceNewFixedThreadPool3.getClass();
        this.d = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new z68("FrescoLightWeightBackgroundExecutor"));
        executorServiceNewFixedThreadPool4.getClass();
        this.e = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i2, new z68("FrescoBackgroundExecutor"));
        scheduledExecutorServiceNewScheduledThreadPool.getClass();
        this.f = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static x72 d() {
        if (g == null) {
            x72 x72Var = new x72((byte) 0, 5);
            by0 by0Var = by0.l;
            ya7 ya7Var = ya7.k;
            by0 by0Var2 = by0.j;
            by0 by0Var3 = by0.k;
            m06 m06Var = m06.f3610i;
            ya7 ya7Var2 = ya7.j;
            x72Var.b = new j8c(new sr1[]{by0Var, ya7Var, by0Var2, by0Var3, m06Var, ya7Var2});
            x72Var.c = new j8c(new sr1[]{ym8.f4646i, by0Var, ya7Var, by0Var2, by0Var3, m06Var, ya7Var2});
            qm8 qm8Var = qm8.f3977i;
            tm8 tm8Var = tm8.f4213i;
            x72Var.d = new j8c(new sr1[]{qm8Var, tm8Var, ya7Var, m06Var, ya7Var2});
            x72Var.e = new j8c(new sr1[]{qm8Var, an8.f78i, tm8Var, ya7Var, ya7Var2});
            x72Var.f = new j8c(new sr1[]{tm8Var, ya7Var, ya7Var2});
            g = x72Var;
        }
        return g;
    }

    public void a(wu0 wu0Var, Class cls) {
        ((ArrayList) this.c).add(new Pair(wu0Var, cls));
    }

    public void b(qk3 qk3Var, Class cls) {
        ((ArrayList) this.e).add(new Pair(qk3Var, cls));
    }

    public t70 c() {
        List list;
        z70 z70Var = (z70) this.e;
        if (z70Var != null && (list = (List) this.f) != null) {
            return new t70((List) this.b, (x70) this.c, (fu1) this.d, z70Var, list);
        }
        StringBuilder sb = new StringBuilder();
        if (((z70) this.e) == null) {
            sb.append(" signal");
        }
        if (((List) this.f) == null) {
            sb.append(" binaries");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public mz4 e(Object obj) {
        mz4 mz4Var = (mz4) ((j8c) this.b).C(obj == null ? null : obj.getClass());
        if (mz4Var != null) {
            return mz4Var;
        }
        throw new IllegalArgumentException("No instant converter found for type: ".concat(obj == null ? "null" : obj.getClass().getName()));
    }

    public nl7 f(Object obj) {
        nl7 nl7Var = (nl7) ((j8c) this.c).C(obj == null ? null : obj.getClass());
        if (nl7Var != null) {
            return nl7Var;
        }
        throw new IllegalArgumentException("No partial converter found for type: ".concat(obj == null ? "null" : obj.getClass().getName()));
    }

    public void g() {
        cb6 cb6Var = new cb6(this, (MediaBrowserServiceCompat) this.f);
        this.c = cb6Var;
        cb6Var.onCreate();
    }

    @Override // defpackage.k1a
    public List getCues(long j) {
        jla jlaVar = (jla) this.b;
        Map map = (Map) this.d;
        HashMap map2 = (HashMap) this.e;
        HashMap map3 = (HashMap) this.f;
        ArrayList arrayList = new ArrayList();
        jlaVar.g(j, jlaVar.f3408h, arrayList);
        TreeMap treeMap = new TreeMap();
        jlaVar.i(j, false, jlaVar.f3408h, treeMap);
        jlaVar.h(j, map, map2, jlaVar.f3408h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            android.util.Pair pair = (android.util.Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                mla mlaVar = (mla) map2.get(pair.first);
                mlaVar.getClass();
                arrayList2.add(new ax1(null, null, null, bitmapDecodeByteArray, mlaVar.c, 0, mlaVar.e, mlaVar.b, 0, Integer.MIN_VALUE, -3.4028235E38f, mlaVar.f, mlaVar.g, false, -16777216, mlaVar.j, 0.0f));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            mla mlaVar2 = (mla) map2.get(entry.getKey());
            mlaVar2.getClass();
            yw1 yw1Var = (yw1) entry.getValue();
            CharSequence charSequence = yw1Var.a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (qe2 qe2Var : (qe2[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qe2.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(qe2Var), spannableStringBuilder.getSpanEnd(qe2Var), (CharSequence) "");
            }
            for (int i3 = 0; i3 < spannableStringBuilder.length(); i3++) {
                if (spannableStringBuilder.charAt(i3) == ' ') {
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (i5 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i5) == ' ') {
                        i5++;
                    }
                    int i6 = i5 - i4;
                    if (i6 > 0) {
                        spannableStringBuilder.delete(i3, i6 + i3);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == '\n') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == ' ') {
                        spannableStringBuilder.delete(i8, i7 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length() - 1; i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    if (spannableStringBuilder.charAt(i10) == '\n') {
                        spannableStringBuilder.delete(i9, i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = mlaVar2.c;
            int i11 = mlaVar2.d;
            yw1Var.e = f;
            yw1Var.f = i11;
            yw1Var.g = mlaVar2.e;
            yw1Var.f4667h = mlaVar2.b;
            yw1Var.l = mlaVar2.f;
            float f2 = mlaVar2.f3651i;
            int i12 = mlaVar2.f3650h;
            yw1Var.k = f2;
            yw1Var.j = i12;
            yw1Var.p = mlaVar2.j;
            arrayList2.add(yw1Var.a());
        }
        return arrayList2;
    }

    @Override // defpackage.k1a
    public long getEventTime(int i2) {
        return ((long[]) this.c)[i2];
    }

    @Override // defpackage.k1a
    public int getEventTimeCount() {
        return ((long[]) this.c).length;
    }

    @Override // defpackage.k1a
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.c;
        int iA = jya.a(jArr, j, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    public void h(String str, Object obj) {
        str.getClass();
        ((LinkedHashMap) this.b).put(str, obj);
        as6 as6Var = (as6) ((LinkedHashMap) this.d).get(str);
        if (as6Var != null) {
            ((f0) as6Var).j(obj);
        }
        as6 as6Var2 = (as6) ((LinkedHashMap) this.e).get(str);
        if (as6Var2 != null) {
            ((f0) as6Var2).j(obj);
        }
    }

    public void i(fu1 fu1Var) {
        this.d = fu1Var;
    }

    public void j(List list) {
        if (list != null) {
            this.f = list;
        } else {
            j2b.o("Null binaries");
        }
    }

    public void k(x70 x70Var) {
        this.c = x70Var;
    }

    public void l(z70 z70Var) {
        this.e = z70Var;
    }

    public void m(List list) {
        this.b = list;
    }

    public String toString() {
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder("ConverterManager[");
                sb.append(((sr1[]) ((j8c) this.b).a).length);
                sb.append(" instant,");
                sb.append(((sr1[]) ((j8c) this.c).a).length);
                sb.append(" partial,");
                sb.append(((sr1[]) ((j8c) this.d).a).length);
                sb.append(" duration,");
                sb.append(((sr1[]) ((j8c) this.e).a).length);
                sb.append(" period,");
                return js1.k(sb, " interval]", ((sr1[]) ((j8c) this.f).a).length);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ x72(wm wmVar, ve veVar, xm xmVar, xm xmVar2, ve veVar2, int i2) {
        this.a = i2;
        this.b = wmVar;
        this.c = veVar;
        this.d = xmVar;
        this.e = xmVar2;
        this.f = veVar2;
    }

    public /* synthetic */ x72(byte b, int i2) {
        this.a = i2;
    }

    public x72(Map map) {
        this.a = 9;
        map.getClass();
        this.b = new LinkedHashMap(map);
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new ek1(this, 2);
    }

    public x72(jla jlaVar, HashMap map, HashMap map2, HashMap map3) {
        this.a = 10;
        this.b = jlaVar;
        this.e = map2;
        this.f = map3;
        this.d = Collections.unmodifiableMap(map);
        TreeSet treeSet = new TreeSet();
        int i2 = 0;
        jlaVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i2] = ((Long) it.next()).longValue();
            i2++;
        }
        this.c = jArr;
    }

    public x72(MotionLayout motionLayout) {
        this.a = 11;
        this.c = new ArrayList();
        this.f = new ArrayList();
        this.b = motionLayout;
    }

    public x72(LinearLayout linearLayout, TextView textView, Button button, LinearLayout linearLayout2, LinearLayout linearLayout3, Button button2) {
        this.a = 8;
        this.b = textView;
        this.c = button;
        this.d = linearLayout2;
        this.e = linearLayout3;
        this.f = button2;
    }

    public x72(Object obj, Looper looper, Looper looper2, h5a h5aVar, gf3 gf3Var) {
        this.a = 3;
        this.b = h5aVar.a(looper, null);
        this.c = h5aVar.a(looper2, null);
        this.e = obj;
        this.f = obj;
        this.d = gf3Var;
    }

    public x72(tk1 tk1Var) {
        this.a = 4;
        this.b = CollectionsKt.r0(tk1Var.a);
        this.c = CollectionsKt.r0(tk1Var.b);
        this.d = CollectionsKt.r0(tk1Var.c);
        this.e = CollectionsKt.r0(tk1Var.d);
        this.f = CollectionsKt.r0(tk1Var.e);
    }

    public x72(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.a = 7;
        this.f = mediaBrowserServiceCompat;
        this.e = mediaBrowserServiceCompat;
        this.b = new ArrayList();
    }
}
