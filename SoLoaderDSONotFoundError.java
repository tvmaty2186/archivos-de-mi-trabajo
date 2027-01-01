package com.facebook.soloader;

import android.content.Context;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SoLoaderDSONotFoundError extends SoLoaderULError {
    public SoLoaderDSONotFoundError(String str) {
        super(str);
    }

    public static SoLoaderDSONotFoundError create(String str, Context context, u[] uVarArr) {
        StringBuilder sbO = js1.o("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i2 = 0; i2 < uVarArr.length; i2++) {
            sbO.append("\n\t\tSoSource ");
            sbO.append(i2);
            sbO.append(": ");
            sbO.append(uVarArr[i2].toString());
        }
        if (context != null) {
            sbO.append("\n\tNative lib dir: ");
            sbO.append(context.getApplicationInfo().nativeLibraryDir);
            sbO.append("\n");
        }
        return new SoLoaderDSONotFoundError(str, sbO.toString());
    }

    public SoLoaderDSONotFoundError(String str, String str2) {
        super(str, str2);
    }
}
