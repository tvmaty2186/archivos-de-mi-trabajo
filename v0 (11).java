package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.m10;
import defpackage.vm3;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v0 {
    public static File a;

    public static final void a(Collection collection) {
        File file;
        InputStream fileInputStream;
        File fileF;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (a == null && (fileF = f()) != null) {
            vm3.k(fileF);
        }
        File fileF2 = f();
        if (fileF2 != null) {
            fileF2.mkdirs();
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                u0 u0Var = (u0) it.next();
                if (u0Var.g) {
                    UUID uuid = u0Var.a;
                    String str = u0Var.e;
                    uuid.getClass();
                    File fileG = g(uuid, true);
                    if (fileG == null) {
                        file = null;
                    } else {
                        try {
                            file = new File(fileG, URLEncoder.encode(str, C.UTF8_NAME));
                        } catch (UnsupportedEncodingException unused) {
                            file = null;
                        }
                    }
                    if (file != null) {
                        arrayList.add(file);
                        Bitmap bitmap = u0Var.b;
                        if (bitmap != null) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                g1.d(fileOutputStream);
                            } catch (Throwable th) {
                                g1.d(fileOutputStream);
                                throw th;
                            }
                        } else {
                            Uri uri = u0Var.c;
                            if (uri != null) {
                                boolean z = u0Var.f;
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                                if (z) {
                                    fileInputStream = com.facebook.j0.a().getContentResolver().openInputStream(uri);
                                } else {
                                    try {
                                        fileInputStream = new FileInputStream(uri.getPath());
                                    } catch (Throwable th2) {
                                        g1.d(fileOutputStream2);
                                        throw th2;
                                    }
                                }
                                g1.j(fileInputStream, fileOutputStream2);
                                g1.d(fileOutputStream2);
                            } else {
                                continue;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("com.facebook.internal.v0", "Got unexpected exception:" + e);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                File file2 = (File) obj;
                if (file2 != null) {
                    try {
                        file2.delete();
                    } catch (Exception unused2) {
                    }
                }
            }
            throw new FacebookException(e);
        }
    }

    public static m10 b(y0 y0Var, int i2) {
        m10 m10Var = new m10(21, false);
        m10Var.c = y0Var;
        m10Var.b = i2;
        return m10Var;
    }

    public static final u0 c(UUID uuid, Bitmap bitmap) {
        uuid.getClass();
        bitmap.getClass();
        return new u0(uuid, bitmap, null);
    }

    public static final u0 d(UUID uuid, Uri uri) {
        uuid.getClass();
        uri.getClass();
        return new u0(uuid, null, uri);
    }

    public static m10 e() {
        m10 m10Var = new m10(21, false);
        m10Var.b = -1;
        return m10Var;
    }

    public static final synchronized File f() {
        try {
            if (a == null) {
                a = new File(com.facebook.j0.a().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static final File g(UUID uuid, boolean z) {
        uuid.getClass();
        if (a == null) {
            return null;
        }
        File file = new File(a, uuid.toString());
        if (z && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static z h(JSONObject jSONObject) {
        jSONObject.getClass();
        String strOptString = jSONObject.optString("name");
        int[] iArr = null;
        if (!g1.y(strOptString)) {
            strOptString.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(strOptString, new String[]{"|"}, false, 0, 6, null);
            if (listSplit$default.size() == 2) {
                String str = (String) CollectionsKt.P(listSplit$default);
                String str2 = (String) CollectionsKt.V(listSplit$default);
                if (!g1.y(str) && !g1.y(str2)) {
                    String strOptString2 = jSONObject.optString("url");
                    if (!g1.y(strOptString2)) {
                        Uri.parse(strOptString2);
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("versions");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        int[] iArr2 = new int[length];
                        for (int i2 = 0; i2 < length; i2++) {
                            int i3 = -1;
                            int iOptInt = jSONArrayOptJSONArray.optInt(i2, -1);
                            if (iOptInt == -1) {
                                String strOptString3 = jSONArrayOptJSONArray.optString(i2);
                                if (!g1.y(strOptString3)) {
                                    try {
                                        strOptString3.getClass();
                                        i3 = Integer.parseInt(strOptString3);
                                    } catch (NumberFormatException unused) {
                                        com.facebook.j0 j0Var = com.facebook.j0.a;
                                    }
                                    iOptInt = i3;
                                }
                            }
                            iArr2[i2] = iOptInt;
                        }
                        iArr = iArr2;
                    }
                    return new z(str, str2, iArr);
                }
            }
        }
        return null;
    }
}
