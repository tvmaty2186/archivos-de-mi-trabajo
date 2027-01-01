package okio.internal;

import defpackage.al5;
import defpackage.dd1;
import defpackage.e;
import defpackage.ef2;
import defpackage.fm3;
import defpackage.fq9;
import defpackage.hd1;
import defpackage.im9;
import defpackage.in8;
import defpackage.l8c;
import defpackage.m53;
import defpackage.mr0;
import defpackage.nl4;
import defpackage.sa2;
import defpackage.t57;
import defpackage.twb;
import defpackage.ul7;
import defpackage.uwb;
import defpackage.zk5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends fm3 {
    public static final ul7 e;
    public final ClassLoader b;
    public final fm3 c;
    public final Lazy d;

    static {
        String str = ul7.b;
        e = nl4.x("/");
    }

    public a(ClassLoader classLoader) {
        classLoader.getClass();
        al5 al5Var = fm3.a;
        al5Var.getClass();
        this.b = classLoader;
        this.c = al5Var;
        this.d = kotlin.a.b(new Function0<List<? extends Pair<? extends fm3, ? extends ul7>>>() { // from class: okio.internal.ResourceFileSystem$roots$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<Pair<fm3, ul7>> invoke() throws IOException {
                int iW;
                zk5 zk5Var;
                Pair pair;
                Pair pair2;
                a aVar = this.this$0;
                ClassLoader classLoader2 = aVar.b;
                fm3 fm3Var = aVar.c;
                Enumeration<URL> resources = classLoader2.getResources("");
                resources.getClass();
                ArrayList list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                boolean z = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = list.get(i2);
                    i2++;
                    URL url = (URL) obj;
                    url.getClass();
                    if (Intrinsics.b(url.getProtocol(), "file")) {
                        String str = ul7.b;
                        pair2 = new Pair(fm3Var, nl4.y(new File(url.toURI())));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                Enumeration<URL> resources2 = classLoader2.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = list2.get(i3);
                    int i4 = i3 + 1;
                    URL url2 = (URL) obj2;
                    url2.getClass();
                    String string = url2.toString();
                    string.getClass();
                    if (d.y(string, "jar:file:", z) && (iW = StringsKt.W(6, string, "!")) != -1) {
                        String str2 = ul7.b;
                        ul7 ul7VarY = nl4.y(new File(URI.create(string.substring(4, iW))));
                        ResourceFileSystem$toJarRoot$zip$1 resourceFileSystem$toJarRoot$zip$1 = new Function1<twb, Boolean>() { // from class: okio.internal.ResourceFileSystem$toJarRoot$zip$1
                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@NotNull twb twbVar) {
                                twbVar.getClass();
                                ul7 ul7Var = a.e;
                                return Boolean.valueOf(t57.a(twbVar.a));
                            }
                        };
                        resourceFileSystem$toJarRoot$zip$1.getClass();
                        zk5 zk5VarJ = fm3Var.j(ul7VarY);
                        try {
                            long size3 = zk5VarJ.size();
                            long j = size3 - 22;
                            long j2 = 0;
                            if (j < 0) {
                                throw new IOException("not a zip: size=" + zk5VarJ.size());
                            }
                            long jMax = Math.max(size3 - 65558, 0L);
                            while (true) {
                                long j3 = j2;
                                in8 in8Var = new in8(zk5VarJ.h(j));
                                try {
                                    if (in8Var.readIntLe() == 101010256) {
                                        int shortLe = in8Var.readShortLe() & 65535;
                                        int shortLe2 = in8Var.readShortLe() & 65535;
                                        long shortLe3 = in8Var.readShortLe() & 65535;
                                        zk5 zk5Var2 = zk5VarJ;
                                        if (shortLe3 == (in8Var.readShortLe() & 65535) && shortLe == 0 && shortLe2 == 0) {
                                            try {
                                                in8Var.skip(4L);
                                                long intLe = ((long) in8Var.readIntLe()) & 4294967295L;
                                                int shortLe4 = in8Var.readShortLe() & 65535;
                                                mr0 mr0Var = new mr0(shortLe3, intLe, shortLe4);
                                                in8Var.readUtf8(shortLe4);
                                                try {
                                                    in8Var.close();
                                                    long j4 = j - 20;
                                                    if (j4 > j3) {
                                                        zk5Var = zk5Var2;
                                                        try {
                                                            in8 in8Var2 = new in8(zk5Var.h(j4));
                                                            try {
                                                                if (in8Var2.readIntLe() == 117853008) {
                                                                    int intLe2 = in8Var2.readIntLe();
                                                                    long longLe = in8Var2.readLongLe();
                                                                    if (in8Var2.readIntLe() != 1 || intLe2 != 0) {
                                                                        throw new IOException("unsupported zip: spanned");
                                                                    }
                                                                    in8 in8Var3 = new in8(zk5Var.h(longLe));
                                                                    try {
                                                                        int intLe3 = in8Var3.readIntLe();
                                                                        if (intLe3 != 101075792) {
                                                                            throw new IOException("bad zip: expected " + b.b(101075792) + " but was " + b.b(intLe3));
                                                                        }
                                                                        in8Var3.skip(12L);
                                                                        int intLe4 = in8Var3.readIntLe();
                                                                        int intLe5 = in8Var3.readIntLe();
                                                                        long longLe2 = in8Var3.readLongLe();
                                                                        if (longLe2 != in8Var3.readLongLe() || intLe4 != 0 || intLe5 != 0) {
                                                                            throw new IOException("unsupported zip: spanned");
                                                                        }
                                                                        in8Var3.skip(8L);
                                                                        mr0 mr0Var2 = new mr0(longLe2, in8Var3.readLongLe(), shortLe4);
                                                                        Unit unit = Unit.a;
                                                                        in8Var3.close();
                                                                        mr0Var = mr0Var2;
                                                                    } catch (Throwable th) {
                                                                        try {
                                                                            throw th;
                                                                        } catch (Throwable th2) {
                                                                            l8c.b(in8Var3, th);
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                    th = th;
                                                                }
                                                                Unit unit2 = Unit.a;
                                                                in8Var2.close();
                                                            } catch (Throwable th3) {
                                                                try {
                                                                    throw th3;
                                                                } catch (Throwable th4) {
                                                                    l8c.b(in8Var2, th3);
                                                                    throw th4;
                                                                }
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                    } else {
                                                        zk5Var = zk5Var2;
                                                    }
                                                    mr0 mr0Var3 = mr0Var;
                                                    long j5 = mr0Var3.b;
                                                    ArrayList arrayList3 = new ArrayList();
                                                    in8 in8Var4 = new in8(zk5Var.h(j5));
                                                    try {
                                                        long j6 = mr0Var3.a;
                                                        while (j3 < j6) {
                                                            twb twbVarC = b.c(in8Var4);
                                                            long j7 = j5;
                                                            if (twbVarC.g >= j7) {
                                                                throw new IOException("bad zip: local file header offset >= central directory offset");
                                                            }
                                                            if (((Boolean) resourceFileSystem$toJarRoot$zip$1.invoke((Object) twbVarC)).booleanValue()) {
                                                                arrayList3.add(twbVarC);
                                                            }
                                                            j3++;
                                                            j5 = j7;
                                                            th = th5;
                                                        }
                                                        Unit unit3 = Unit.a;
                                                        in8Var4.close();
                                                        uwb uwbVar = new uwb(ul7VarY, fm3Var, b.a(arrayList3));
                                                        zk5Var.close();
                                                        pair = new Pair(uwbVar, a.e);
                                                        break;
                                                    } catch (Throwable th6) {
                                                        try {
                                                            throw th6;
                                                        } catch (Throwable th7) {
                                                            l8c.b(in8Var4, th6);
                                                            throw th7;
                                                        }
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    zk5Var = zk5Var2;
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                            }
                                        } else {
                                            try {
                                                throw new IOException("unsupported zip: spanned");
                                            } catch (Throwable th10) {
                                                th = th10;
                                            }
                                        }
                                    } else {
                                        zk5 zk5Var3 = zk5VarJ;
                                        in8Var.close();
                                        j--;
                                        if (j < jMax) {
                                            throw new IOException("not a zip: end of central directory signature not found");
                                        }
                                        zk5VarJ = zk5Var3;
                                        j2 = j3;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                }
                                in8Var.close();
                                throw th;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            zk5Var = zk5VarJ;
                        }
                        Throwable th13 = th;
                        try {
                            throw th13;
                        } catch (Throwable th14) {
                            l8c.b(zk5Var, th13);
                            throw th14;
                        }
                    }
                    pair = null;
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                    i3 = i4;
                    z = false;
                }
                return CollectionsKt.b0(arrayList2, arrayList);
            }
        });
    }

    @Override // defpackage.fm3
    public final im9 a(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.fm3
    public final void b(ul7 ul7Var, ul7 ul7Var2) throws IOException {
        ul7Var.getClass();
        ul7Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.fm3
    public final void c(ul7 ul7Var) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.fm3
    public final void d(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.fm3
    public final List g(ul7 ul7Var) throws FileNotFoundException {
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        String strUtf8 = e.b(ul7Var2, ul7Var, true).d(ul7Var2).a.utf8();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (Pair pair : (List) this.d.getValue()) {
            fm3 fm3Var = (fm3) pair.component1();
            ul7 ul7Var3 = (ul7) pair.component2();
            try {
                List listG = fm3Var.g(ul7Var3.e(strUtf8));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listG) {
                    if (t57.a((ul7) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ul7 ul7Var4 = (ul7) obj2;
                    ul7Var4.getClass();
                    String strReplace = StringsKt.a0(ul7Var4.a.utf8(), ul7Var3.a.utf8()).replace('\\', '/');
                    strReplace.getClass();
                    arrayList2.add(ul7Var2.e(strReplace));
                }
                hd1.s(arrayList2, linkedHashSet);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return CollectionsKt.q0(linkedHashSet);
        }
        m53.h(ul7Var, "file not found: ");
        return null;
    }

    @Override // defpackage.fm3
    public final ef2 i(ul7 ul7Var) {
        ul7Var.getClass();
        if (!t57.a(ul7Var)) {
            return null;
        }
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        String strUtf8 = e.b(ul7Var2, ul7Var, true).d(ul7Var2).a.utf8();
        for (Pair pair : (List) this.d.getValue()) {
            ef2 ef2VarI = ((fm3) pair.component1()).i(((ul7) pair.component2()).e(strUtf8));
            if (ef2VarI != null) {
                return ef2VarI;
            }
        }
        return null;
    }

    @Override // defpackage.fm3
    public final zk5 j(ul7 ul7Var) throws FileNotFoundException {
        if (!t57.a(ul7Var)) {
            m53.h(ul7Var, "file not found: ");
            return null;
        }
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        String strUtf8 = e.b(ul7Var2, ul7Var, true).d(ul7Var2).a.utf8();
        Iterator it = ((List) this.d.getValue()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((fm3) pair.component1()).j(((ul7) pair.component2()).e(strUtf8));
            } catch (FileNotFoundException unused) {
            }
        }
        m53.h(ul7Var, "file not found: ");
        return null;
    }

    @Override // defpackage.fm3
    public final im9 k(ul7 ul7Var) throws IOException {
        ul7Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.fm3
    public final fq9 l(ul7 ul7Var) throws FileNotFoundException {
        ul7Var.getClass();
        if (!t57.a(ul7Var)) {
            m53.h(ul7Var, "file not found: ");
            return null;
        }
        ul7 ul7Var2 = e;
        ul7Var2.getClass();
        InputStream resourceAsStream = this.b.getResourceAsStream(e.b(ul7Var2, ul7Var, false).d(ul7Var2).a.utf8());
        if (resourceAsStream != null) {
            return sa2.T(resourceAsStream);
        }
        m53.h(ul7Var, "file not found: ");
        return null;
    }
}
