package defpackage;

import android.content.res.TypedArray;
import android.graphics.Color;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Log;
import com.explorestack.protobuf.Struct;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class dv9 {
    public static /* synthetic */ boolean A(AtomicReference atomicReference, rz9 rz9Var) {
        while (!atomicReference.compareAndSet(null, rz9Var)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReference atomicReference, ikb ikbVar, ikb ikbVar2) {
        while (!atomicReference.compareAndSet(ikbVar, ikbVar2)) {
            if (atomicReference.get() != ikbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReference atomicReference, Object obj) {
        ra2 ra2Var = abc.f46h;
        while (!atomicReference.compareAndSet(obj, ra2Var)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReference atomicReference, Object obj) {
        ra2 ra2Var = abc.g;
        while (!atomicReference.compareAndSet(obj, ra2Var)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static int a(int i2, int i3, List list) {
        return (list.hashCode() + i2) * i3;
    }

    public static int b(Map map, int i2, int i3) {
        return (map.hashCode() + i2) * i3;
    }

    public static Struct c(Struct struct, Struct struct2) {
        return Struct.newBuilder(struct).mergeFrom(struct2).buildPartial();
    }

    public static ClassCastException d(int i2, ArrayList arrayList) {
        arrayList.get(i2).getClass();
        return new ClassCastException();
    }

    public static ClassCastException e(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String f(int i2, String str) {
        return i2 + str;
    }

    public static String g(Uri uri, String str) {
        return str + uri;
    }

    public static String h(String str, int i2) {
        return str + i2;
    }

    public static String i(String str, int i2, String str2, String str3, Object obj) {
        String json = qc4.a.toJson(new NativeProtocol(str, i2, str2, str3, obj));
        json.getClass();
        return json;
    }

    public static String j(String str, z6a z6aVar, String str2, z6a z6aVar2) {
        return str + z6aVar + str2 + z6aVar2;
    }

    public static String k(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static String m(StringBuilder sb, List list, String str) {
        sb.append(list);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder n(int i2, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static LinkedHashMap p(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(str3, str4);
        return linkedHashMap;
    }

    public static void q(int i2, int i3, int i4, HashMap map, String str) {
        map.put(str, Integer.valueOf(Color.rgb(i2, i3, i4)));
    }

    public static void r(int i2, int i3, String str, String str2, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(i3);
        sb.append(str2);
    }

    public static void s(long j, String str, String str2) {
        rv.S(str2, str + j);
    }

    public static void t(mx3 mx3Var, cha chaVar) {
        chaVar.d(new b(mx3Var));
    }

    public static /* synthetic */ void u(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                gx8.c();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void v(String str, String str2, String str3) {
        rv.S(str3, str + str2);
    }

    public static void w(StringBuilder sb, String str, String str2) {
        sb.append(Thread.currentThread().getName());
        sb.append(str);
        Log.i(str2, sb.toString());
    }

    public static void x(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static void y(StringBuilder sb, String str, String str2, boolean z, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }

    public static /* synthetic */ boolean z(AtomicReference atomicReference, zz0 zz0Var) {
        ra2 ra2Var = abc.g;
        while (!atomicReference.compareAndSet(ra2Var, zz0Var)) {
            if (atomicReference.get() != ra2Var) {
                return false;
            }
        }
        return true;
    }
}
