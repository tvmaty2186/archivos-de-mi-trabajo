package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;
import defpackage.gf8;
import defpackage.mt1;
import defpackage.tm3;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$abiType$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str = Build.SUPPORTED_ABIS[0];
                str.getClass();
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final int b() {
        Object objR = gf8.R(1000L, new Function0<Integer>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$coresCount$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                Runtime runtime = Runtime.getRuntime();
                runtime.getClass();
                return Integer.valueOf(runtime.availableProcessors());
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = 0;
        }
        return ((Number) objR).intValue();
    }

    public final Map c() {
        Object objR = gf8.R(1000L, new Function0<Map<String, ? extends String>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$cpuInfo$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, String> invoke() {
                this.this$0.getClass();
                HashMap map = new HashMap();
                Scanner scanner = new Scanner(new File("/proc/cpuinfo"));
                while (scanner.hasNextLine()) {
                    String strNextLine = scanner.nextLine();
                    strNextLine.getClass();
                    List listSplit$default = StringsKt__StringsKt.split$default(strNextLine, new String[]{": "}, false, 0, 6, null);
                    if (listSplit$default.size() > 1) {
                        String str = (String) listSplit$default.get(0);
                        int length = str.length() - 1;
                        int i2 = 0;
                        boolean z = false;
                        while (i2 <= length) {
                            boolean z2 = Intrinsics.c(str.charAt(!z ? i2 : length), 32) <= 0;
                            if (z) {
                                if (!z2) {
                                    break;
                                }
                                length--;
                            } else if (z2) {
                                i2++;
                            } else {
                                z = true;
                            }
                        }
                        String string = str.subSequence(i2, length + 1).toString();
                        String str2 = (String) listSplit$default.get(1);
                        int length2 = str2.length() - 1;
                        int i3 = 0;
                        boolean z3 = false;
                        while (i3 <= length2) {
                            boolean z4 = Intrinsics.c(str2.charAt(!z3 ? i3 : length2), 32) <= 0;
                            if (z3) {
                                if (!z4) {
                                    break;
                                }
                                length2--;
                            } else if (z4) {
                                i3++;
                            } else {
                                z3 = true;
                            }
                        }
                        map.put(string, str2.subSequence(i3, length2 + 1).toString());
                    }
                }
                return map;
            }
        });
        Map mapD = kotlin.collections.b.d();
        if (Result.m812isFailureimpl(objR)) {
            objR = mapD;
        }
        return (Map) objR;
    }

    public final mt1 d() {
        Object objR = gf8.R(1000L, new Function0<mt1>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProviderImpl$cpuInfoV2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final mt1 invoke() {
                this.this$0.getClass();
                return com.fingerprintjs.android.fingerprint.tools.parsers.a.a(tm3.e(new File("/proc/cpuinfo"), Charsets.UTF_8));
            }
        });
        mt1 mt1Var = mt1.c;
        if (Result.m812isFailureimpl(objR)) {
            objR = mt1Var;
        }
        return (mt1) objR;
    }
}
