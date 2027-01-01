package com.fingerprintjs.android.fingerprint.device_id_providers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import defpackage.gf8;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final ContentResolver a;

    public b(ContentResolver contentResolver) {
        this.a = contentResolver;
    }

    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider$getGsfAndroidId$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                b bVar = this.this$0;
                bVar.getClass();
                Uri uri = Uri.parse("content://com.google.android.gsf.gservices");
                String[] strArr = {"android_id"};
                String str = null;
                try {
                    ContentResolver contentResolver = bVar.a;
                    contentResolver.getClass();
                    Cursor cursorQuery = contentResolver.query(uri, null, null, strArr, null);
                    if (cursorQuery == null) {
                        return null;
                    }
                    if (!cursorQuery.moveToFirst() || cursorQuery.getColumnCount() < 2) {
                        cursorQuery.close();
                    } else {
                        try {
                            String string = cursorQuery.getString(1);
                            string.getClass();
                            String hexString = Long.toHexString(Long.parseLong(string));
                            cursorQuery.close();
                            str = hexString;
                        } catch (NumberFormatException unused) {
                            cursorQuery.close();
                        }
                    }
                } catch (Exception unused2) {
                }
                return str;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
