package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import defpackage.bg9;
import defpackage.dd1;
import defpackage.oz;
import defpackage.tm3;
import defpackage.vm3;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class AFc1bSDK implements AFc1aSDK {

    @NotNull
    private final AFc1iSDK getMonetizationNetwork;

    public AFc1bSDK(@NotNull AFc1iSDK aFc1iSDK) {
        aFc1iSDK.getClass();
        this.getMonetizationNetwork = aFc1iSDK;
    }

    private final File getMonetizationNetwork() {
        Context context = this.getMonetizationNetwork.getRevenue;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @Nullable
    public final String AFAdRevenueData(@NotNull Throwable th, @NotNull String str) {
        String str2;
        File file;
        th.getClass();
        str.getClass();
        synchronized (this) {
            File monetizationNetwork = getMonetizationNetwork();
            str2 = null;
            if (monetizationNetwork != null) {
                file = new File(monetizationNetwork, "6.17.1");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } else {
                file = null;
            }
            if (file != null) {
                try {
                    AFc1cSDK revenue = AFd1qSDK.getRevenue(th, str);
                    String str3 = revenue.getMediationNetwork;
                    File file2 = new File(file, str3);
                    if (file2.exists()) {
                        AFc1cSDK.Companion companion = AFc1cSDK.INSTANCE;
                        AFc1cSDK monetizationNetwork2 = AFc1cSDK.Companion.getMonetizationNetwork(tm3.e(file2, Charsets.UTF_8));
                        if (monetizationNetwork2 != null) {
                            monetizationNetwork2.getMonetizationNetwork++;
                            revenue = monetizationNetwork2;
                        }
                    }
                    tm3.g(file2, revenue.AFAdRevenueData(), Charsets.UTF_8);
                    str2 = str3;
                } catch (Exception e) {
                    AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not cache exception\n " + e.getMessage(), false, 4, null);
                }
            }
        }
        return str2;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    @NotNull
    public final List<AFc1cSDK> getCurrencyIso4217Code() {
        List<AFc1cSDK> listP;
        File[] fileArrListFiles;
        ArrayList arrayList;
        synchronized (this) {
            try {
                File monetizationNetwork = getMonetizationNetwork();
                listP = null;
                if (monetizationNetwork != null && (fileArrListFiles = monetizationNetwork.listFiles()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file : fileArrListFiles) {
                        try {
                            File[] fileArrListFiles2 = file.listFiles();
                            if (fileArrListFiles2 != null) {
                                arrayList = new ArrayList();
                                for (File file2 : fileArrListFiles2) {
                                    AFc1cSDK.Companion companion = AFc1cSDK.INSTANCE;
                                    file2.getClass();
                                    AFc1cSDK monetizationNetwork2 = AFc1cSDK.Companion.getMonetizationNetwork(tm3.e(file2, Charsets.UTF_8));
                                    if (monetizationNetwork2 != null) {
                                        arrayList.add(monetizationNetwork2);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Throwable th) {
                            AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not get stored exceptions\n " + th.getMessage(), false, 4, null);
                        }
                        if (arrayList != null) {
                            arrayList2.add(arrayList);
                        }
                    }
                    listP = dd1.p(arrayList2);
                }
                if (listP == null) {
                    listP = EmptyList.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listP;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final boolean getRevenue(@NotNull String... strArr) {
        boolean zK;
        strArr.getClass();
        synchronized (this) {
            try {
                File monetizationNetwork = getMonetizationNetwork();
                zK = true;
                if (monetizationNetwork != null) {
                    if (strArr.length == 0) {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                        zK = vm3.k(monetizationNetwork);
                    } else {
                        AFg1gSDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions except for: ".concat(oz.F(strArr, ", ", null, 62)), false, 4, null);
                        File[] fileArrListFiles = monetizationNetwork.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                if (!oz.u(strArr, file.getName())) {
                                    arrayList.add(file);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                File file2 = (File) obj;
                                file2.getClass();
                                arrayList2.add(Boolean.valueOf(vm3.k(file2)));
                            }
                            Set setT0 = CollectionsKt.t0(arrayList2);
                            if (setT0.isEmpty()) {
                                setT0 = bg9.a(Boolean.TRUE);
                            }
                            Set set = setT0;
                            if (set.size() != 1 || !((Boolean) CollectionsKt.O(set)).booleanValue()) {
                                zK = false;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zK;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final int AFAdRevenueData() {
        Iterator<T> it = getCurrencyIso4217Code().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((AFc1cSDK) it.next()).getMonetizationNetwork;
        }
        return i2;
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final boolean getRevenue() {
        return getRevenue(new String[0]);
    }

    @Override // com.appsflyer.internal.AFc1aSDK
    public final void getRevenue(int i2, int i3) {
        File[] fileArrListFiles;
        synchronized (this) {
            try {
                File monetizationNetwork = getMonetizationNetwork();
                if (monetizationNetwork != null && (fileArrListFiles = monetizationNetwork.listFiles()) != null) {
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        name.getClass();
                        int mediationNetwork = AFj1aSDK.getMediationNetwork(name);
                        if (i2 > mediationNetwork || mediationNetwork > i3) {
                            arrayList.add(file);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        File file2 = (File) obj;
                        file2.getClass();
                        arrayList2.add(Boolean.valueOf(vm3.k(file2)));
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
