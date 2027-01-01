package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import defpackage.dd1;
import defpackage.gf8;
import defpackage.ti7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {
    public final PackageManager a;

    public l(PackageManager packageManager) {
        this.a = packageManager;
    }

    public final List a() {
        Object objR = gf8.R(3000L, new Function0<List<? extends ti7>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl$getApplicationsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<ti7> invoke() {
                PackageManager packageManager = this.this$0.a;
                packageManager.getClass();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                installedApplications.getClass();
                List<ApplicationInfo> list = installedApplications;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                for (ApplicationInfo applicationInfo : list) {
                    applicationInfo.getClass();
                    String str = applicationInfo.packageName;
                    str.getClass();
                    arrayList.add(new ti7(str));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }

    public final List b() {
        Object objR = gf8.R(3000L, new Function0<List<? extends ti7>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl$getSystemApplicationsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<ti7> invoke() {
                int i2;
                PackageManager packageManager = this.this$0.a;
                packageManager.getClass();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                installedApplications.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = installedApplications.iterator();
                while (true) {
                    i2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ApplicationInfo applicationInfo = (ApplicationInfo) next;
                    applicationInfo.getClass();
                    String str = applicationInfo.sourceDir;
                    str.getClass();
                    if (StringsKt.M(str, "/system/", false)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ApplicationInfo applicationInfo2 = (ApplicationInfo) obj;
                    applicationInfo2.getClass();
                    String str2 = applicationInfo2.packageName;
                    str2.getClass();
                    arrayList2.add(new ti7(str2));
                }
                return arrayList2;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }
}
