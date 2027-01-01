package com.facebook.soloader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends a0 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public j(l lVar, l lVar2) throws IOException {
        int i2 = 0;
        File file = new File("/data/local/tmp/exopackage/" + lVar.d.getPackageName() + "/native-libs/");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        int length = supportedAbis.length;
        int i3 = 0;
        while (i3 < length) {
            String str = supportedAbis[i3];
            File file2 = new File(file, str);
            if (file2.isDirectory()) {
                linkedHashSet.add(str);
                File file3 = new File(file2, "metadata.txt");
                if (file3.isFile()) {
                    FileReader fileReader = new FileReader(file3);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    bufferedReader.close();
                                    fileReader.close();
                                    break;
                                }
                                if (line.length() != 0) {
                                    int iIndexOf = line.indexOf(32);
                                    if (iIndexOf == -1) {
                                        throw new RuntimeException("illegal line in exopackage metadata: [" + line + "]");
                                    }
                                    String str2 = line.substring(i2, iIndexOf) + ".so";
                                    int size = arrayList.size();
                                    while (true) {
                                        if (i2 >= size) {
                                            String strSubstring = line.substring(iIndexOf + 1);
                                            arrayList.add(new k(new File(file2, strSubstring), str2, strSubstring.substring(strSubstring.indexOf(45), strSubstring.indexOf(".so"))));
                                            break;
                                        } else {
                                            int i4 = i2;
                                            if (((k) arrayList.get(i2)).a.equals(str2)) {
                                                break;
                                            } else {
                                                i2 = i4 + 1;
                                            }
                                        }
                                    }
                                    i2 = 0;
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                            try {
                                fileReader.close();
                                throw th;
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        fileReader.close();
                        throw th4;
                    }
                }
                continue;
            }
            i3++;
            i2 = 0;
        }
        this.b = (k[]) arrayList.toArray(new k[arrayList.size()]);
    }

    @Override // com.facebook.soloader.a0
    public final z[] d() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (k[]) obj;
            default:
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = ((b) obj).e;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    o oVar = (o) obj2;
                    oVar.getClass();
                    n nVar = new n(oVar, oVar);
                    try {
                        m[] mVarArrK = nVar.a;
                        if (mVarArrK == null) {
                            mVarArrK = nVar.k();
                            nVar.a = mVarArrK;
                        }
                        arrayList.addAll(Arrays.asList(mVarArrK));
                        nVar.close();
                    } catch (Throwable th) {
                        try {
                            nVar.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                return (z[]) arrayList.toArray(new z[arrayList.size()]);
        }
    }

    @Override // com.facebook.soloader.a0
    public final void h(File file) throws IOException {
        int i2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                byte[] bArr = new byte[32768];
                k[] kVarArr = (k[]) obj;
                int length = kVarArr.length;
                while (i3 < length) {
                    k kVar = kVarArr[i3];
                    FileInputStream fileInputStream = new FileInputStream(kVar.c);
                    try {
                        p pVar = new p(kVar, fileInputStream);
                        fileInputStream = null;
                        try {
                            a0.a(pVar, bArr, file);
                            pVar.close();
                            i3++;
                        } catch (Throwable th) {
                            try {
                                pVar.close();
                                break;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th3;
                    }
                }
                return;
            default:
                ArrayList arrayList = ((b) obj).e;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    o oVar = (o) obj2;
                    oVar.getClass();
                    n nVar = new n(oVar, oVar);
                    try {
                        nVar.h(file);
                        nVar.close();
                    } catch (Throwable th4) {
                        try {
                            nVar.close();
                            break;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                return;
        }
    }

    public j(b bVar) {
        this.b = bVar;
    }
}
