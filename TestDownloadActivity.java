package com.reelshort.test;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.cmsrn.bundle.f;
import com.newleaf.app.android.victor.download.d;
import com.reelshort.test.TestDownloadActivity;
import defpackage.au0;
import defpackage.do3;
import defpackage.dv9;
import defpackage.fz2;
import defpackage.gz2;
import defpackage.jc7;
import defpackage.jg8;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.l7;
import defpackage.n07;
import defpackage.t07;
import defpackage.x57;
import defpackage.zy5;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/reelshort/test/TestDownloadActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ll7;", "Lx57;", "<init>", "()V", "StartMode", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TestDownloadActivity extends BaseVMActivity<l7, x57> {
    public static final /* synthetic */ int U = 0;
    public final String E;
    public final String F;
    public final LinkedHashSet G;
    public final LinkedHashMap H;
    public final LinkedHashMap I;
    public final LinkedHashSet J;
    public final LinkedHashSet K;
    public final LinkedHashSet L;
    public final LinkedHashMap M;
    public final ArrayList N;
    public final SimpleDateFormat O;
    public n07 P;
    public final a Q;
    public gz2 R;
    public int S;
    public StartMode T;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/reelshort/test/TestDownloadActivity$StartMode;", "", "QUEUE", "FRONT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartMode {
        public static final StartMode FRONT;
        public static final StartMode QUEUE;
        public static final /* synthetic */ StartMode[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            StartMode startMode = new StartMode("QUEUE", 0);
            QUEUE = startMode;
            StartMode startMode2 = new StartMode("FRONT", 1);
            FRONT = startMode2;
            StartMode[] startModeArr = {startMode, startMode2};
            a = startModeArr;
            b = kotlin.enums.a.a(startModeArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static StartMode valueOf(String str) {
            return (StartMode) Enum.valueOf(StartMode.class, str);
        }

        public static StartMode[] values() {
            return (StartMode[]) a.clone();
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.reelshort.test.a] */
    public TestDownloadActivity() {
        super(0);
        this.E = "https://v-mps.crazymaplestudios.com/images/7bff6cc0-689c-11f1-8830-0173053dfe01.zip";
        this.F = "59b1e7cdbeb7cfa557d199ca6ab4f2d1";
        this.G = new LinkedHashSet();
        this.H = new LinkedHashMap();
        this.I = new LinkedHashMap();
        this.J = new LinkedHashSet();
        this.K = new LinkedHashSet();
        this.L = new LinkedHashSet();
        this.M = new LinkedHashMap();
        this.N = new ArrayList();
        this.O = new SimpleDateFormat("HH:mm:ss", Locale.US);
        this.Q = new jc7() { // from class: com.reelshort.test.a
            @Override // defpackage.jc7
            public final void onChanged(Object obj) throws Throwable {
                n07 n07Var = (n07) obj;
                int i2 = TestDownloadActivity.U;
                n07Var.getClass();
                boolean z = n07Var.b;
                TestDownloadActivity testDownloadActivity = this.a;
                LinkedHashSet linkedHashSet = testDownloadActivity.J;
                LinkedHashMap linkedHashMap = testDownloadActivity.H;
                LinkedHashSet linkedHashSet2 = testDownloadActivity.L;
                n07 n07Var2 = testDownloadActivity.P;
                testDownloadActivity.P = n07Var;
                if (n07Var2 != null && n07Var2.b == z && Intrinsics.b(n07Var2.a, n07Var.a)) {
                    return;
                }
                int i3 = 0;
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = linkedHashSet2.iterator();
                    while (it.hasNext()) {
                        gz2 gz2Var = (gz2) linkedHashMap.get((String) it.next());
                        if (gz2Var != null) {
                            arrayList.add(gz2Var);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    linkedHashSet2.clear();
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj2 = arrayList.get(i3);
                        i3++;
                        gz2 gz2Var2 = (gz2) obj2;
                        String str = gz2Var2.a;
                        linkedHashSet.remove(str);
                        testDownloadActivity.M.remove(str);
                        TestDownloadActivity.StartMode startMode = (TestDownloadActivity.StartMode) testDownloadActivity.I.get(str);
                        if (startMode == null) {
                            startMode = TestDownloadActivity.StartMode.QUEUE;
                        }
                        testDownloadActivity.K("网络恢复续传 ".concat(TestDownloadActivity.O(gz2Var2)));
                        testDownloadActivity.N(startMode, gz2Var2, "网络恢复续传");
                    }
                    return;
                }
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : collectionValues) {
                    gz2 gz2Var3 = (gz2) obj3;
                    if (!linkedHashSet.contains(gz2Var3.a) && !testDownloadActivity.K.contains(gz2Var3.a)) {
                        arrayList2.add(obj3);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    gz2 gz2Var4 = (gz2) obj4;
                    linkedHashSet2.add(gz2Var4.a);
                    Lazy lazy = d.a;
                    d.a(gz2Var4.a);
                }
                testDownloadActivity.Q("网络断开，已停止下载");
                testDownloadActivity.K("网络断开，停止 " + arrayList2.size() + " 个任务并等待恢复");
            }
        };
        this.T = StartMode.QUEUE;
    }

    public static String L(long j) {
        double d = j;
        if (d >= 1048576.0d) {
            return String.format(Locale.US, "%.2f MB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1048576.0d)}, 1));
        }
        if (d >= 1024.0d) {
            return String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
        }
        return j + " B";
    }

    public static String O(gz2 gz2Var) {
        Object obj = gz2Var.e;
        au0 au0Var = obj instanceof au0 ? (au0) obj : null;
        String str = au0Var != null ? au0Var.c : null;
        if (str == null) {
            str = "";
        }
        return StringsKt.V(str) ? "unknown" : str;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_download_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((l7) C()).y.v.setText("FileDownloader 测试");
        final int i2 = 4;
        ((l7) C()).y.r.setVisibility(4);
        final int i3 = 0;
        ((l7) C()).y.q.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i4 = i3;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = TestDownloadActivity.U;
                        testDownloadActivity.finish();
                        break;
                    case 1:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var == null) {
                            testDownloadActivity.Q("暂无可暂停任务");
                        } else {
                            String str = gz2Var.a;
                            testDownloadActivity.K.add(str);
                            testDownloadActivity.L.remove(str);
                            d.a(str);
                            testDownloadActivity.Q(jl5.i("已暂停: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("暂停当前任务 " + TestDownloadActivity.O(gz2Var) + "，已保留断点文件");
                        }
                        break;
                    case 2:
                        int i6 = TestDownloadActivity.U;
                        d.e("external");
                        testDownloadActivity.Q("队列已暂停");
                        testDownloadActivity.K("暂停串行队列，新加入的队列任务会等待恢复");
                        break;
                    case 3:
                        int i7 = TestDownloadActivity.U;
                        d.f("external");
                        testDownloadActivity.Q("队列已恢复");
                        testDownloadActivity.K("恢复串行队列，队列中的任务会继续调度");
                        break;
                    default:
                        LinkedHashSet linkedHashSet = testDownloadActivity.G;
                        LinkedHashMap linkedHashMap = testDownloadActivity.H;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        for (String str2 : setKeySet) {
                            Lazy lazy = d.a;
                            str2.getClass();
                            d.a(str2);
                        }
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            vm3.k(f.h((au0) it.next()));
                        }
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        testDownloadActivity.I.clear();
                        testDownloadActivity.J.clear();
                        testDownloadActivity.K.clear();
                        testDownloadActivity.L.clear();
                        testDownloadActivity.M.clear();
                        testDownloadActivity.R = null;
                        testDownloadActivity.P(0L, 0L);
                        testDownloadActivity.Q("已取消并清理下载文件");
                        testDownloadActivity.K("清理已创建的测试下载目录");
                        break;
                }
            }
        });
        ((l7) C()).x.setText(this.E);
        Q("等待下载");
        P(0L, 0L);
        ((l7) C()).r.setOnClickListener(new View.OnClickListener(this) { // from class: com.reelshort.test.b
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i4 = i3;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.QUEUE, "加入下载队列");
                        break;
                    case 1:
                        int i6 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.FRONT, "前台抢占");
                        break;
                    default:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var != null) {
                            String str = gz2Var.a;
                            testDownloadActivity.K.remove(str);
                            testDownloadActivity.L.remove(str);
                            testDownloadActivity.J.remove(str);
                            testDownloadActivity.M.remove(str);
                            testDownloadActivity.Q(jl5.i("手动继续: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("手动继续 " + TestDownloadActivity.O(gz2Var) + "，按上一次模式重新提交任务");
                            TestDownloadActivity.StartMode startMode = (TestDownloadActivity.StartMode) testDownloadActivity.I.get(str);
                            if (startMode == null) {
                                startMode = testDownloadActivity.T;
                            }
                            testDownloadActivity.N(startMode, gz2Var, "手动继续");
                        } else {
                            testDownloadActivity.Q("暂无可继续任务");
                        }
                        break;
                }
            }
        });
        final int i4 = 1;
        ((l7) C()).w.setOnClickListener(new View.OnClickListener(this) { // from class: com.reelshort.test.b
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i5 = i4;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.QUEUE, "加入下载队列");
                        break;
                    case 1:
                        int i7 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.FRONT, "前台抢占");
                        break;
                    default:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var != null) {
                            String str = gz2Var.a;
                            testDownloadActivity.K.remove(str);
                            testDownloadActivity.L.remove(str);
                            testDownloadActivity.J.remove(str);
                            testDownloadActivity.M.remove(str);
                            testDownloadActivity.Q(jl5.i("手动继续: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("手动继续 " + TestDownloadActivity.O(gz2Var) + "，按上一次模式重新提交任务");
                            TestDownloadActivity.StartMode startMode = (TestDownloadActivity.StartMode) testDownloadActivity.I.get(str);
                            if (startMode == null) {
                                startMode = testDownloadActivity.T;
                            }
                            testDownloadActivity.N(startMode, gz2Var, "手动继续");
                        } else {
                            testDownloadActivity.Q("暂无可继续任务");
                        }
                        break;
                }
            }
        });
        ((l7) C()).s.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i5 = i4;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = TestDownloadActivity.U;
                        testDownloadActivity.finish();
                        break;
                    case 1:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var == null) {
                            testDownloadActivity.Q("暂无可暂停任务");
                        } else {
                            String str = gz2Var.a;
                            testDownloadActivity.K.add(str);
                            testDownloadActivity.L.remove(str);
                            d.a(str);
                            testDownloadActivity.Q(jl5.i("已暂停: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("暂停当前任务 " + TestDownloadActivity.O(gz2Var) + "，已保留断点文件");
                        }
                        break;
                    case 2:
                        int i7 = TestDownloadActivity.U;
                        d.e("external");
                        testDownloadActivity.Q("队列已暂停");
                        testDownloadActivity.K("暂停串行队列，新加入的队列任务会等待恢复");
                        break;
                    case 3:
                        int i8 = TestDownloadActivity.U;
                        d.f("external");
                        testDownloadActivity.Q("队列已恢复");
                        testDownloadActivity.K("恢复串行队列，队列中的任务会继续调度");
                        break;
                    default:
                        LinkedHashSet linkedHashSet = testDownloadActivity.G;
                        LinkedHashMap linkedHashMap = testDownloadActivity.H;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        for (String str2 : setKeySet) {
                            Lazy lazy = d.a;
                            str2.getClass();
                            d.a(str2);
                        }
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            vm3.k(f.h((au0) it.next()));
                        }
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        testDownloadActivity.I.clear();
                        testDownloadActivity.J.clear();
                        testDownloadActivity.K.clear();
                        testDownloadActivity.L.clear();
                        testDownloadActivity.M.clear();
                        testDownloadActivity.R = null;
                        testDownloadActivity.P(0L, 0L);
                        testDownloadActivity.Q("已取消并清理下载文件");
                        testDownloadActivity.K("清理已创建的测试下载目录");
                        break;
                }
            }
        });
        final int i5 = 2;
        ((l7) C()).u.setOnClickListener(new View.OnClickListener(this) { // from class: com.reelshort.test.b
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i6 = i5;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.QUEUE, "加入下载队列");
                        break;
                    case 1:
                        int i8 = TestDownloadActivity.U;
                        testDownloadActivity.M(TestDownloadActivity.StartMode.FRONT, "前台抢占");
                        break;
                    default:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var != null) {
                            String str = gz2Var.a;
                            testDownloadActivity.K.remove(str);
                            testDownloadActivity.L.remove(str);
                            testDownloadActivity.J.remove(str);
                            testDownloadActivity.M.remove(str);
                            testDownloadActivity.Q(jl5.i("手动继续: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("手动继续 " + TestDownloadActivity.O(gz2Var) + "，按上一次模式重新提交任务");
                            TestDownloadActivity.StartMode startMode = (TestDownloadActivity.StartMode) testDownloadActivity.I.get(str);
                            if (startMode == null) {
                                startMode = testDownloadActivity.T;
                            }
                            testDownloadActivity.N(startMode, gz2Var, "手动继续");
                        } else {
                            testDownloadActivity.Q("暂无可继续任务");
                        }
                        break;
                }
            }
        });
        ((l7) C()).t.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i6 = i5;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = TestDownloadActivity.U;
                        testDownloadActivity.finish();
                        break;
                    case 1:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var == null) {
                            testDownloadActivity.Q("暂无可暂停任务");
                        } else {
                            String str = gz2Var.a;
                            testDownloadActivity.K.add(str);
                            testDownloadActivity.L.remove(str);
                            d.a(str);
                            testDownloadActivity.Q(jl5.i("已暂停: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("暂停当前任务 " + TestDownloadActivity.O(gz2Var) + "，已保留断点文件");
                        }
                        break;
                    case 2:
                        int i8 = TestDownloadActivity.U;
                        d.e("external");
                        testDownloadActivity.Q("队列已暂停");
                        testDownloadActivity.K("暂停串行队列，新加入的队列任务会等待恢复");
                        break;
                    case 3:
                        int i9 = TestDownloadActivity.U;
                        d.f("external");
                        testDownloadActivity.Q("队列已恢复");
                        testDownloadActivity.K("恢复串行队列，队列中的任务会继续调度");
                        break;
                    default:
                        LinkedHashSet linkedHashSet = testDownloadActivity.G;
                        LinkedHashMap linkedHashMap = testDownloadActivity.H;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        for (String str2 : setKeySet) {
                            Lazy lazy = d.a;
                            str2.getClass();
                            d.a(str2);
                        }
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            vm3.k(f.h((au0) it.next()));
                        }
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        testDownloadActivity.I.clear();
                        testDownloadActivity.J.clear();
                        testDownloadActivity.K.clear();
                        testDownloadActivity.L.clear();
                        testDownloadActivity.M.clear();
                        testDownloadActivity.R = null;
                        testDownloadActivity.P(0L, 0L);
                        testDownloadActivity.Q("已取消并清理下载文件");
                        testDownloadActivity.K("清理已创建的测试下载目录");
                        break;
                }
            }
        });
        final int i6 = 3;
        ((l7) C()).v.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i7 = i6;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = TestDownloadActivity.U;
                        testDownloadActivity.finish();
                        break;
                    case 1:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var == null) {
                            testDownloadActivity.Q("暂无可暂停任务");
                        } else {
                            String str = gz2Var.a;
                            testDownloadActivity.K.add(str);
                            testDownloadActivity.L.remove(str);
                            d.a(str);
                            testDownloadActivity.Q(jl5.i("已暂停: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("暂停当前任务 " + TestDownloadActivity.O(gz2Var) + "，已保留断点文件");
                        }
                        break;
                    case 2:
                        int i9 = TestDownloadActivity.U;
                        d.e("external");
                        testDownloadActivity.Q("队列已暂停");
                        testDownloadActivity.K("暂停串行队列，新加入的队列任务会等待恢复");
                        break;
                    case 3:
                        int i10 = TestDownloadActivity.U;
                        d.f("external");
                        testDownloadActivity.Q("队列已恢复");
                        testDownloadActivity.K("恢复串行队列，队列中的任务会继续调度");
                        break;
                    default:
                        LinkedHashSet linkedHashSet = testDownloadActivity.G;
                        LinkedHashMap linkedHashMap = testDownloadActivity.H;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        for (String str2 : setKeySet) {
                            Lazy lazy = d.a;
                            str2.getClass();
                            d.a(str2);
                        }
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            vm3.k(f.h((au0) it.next()));
                        }
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        testDownloadActivity.I.clear();
                        testDownloadActivity.J.clear();
                        testDownloadActivity.K.clear();
                        testDownloadActivity.L.clear();
                        testDownloadActivity.M.clear();
                        testDownloadActivity.R = null;
                        testDownloadActivity.P(0L, 0L);
                        testDownloadActivity.Q("已取消并清理下载文件");
                        testDownloadActivity.K("清理已创建的测试下载目录");
                        break;
                }
            }
        });
        ((l7) C()).q.setOnClickListener(new View.OnClickListener(this) { // from class: w8a
            public final /* synthetic */ TestDownloadActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                int i7 = i2;
                TestDownloadActivity testDownloadActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = TestDownloadActivity.U;
                        testDownloadActivity.finish();
                        break;
                    case 1:
                        gz2 gz2Var = testDownloadActivity.R;
                        if (gz2Var == null) {
                            testDownloadActivity.Q("暂无可暂停任务");
                        } else {
                            String str = gz2Var.a;
                            testDownloadActivity.K.add(str);
                            testDownloadActivity.L.remove(str);
                            d.a(str);
                            testDownloadActivity.Q(jl5.i("已暂停: ", gz2Var.c, " (", TestDownloadActivity.O(gz2Var), ")"));
                            testDownloadActivity.K("暂停当前任务 " + TestDownloadActivity.O(gz2Var) + "，已保留断点文件");
                        }
                        break;
                    case 2:
                        int i9 = TestDownloadActivity.U;
                        d.e("external");
                        testDownloadActivity.Q("队列已暂停");
                        testDownloadActivity.K("暂停串行队列，新加入的队列任务会等待恢复");
                        break;
                    case 3:
                        int i10 = TestDownloadActivity.U;
                        d.f("external");
                        testDownloadActivity.Q("队列已恢复");
                        testDownloadActivity.K("恢复串行队列，队列中的任务会继续调度");
                        break;
                    default:
                        LinkedHashSet linkedHashSet = testDownloadActivity.G;
                        LinkedHashMap linkedHashMap = testDownloadActivity.H;
                        Set<String> setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        for (String str2 : setKeySet) {
                            Lazy lazy = d.a;
                            str2.getClass();
                            d.a(str2);
                        }
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            vm3.k(f.h((au0) it.next()));
                        }
                        linkedHashSet.clear();
                        linkedHashMap.clear();
                        testDownloadActivity.I.clear();
                        testDownloadActivity.J.clear();
                        testDownloadActivity.K.clear();
                        testDownloadActivity.L.clear();
                        testDownloadActivity.M.clear();
                        testDownloadActivity.R = null;
                        testDownloadActivity.P(0L, 0L);
                        testDownloadActivity.Q("已取消并清理下载文件");
                        testDownloadActivity.K("清理已创建的测试下载目录");
                        break;
                }
            }
        });
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        try {
            t07.c(applicationContext);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        t07.f.observeForever(this.Q);
        K("默认测试文件 MD5: " + this.F);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    public final void K(String str) {
        String str2 = this.O.format(Long.valueOf(System.currentTimeMillis())) + "  " + str;
        ArrayList arrayList = this.N;
        arrayList.add(str2);
        if (arrayList.size() > 80) {
            arrayList.remove(0);
        }
        ((l7) C()).A.setText(CollectionsKt.U(arrayList, "\n", null, null, null, 62));
    }

    public final void M(StartMode startMode, String str) throws Throwable {
        String string;
        Editable text = ((l7) C()).x.getText();
        String string2 = (text == null || (string = text.toString()) == null) ? null : StringsKt.x0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        if (StringsKt.V(string2)) {
            string2 = this.E;
        }
        this.S++;
        String strH = dv9.h("1.0.", this.S);
        au0 au0Var = new au0("test", "download", strH);
        this.G.add(au0Var);
        int iS = StringsKt.S(string2, '#', 0, 6);
        String strSubstring = iS >= 0 ? string2.substring(0, iS) : string2;
        String strK = do3.k(strSubstring, StringsKt.M(strSubstring, "?", false) ? "&" : "?", "cmsrn_test_version=", strH, iS >= 0 ? string2.substring(iS) : "");
        File fileH = f.h(au0Var);
        gz2 gz2Var = new gz2(strK, fileH, "bundle.tmp", 0, au0Var);
        this.R = gz2Var;
        this.T = startMode;
        this.H.put(strK, gz2Var);
        this.I.put(strK, startMode);
        this.J.remove(strK);
        this.K.remove(strK);
        this.L.remove(strK);
        this.M.remove(strK);
        Q(str + ": bundle.tmp (" + O(gz2Var) + ")");
        P(0L, 0L);
        K(do3.k(str, " ", O(gz2Var), " -> ", strK));
        K("下载目录 " + O(gz2Var) + " -> " + fileH.getAbsolutePath());
        N(startMode, gz2Var, str);
    }

    public final void N(StartMode startMode, gz2 gz2Var, String str) throws Throwable {
        fz2 fz2Var = new fz2(this, str);
        int i2 = c.$EnumSwitchMapping$0[startMode.ordinal()];
        if (i2 == 1) {
            d.b(gz2Var, fz2Var);
            return;
        }
        if (i2 != 2) {
            l2c.g();
            return;
        }
        Lazy lazy = d.a;
        gz2Var.getClass();
        zy5.a.f("CMSRN-FileDownloader", "startNow " + d.d(gz2Var) + " listener=true");
        d.c().l(gz2Var, fz2Var);
    }

    public final void P(long j, long j2) {
        if (j < 0) {
            j = 0;
        }
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= 0) {
            ((l7) C()).z.setIndeterminate(j > 0);
            ((l7) C()).z.setProgress(0);
            ((l7) C()).B.setText("0%  " + L(j) + " / 未知大小");
            return;
        }
        int iE = (int) jg8.e((100 * j) / j2, 0L, 100L);
        ((l7) C()).z.setIndeterminate(false);
        ((l7) C()).z.setProgress(iE);
        ((l7) C()).B.setText(iE + "%  " + L(j) + " / " + L(j2));
    }

    public final void Q(String str) {
        ((l7) C()).C.setText(str);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        t07.f.removeObserver(this.Q);
        super.onDestroy();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
