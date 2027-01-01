package defpackage;

import android.os.Bundle;
import androidx.lifecycle.LifecycleDestroyedException;
import com.crazymaple.eventtracking.HeadersProvider;
import com.facebook.g;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.g1;
import com.facebook.internal.r;
import com.facebook.internal.w;
import com.facebook.j0;
import com.facebook.n0;
import com.facebook.q0;
import com.facebook.r0;
import com.facebook.s0;
import com.facebook.t0;
import com.facebook.y0;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Range;
import com.google.common.collect.f1;
import io.adjoe.joshi.JsonDataException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kd4 implements HeadersProvider, ju0, q44, ContentProgressProvider, nr4, or4, m48, r, xo1 {
    public final /* synthetic */ int a;

    public /* synthetic */ kd4(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ void a() {
        throw new LifecycleDestroyedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(int i2, Object obj, String str) {
        throw new IllegalArgumentException(str + obj + ((char) i2));
    }

    public static /* synthetic */ void e(int i2, String str) throws IOException {
        throw new IOException(str + i2);
    }

    public static /* synthetic */ void f(Object obj, Object obj2) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IOException(sb.toString());
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2) throws IOException {
        throw new IOException(str + obj + ((Object) " to ") + obj2);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void j(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void l() {
        throw new IndexOutOfBoundsException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + obj + ((char) i2)).toString());
    }

    public static /* synthetic */ void n(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void o(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new JsonDataException(sb.toString());
    }

    public static /* synthetic */ void p() {
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new AssertionError(str + obj);
    }

    public static /* synthetic */ void r(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void s(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        switch (this.a) {
            case 3:
                nk4 nk4Var = (nk4) obj;
                nk4Var.e();
                return ImmutableList.copyOf((Collection) f1.c(nk4Var.I.b, new gx8(28)));
            case 13:
                return ((Range) obj).upperBound();
            default:
                return ((Range) obj).lowerBound();
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 0);
        return bundle.getBoolean(Integer.toString(1, 36), false) ? new ki4(bundle.getBoolean(Integer.toString(2, 36), false)) : new ki4();
    }

    @Override // com.facebook.internal.r
    public void c(boolean z) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        final int i2 = 0;
        final int i3 = 1;
        switch (this.a) {
            case 15:
                if (z) {
                    synchronized (qt1.b) {
                        try {
                            j0 j0Var = j0.a;
                            if (y0.c()) {
                                nl4.E();
                            }
                            if (qt1.c == null) {
                                qt1 qt1Var = new qt1(Thread.getDefaultUncaughtExceptionHandler());
                                qt1.c = qt1Var;
                                Thread.setDefaultUncaughtExceptionHandler(qt1Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (w.b(FeatureManager$Feature.CrashShield)) {
                        c94.q = true;
                        if (y0.c() && !g1.w()) {
                            File fileB = d12.B();
                            if (fileB == null) {
                                fileArrListFiles = new File[0];
                            } else {
                                fileArrListFiles = fileB.listFiles(new tt1(7));
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                final rz4 rz4VarG = ju1.G(file);
                                if (rz4VarG.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", rz4VarG.toString());
                                        String str = q0.j;
                                        arrayList.add(g.t(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{j0.b()}, 1)), jSONObject, new n0() { // from class: lb3
                                            @Override // com.facebook.n0
                                            public final void a(t0 t0Var) {
                                                JSONObject jSONObject2;
                                                JSONObject jSONObject3;
                                                int i4 = i3;
                                                Object obj = rz4VarG;
                                                switch (i4) {
                                                    case 0:
                                                        ArrayList arrayList2 = (ArrayList) obj;
                                                        t0Var.getClass();
                                                        try {
                                                            if (t0Var.c == null && (jSONObject2 = t0Var.d) != null && jSONObject2.getBoolean("success")) {
                                                                int size = arrayList2.size();
                                                                int i5 = 0;
                                                                while (i5 < size) {
                                                                    Object obj2 = arrayList2.get(i5);
                                                                    i5++;
                                                                    d12.r(((kb3) obj2).a);
                                                                }
                                                                break;
                                                            }
                                                        } catch (JSONException unused) {
                                                            return;
                                                        }
                                                        break;
                                                    default:
                                                        rz4 rz4Var = (rz4) obj;
                                                        t0Var.getClass();
                                                        try {
                                                            if (t0Var.c == null && (jSONObject3 = t0Var.d) != null && jSONObject3.getBoolean("success")) {
                                                                d12.r(rz4Var.a);
                                                                break;
                                                            }
                                                        } catch (JSONException unused2) {
                                                            return;
                                                        }
                                                        break;
                                                }
                                            }
                                        }));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                s0 s0Var = new s0(arrayList);
                                String str2 = q0.j;
                                com.facebook.appevents.g.m(s0Var);
                                new r0(s0Var).executeOnExecutor(j0.d(), new Void[0]);
                            }
                        }
                        st1.b = true;
                    }
                    w.b(FeatureManager$Feature.ThreadCheck);
                    return;
                }
                return;
            case 16:
                if (z) {
                    j0 j0Var2 = j0.a;
                    if (!y0.c() || g1.w()) {
                        return;
                    }
                    File fileB2 = d12.B();
                    if (fileB2 == null) {
                        fileArrListFiles2 = new File[0];
                    } else {
                        fileArrListFiles2 = fileB2.listFiles(new tt1(4));
                        fileArrListFiles2.getClass();
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    for (File file2 : fileArrListFiles2) {
                        file2.getClass();
                        kb3 kb3Var = new kb3();
                        String name = file2.getName();
                        name.getClass();
                        kb3Var.a = name;
                        JSONObject jSONObjectP = d12.P(name);
                        if (jSONObjectP != null) {
                            kb3Var.c = Long.valueOf(jSONObjectP.optLong("timestamp", 0L));
                            kb3Var.b = jSONObjectP.optString("error_message", null);
                        }
                        if (kb3Var.b != null && kb3Var.c != null) {
                            arrayList2.add(kb3Var);
                        }
                    }
                    gd1.r(arrayList2, new u(26));
                    JSONArray jSONArray = new JSONArray();
                    for (int i4 = 0; i4 < arrayList2.size() && i4 < 1000; i4++) {
                        jSONArray.put(arrayList2.get(i4));
                    }
                    d12.Q("error_reports", jSONArray, new n0() { // from class: lb3
                        @Override // com.facebook.n0
                        public final void a(t0 t0Var) {
                            JSONObject jSONObject2;
                            JSONObject jSONObject3;
                            int i5 = i2;
                            Object obj = arrayList2;
                            switch (i5) {
                                case 0:
                                    ArrayList arrayList3 = (ArrayList) obj;
                                    t0Var.getClass();
                                    try {
                                        if (t0Var.c == null && (jSONObject2 = t0Var.d) != null && jSONObject2.getBoolean("success")) {
                                            int size = arrayList3.size();
                                            int i6 = 0;
                                            while (i6 < size) {
                                                Object obj2 = arrayList3.get(i6);
                                                i6++;
                                                d12.r(((kb3) obj2).a);
                                            }
                                            break;
                                        }
                                    } catch (JSONException unused2) {
                                        return;
                                    }
                                    break;
                                default:
                                    rz4 rz4Var = (rz4) obj;
                                    t0Var.getClass();
                                    try {
                                        if (t0Var.c == null && (jSONObject3 = t0Var.d) != null && jSONObject3.getBoolean("success")) {
                                            d12.r(rz4Var.a);
                                            break;
                                        }
                                    } catch (JSONException unused3) {
                                        return;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            default:
                if (z) {
                    AtomicBoolean atomicBoolean = w.a;
                    synchronized (w.class) {
                        try {
                            Set set = st1.a;
                            if (set.contains(w.class)) {
                                return;
                            }
                            try {
                                if (w.a.getAndSet(true)) {
                                    return;
                                }
                                j0 j0Var3 = j0.a;
                                if (y0.c()) {
                                    w.a();
                                }
                                int i5 = t.a;
                                if (!set.contains(t.class)) {
                                    try {
                                        t.b.scheduleWithFixedDelay(t.d, 0L, 500L, TimeUnit.MILLISECONDS);
                                    } catch (Throwable th2) {
                                        st1.a(t.class, th2);
                                    }
                                }
                                break;
                            } catch (Throwable th3) {
                                st1.a(w.class, th3);
                            }
                            return;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }

    @Override // defpackage.nr4, defpackage.or4
    public boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
        switch (this.a) {
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider
    public VideoProgressUpdate getContentProgress() {
        return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
    }

    @Override // com.crazymaple.eventtracking.HeadersProvider
    public Map getHeaders() {
        return b.d();
    }

    @Override // defpackage.m48
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public boolean mo804apply(Object obj) {
        ((px0) obj).getClass();
        return true;
    }
}
