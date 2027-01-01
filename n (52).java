package com.facebook.soloader;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends a0 {
    public m[] a;
    public final ZipFile b;
    public final o c;
    public final /* synthetic */ o d;

    public n(o oVar, o oVar2) {
        this.d = oVar;
        this.b = new ZipFile(oVar.e);
        this.c = oVar2;
    }

    @Override // com.facebook.soloader.a0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // com.facebook.soloader.a0
    public final z[] d() {
        m[] mVarArr = this.a;
        if (mVarArr != null) {
            return mVarArr;
        }
        m[] mVarArrK = k();
        this.a = mVarArrK;
        return mVarArrK;
    }

    @Override // com.facebook.soloader.a0
    public final void h(File file) throws IOException {
        m[] mVarArrK = this.a;
        if (mVarArrK == null) {
            mVarArrK = k();
            this.a = mVarArrK;
        }
        byte[] bArr = new byte[32768];
        for (m mVar : mVarArrK) {
            InputStream inputStream = this.b.getInputStream(mVar.c);
            try {
                p pVar = new p(mVar, inputStream);
                inputStream = null;
                try {
                    a0.a(pVar, bArr, file);
                    pVar.close();
                } catch (Throwable th) {
                    try {
                        pVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th3;
            }
        }
    }

    public final m[] k() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile(this.d.f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> enumerationEntries = this.b.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
            if (matcher.matches()) {
                int iGroupCount = matcher.groupCount();
                String strGroup = matcher.group(iGroupCount - 1);
                String strGroup2 = matcher.group(iGroupCount);
                int i2 = 0;
                while (true) {
                    if (i2 >= supportedAbis.length) {
                        i2 = -1;
                        break;
                    }
                    String str = supportedAbis[i2];
                    if (str != null && strGroup.equals(str)) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 0) {
                    linkedHashSet.add(strGroup);
                    m mVar = (m) map.get(strGroup2);
                    if (mVar == null || i2 < mVar.d) {
                        map.put(strGroup2, new m(strGroup2, zipEntryNextElement, i2));
                    }
                }
            }
        }
        this.c.getClass();
        m[] mVarArr = (m[]) map.values().toArray(new m[map.size()]);
        Arrays.sort(mVarArr);
        return mVarArr;
    }
}
