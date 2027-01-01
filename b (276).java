package com.newleaf.app.android.victor.webReward;

import android.net.Uri;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.b46;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.fr7;
import defpackage.h9c;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.kp4;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.r32;
import defpackage.rv;
import defpackage.se7;
import defpackage.u82;
import defpackage.v57;
import defpackage.vc8;
import defpackage.z69;
import defpackage.zy5;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.coroutines.sync.Mutex;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final Lazy d = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new vc8(17));
    public static final Lazy e = kotlin.a.b(new vc8(18));
    public volatile ConcurrentHashMap a = new ConcurrentHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final kotlinx.coroutines.sync.a c = rv.a();

    public static final void a(b bVar, List list) {
        bVar.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((QueryWebRewardBean) it.next()).getH5id());
        }
        File[] fileArrListFiles = v57.i().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!arrayList.contains(file.getName()) && !bVar.q(file)) {
                    ex0.d(file);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(b bVar, ContinuationImpl continuationImpl) {
        RewardWebManager$deleteOldVersionLocalBag$1 rewardWebManager$deleteOldVersionLocalBag$1;
        Mutex mutex;
        bVar.getClass();
        if (continuationImpl instanceof RewardWebManager$deleteOldVersionLocalBag$1) {
            rewardWebManager$deleteOldVersionLocalBag$1 = (RewardWebManager$deleteOldVersionLocalBag$1) continuationImpl;
            int i2 = rewardWebManager$deleteOldVersionLocalBag$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rewardWebManager$deleteOldVersionLocalBag$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rewardWebManager$deleteOldVersionLocalBag$1 = new RewardWebManager$deleteOldVersionLocalBag$1(bVar, continuationImpl);
            }
        } else {
            rewardWebManager$deleteOldVersionLocalBag$1 = new RewardWebManager$deleteOldVersionLocalBag$1(bVar, continuationImpl);
        }
        Object obj = rewardWebManager$deleteOldVersionLocalBag$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = rewardWebManager$deleteOldVersionLocalBag$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            kotlinx.coroutines.sync.a aVar = bVar.c;
            rewardWebManager$deleteOldVersionLocalBag$1.L$0 = aVar;
            rewardWebManager$deleteOldVersionLocalBag$1.I$0 = 0;
            rewardWebManager$deleteOldVersionLocalBag$1.label = 1;
            if (aVar.a(rewardWebManager$deleteOldVersionLocalBag$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) rewardWebManager$deleteOldVersionLocalBag$1.L$0;
            kotlin.b.b(obj);
        }
        try {
            File[] fileArrListFiles = v57.i().listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            ArrayList arrayList = new ArrayList();
                            for (File file2 : fileArrListFiles2) {
                                if (!file2.isDirectory()) {
                                    arrayList.add(file2);
                                }
                            }
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                ((File) obj2).delete();
                            }
                        }
                        File[] fileArrListFiles3 = file.listFiles();
                        if (fileArrListFiles3 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (File file3 : fileArrListFiles3) {
                                if (file3.isDirectory()) {
                                    arrayList2.add(file3);
                                }
                            }
                            List<File> listI0 = CollectionsKt.i0(arrayList2, new se7(27));
                            if (listI0 != null) {
                                boolean z = true;
                                for (File file4 : listI0) {
                                    String absolutePath = file4.getAbsolutePath();
                                    absolutePath.getClass();
                                    if (g(absolutePath, EmptyCoroutineContext.INSTANCE) != null) {
                                        String name = file4.getName();
                                        name.getClass();
                                        if (!StringsKt.M(name, "temp", false)) {
                                            if (z) {
                                                z = false;
                                            } else if (!bVar.q(file4)) {
                                                ex0.d(file4);
                                            }
                                        }
                                    }
                                    if (!bVar.q(file4)) {
                                        ex0.d(file4);
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.a;
            }
            return Unit.a;
        } finally {
            mutex.b(null);
        }
    }

    public static final void c(b bVar, QueryWebRewardBean queryWebRewardBean) {
        if (queryWebRewardBean.getZipPath().length() == 0) {
            return;
        }
        Object obj = bVar.a.get(queryWebRewardBean.getH5id());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(obj, bool)) {
            return;
        }
        bVar.a.put(queryWebRewardBean.getH5id(), bool);
        h9c h9cVar = kp4.a;
        fr7 fr7Var = new fr7(21, queryWebRewardBean, bVar);
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) h9cVar.b;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(fr7Var);
        }
    }

    public static String e(String str) {
        str.getClass();
        if (StringsKt.V(str)) {
            return "";
        }
        try {
            if (StringsKt.M(str, "?", false)) {
                int iT = StringsKt.T(str, "?", 0, false, 6);
                if (!d.o(str.substring(0, iT), "/", false)) {
                    return str.substring(0, iT) + "/" + str.substring(iT);
                }
            } else if (!d.o(str, "/", false)) {
                return str.concat("/");
            }
            return str;
        } catch (Exception unused) {
            zy5.a.e("RewardWebManager", "checkUrl exception-->e");
            return str;
        }
    }

    public static void f() {
        try {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RewardWebManager$deleteAllLocalBag$1(null));
        } catch (Exception e2) {
            e2.printStackTrace();
            zy5.a.e("RewardWebManager", "deleteAllLocalBag() exception --> " + e2);
        }
    }

    public static File g(String str, CoroutineContext coroutineContext) {
        try {
            kotlinx.coroutines.c.e(coroutineContext);
            File file = new File(str);
            File file2 = new File(file, "index.html");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 != null) {
                return file2;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    kotlinx.coroutines.c.e(coroutineContext);
                    if (file3.isDirectory()) {
                        String absolutePath = file3.getAbsolutePath();
                        absolutePath.getClass();
                        File fileG = g(absolutePath, coroutineContext);
                        if (fileG != null) {
                            return fileG;
                        }
                    } else if (Intrinsics.b(file3.getName(), "index.html")) {
                        return file3;
                    }
                }
            }
            return null;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            zy5.a.g("RewardWebManager", e3);
            return null;
        }
    }

    public static String h(String str, String str2, CoroutineContext coroutineContext) {
        kotlinx.coroutines.c.e(coroutineContext);
        List<String> listI = cd1.i(str, str2);
        if (!(listI instanceof Collection) || !listI.isEmpty()) {
            for (String str3 : listI) {
                if (StringsKt.V(str3) || str3.equals(".") || str3.equals("..")) {
                    return null;
                }
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    char cCharAt = str3.charAt(i2);
                    if (cCharAt == '/' || cCharAt == '\\' || cCharAt == 0) {
                        return null;
                    }
                }
            }
        }
        File file = new File(new File(v57.i(), str), str2);
        if (!file.isDirectory()) {
            return null;
        }
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        File fileG = g(absolutePath, coroutineContext);
        if (fileG != null) {
            return fileG.getAbsolutePath();
        }
        return null;
    }

    public static String i(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (StringsKt.V(str2)) {
            return "";
        }
        try {
            String strE = e(str2);
            return strE + (StringsKt.M(strE, "?", false) ? "&" : "?") + j(strE, str3, str, z);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            zy5.a.g("RewardWebManager", e3);
            return str2;
        }
    }

    public static String j(String str, String str2, String str3, boolean z) {
        boolean zM = StringsKt.M(str, "appEntry=", false);
        boolean zM2 = StringsKt.M(str, "activity_id=", false);
        StringBuilder sb = new StringBuilder("rsApp=1");
        sb.append("&lang=".concat(r32.s()));
        if (z) {
            sb.append("&statusBarHeight=" + ((int) z69.o(z69.b)));
        }
        if (str2.length() > 0 && !zM) {
            sb.append("&appEntry=".concat(str2));
        }
        if (str3.length() > 0 && !zM2) {
            sb.append("&activity_id=".concat(str3));
        }
        return sb.toString();
    }

    public static /* synthetic */ String l(b bVar, String str, String str2, int i2) {
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        return bVar.k(str, str2, true);
    }

    public static void m(b bVar, String str, String str2, String str3, String str4, Function1 function1, int i2) {
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        String str5 = str4;
        bVar.getClass();
        str2.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        pa2 pa2Var = ow2.a;
        com.newleaf.app.android.victor.util.c.b(b46.a, null, new RewardWebManager$getUseUrl$1(function1, bVar, str, str2, str3, str5, true, null), 5);
    }

    public static /* synthetic */ Object o(b bVar, String str, String str2, String str3, String str4, ContinuationImpl continuationImpl, int i2) {
        if ((i2 & 8) != 0) {
            str4 = "";
        }
        return bVar.n(str, str2, str3, str4, true, continuationImpl);
    }

    public static void s(b bVar, int i2, QueryWebRewardBean queryWebRewardBean, String str, Integer num, String str2, String str3, int i3) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        if ((i3 & 16) != 0) {
            str2 = "";
        }
        if ((i3 & 32) != 0) {
            str3 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("zipUrl", str);
        linkedHashMap.put("h5Id", queryWebRewardBean.getH5id());
        linkedHashMap.put("version", queryWebRewardBean.getVersion());
        linkedHashMap.put(Keys.Auth.LANGUAGE, r32.s());
        linkedHashMap.put("errorType", Integer.valueOf(i2));
        if (num == null) {
            num = Integer.valueOf(ji1.v() ? -1 : -2);
        }
        linkedHashMap.put("errorCore", num);
        linkedHashMap.put("errorInfo", str2);
        linkedHashMap.put("errorMd5", str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("_err_code", "-99001");
        linkedHashMap2.put("_err_info", qc4.a.toJson(linkedHashMap));
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_error_log", "", linkedHashMap2);
    }

    public final void d() {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new RewardWebManager$checkUpdate$1(null), new RewardWebManager$checkUpdate$2(this, null));
    }

    public final String k(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return t("", str, "", str2, z, EmptyCoroutineContext.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object n(String str, String str2, String str3, String str4, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        RewardWebManager$getUseUrlAsync$1 rewardWebManager$getUseUrlAsync$1;
        String str5;
        String str6;
        Object obj;
        String str7;
        boolean z2;
        String str8;
        if (continuationImpl instanceof RewardWebManager$getUseUrlAsync$1) {
            rewardWebManager$getUseUrlAsync$1 = (RewardWebManager$getUseUrlAsync$1) continuationImpl;
            int i2 = rewardWebManager$getUseUrlAsync$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rewardWebManager$getUseUrlAsync$1.label = i2 - Integer.MIN_VALUE;
            } else {
                rewardWebManager$getUseUrlAsync$1 = new RewardWebManager$getUseUrlAsync$1(this, continuationImpl);
            }
        } else {
            rewardWebManager$getUseUrlAsync$1 = new RewardWebManager$getUseUrlAsync$1(this, continuationImpl);
        }
        Object obj2 = rewardWebManager$getUseUrlAsync$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = rewardWebManager$getUseUrlAsync$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj2);
            str5 = str;
            str6 = str2;
            RewardWebManager$getUseUrlAsync$resolvedUrl$1 rewardWebManager$getUseUrlAsync$resolvedUrl$1 = new RewardWebManager$getUseUrlAsync$resolvedUrl$1(this, str5, str6, str3, str4, z, null);
            rewardWebManager$getUseUrlAsync$1.L$0 = str5;
            rewardWebManager$getUseUrlAsync$1.L$1 = str6;
            rewardWebManager$getUseUrlAsync$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            rewardWebManager$getUseUrlAsync$1.L$3 = str4;
            rewardWebManager$getUseUrlAsync$1.Z$0 = z;
            rewardWebManager$getUseUrlAsync$1.label = 1;
            Object objK = kotlinx.coroutines.c.k(2000L, rewardWebManager$getUseUrlAsync$resolvedUrl$1, rewardWebManager$getUseUrlAsync$1);
            if (objK != coroutine_suspended) {
                obj = objK;
                str7 = str4;
                z2 = z;
                str8 = str3;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj2);
            return obj2;
        }
        boolean z3 = rewardWebManager$getUseUrlAsync$1.Z$0;
        String str9 = (String) rewardWebManager$getUseUrlAsync$1.L$3;
        String str10 = (String) rewardWebManager$getUseUrlAsync$1.L$2;
        String str11 = (String) rewardWebManager$getUseUrlAsync$1.L$1;
        String str12 = (String) rewardWebManager$getUseUrlAsync$1.L$0;
        kotlin.b.b(obj2);
        obj = obj2;
        str8 = str10;
        str6 = str11;
        str7 = str9;
        str5 = str12;
        z2 = z3;
        String str13 = (String) obj;
        if (str13 != null) {
            return str13;
        }
        zy5.a.h("RewardWebManager", "resolve web url timeout, use online url");
        pa2 pa2Var = ow2.a;
        u82 u82Var = u82.b;
        RewardWebManager$getUseUrlAsync$2 rewardWebManager$getUseUrlAsync$2 = new RewardWebManager$getUseUrlAsync$2(this, str5, str6, str7, z2, null);
        rewardWebManager$getUseUrlAsync$1.L$0 = SpillingKt.nullOutSpilledVariable(str5);
        rewardWebManager$getUseUrlAsync$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
        rewardWebManager$getUseUrlAsync$1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
        rewardWebManager$getUseUrlAsync$1.L$3 = SpillingKt.nullOutSpilledVariable(str7);
        rewardWebManager$getUseUrlAsync$1.L$4 = SpillingKt.nullOutSpilledVariable(str13);
        rewardWebManager$getUseUrlAsync$1.Z$0 = z2;
        rewardWebManager$getUseUrlAsync$1.label = 2;
        Object objS = ki1.S(u82Var, rewardWebManager$getUseUrlAsync$2, rewardWebManager$getUseUrlAsync$1);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }

    public final void p() {
        try {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new RewardWebManager$init$1(this, null));
        } catch (Exception e2) {
            e2.printStackTrace();
            zy5.a.e("RewardWebManager", "init() exception --> " + e2);
        }
    }

    public final boolean q(File file) {
        boolean z;
        String strI = do3.i(file.getAbsolutePath(), File.separator);
        synchronized (this.b) {
            try {
                Set setKeySet = this.b.keySet();
                z = false;
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (d.y((String) it.next(), strI, false)) {
                            z = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void r(String str) {
        str.getClass();
        synchronized (this.b) {
            try {
                Integer num = (Integer) this.b.get(str);
                if (num != null) {
                    int iIntValue = num.intValue();
                    LinkedHashMap linkedHashMap = this.b;
                    if (iIntValue > 1) {
                        linkedHashMap.put(str, Integer.valueOf(iIntValue - 1));
                        Unit unit = Unit.a;
                    } else {
                        linkedHashMap.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String t(String str, String str2, String str3, String str4, boolean z, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContext2;
        String strI;
        try {
            try {
                String strE = e(str2);
                coroutineContext2 = coroutineContext;
                try {
                    String strH = h(str, str3, coroutineContext2);
                    kotlinx.coroutines.c.e(coroutineContext2);
                    if (strH == null || strH.length() == 0) {
                        if (!StringsKt.V(str)) {
                            d();
                        }
                        strH = strE;
                    }
                    String strConcat = "";
                    if (strH.length() == 0) {
                        zy5.a.h("RewardWebManager", "getUseUrl(h5Id:" + str + ", url:" + strE + ", version:" + str3 + "), return empty");
                        return "";
                    }
                    if (d.y(strH, "https", false) || d.y(strH, HttpHost.DEFAULT_SCHEME_NAME, false)) {
                        strI = i(str, strE, str4, z);
                    } else {
                        int iT = StringsKt.T(strE, "?", 0, false, 6);
                        String strSubstring = iT != -1 ? strE.substring(iT + 1) : "";
                        if (strSubstring.length() != 0) {
                            strConcat = strSubstring.concat("&");
                        }
                        strI = Uri.fromFile(new File(strH)) + "?" + strConcat + j(strE, str4, str, z);
                    }
                    zy5.a.f("RewardWebManager", "getUseUrl(h5Id:" + str + ", url:" + strE + ", version:" + str3 + "), return " + strI);
                    kotlinx.coroutines.c.e(coroutineContext2);
                    return strI;
                } catch (Exception e2) {
                    e = e2;
                    zy5.a.g("RewardWebManager", e);
                    kotlinx.coroutines.c.e(coroutineContext2);
                    return i(str, str2, str4, z);
                }
            } catch (Exception e3) {
                e = e3;
                coroutineContext2 = coroutineContext;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final void u(File file, QueryWebRewardBean queryWebRewardBean, String str) {
        ?? r7;
        zy5 zy5Var = zy5.a;
        queryWebRewardBean.getMd5();
        Objects.toString(file);
        File fileI = v57.i();
        String h5id = queryWebRewardBean.getH5id();
        String str2 = File.separator;
        File file2 = new File(fileI, dv9.k(h5id, str2, queryWebRewardBean.getVersion(), "-temp"));
        try {
            String strZ = bh7.z(file);
            boolean zB = Intrinsics.b(strZ, queryWebRewardBean.getMd5());
            try {
                if (!zB) {
                    if (strZ == null) {
                        strZ = "";
                    }
                    s(this, 2, queryWebRewardBean, str, null, null, strZ, 24);
                    zy5Var.e("RewardWebManager", "md5 verify fail, delete file-->" + ex0.d(file));
                    return;
                }
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                rv.u0(file, file2);
                ex0.d(file);
                file2.toString();
                String absolutePath = file2.getAbsolutePath();
                absolutePath.getClass();
                if (g(absolutePath, EmptyCoroutineContext.INSTANCE) == null) {
                    s(this, 4, queryWebRewardBean, str, null, "index.html == null", null, 40);
                    zy5Var.e("RewardWebManager", "unzip directory no contains index.html, delete file-->" + ex0.d(file2));
                    return;
                }
                File file3 = new File(v57.i(), queryWebRewardBean.getH5id() + str2 + queryWebRewardBean.getVersion());
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                zy5Var.f("RewardWebManager", "version-temp rename to version -->" + file2.renameTo(file3));
                return;
            } catch (Exception e2) {
                e = e2;
                r7 = zB;
            }
        } catch (Exception e3) {
            e = e3;
            r7 = file;
        }
        e.printStackTrace();
        zy5 zy5Var2 = zy5.a;
        zy5Var2.e("RewardWebManager", "verify exception-->" + e);
        s(this, 3, queryWebRewardBean, str, null, e.toString(), null, 40);
        zy5Var2.e("RewardWebManager", "verify exception, delete zip file-->" + ex0.d(r7) + ", delete unZip file-->" + ex0.d(file2));
    }
}
