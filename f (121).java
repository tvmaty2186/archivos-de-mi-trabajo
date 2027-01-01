package com.newleaf.app.android.victor.player.realPlayer;

import android.graphics.Typeface;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubtitleFonts;
import com.newleaf.app.android.victor.bean.SubtitleFontsConfig;
import com.newleaf.app.android.victor.manager.k;
import com.unity3d.ads.BuildConfig;
import defpackage.dv9;
import defpackage.ex0;
import defpackage.fx8;
import defpackage.jd7;
import defpackage.kx8;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.ow8;
import defpackage.rv;
import defpackage.u1a;
import defpackage.ue9;
import defpackage.yz0;
import defpackage.zy5;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public static final f a = new f();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final ArrayList c = new ArrayList();
    public static volatile ConcurrentHashMap d = new ConcurrentHashMap();
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final Lazy f = kotlin.a.b(new ue9(27));
    public static final Map g = kotlin.collections.b.h(new Pair("en", "en"), new Pair("es", "es"), new Pair("pt", "pt"), new Pair("in", "in"), new Pair(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR), new Pair("fr", "fr"), new Pair("ja", "ja"), new Pair("ko", "ko"), new Pair("th", "th"), new Pair("ru", "ru"), new Pair("zh", "zh-MO"), new Pair("ar", "ar"), new Pair("fil", "fil"), new Pair("tr", "tr"), new Pair("hi", "hi"), new Pair("zh", "zh"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Map f2233h = kotlin.collections.b.h(new Pair("en", Integer.valueOf(R.string.language_english)), new Pair("es", Integer.valueOf(R.string.language_spanish)), new Pair("pt", Integer.valueOf(R.string.language_portuguese)), new Pair("in", Integer.valueOf(R.string.language_indonesian)), new Pair(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, Integer.valueOf(R.string.language_deutsch)), new Pair("fr", Integer.valueOf(R.string.language_french)), new Pair("ja", Integer.valueOf(R.string.language_ja)), new Pair("ko", Integer.valueOf(R.string.language_ko)), new Pair("th", Integer.valueOf(R.string.language_thai)), new Pair("ru", Integer.valueOf(R.string.language_russian)), new Pair("zh-TW", Integer.valueOf(R.string.language_taiwan)), new Pair("ar", Integer.valueOf(R.string.language_ar)), new Pair("fil", Integer.valueOf(R.string.language_filipino)), new Pair("tr", Integer.valueOf(R.string.language_turkey)), new Pair("hi", Integer.valueOf(R.string.language_hindi)), new Pair("zh", Integer.valueOf(R.string.language_chinse)), new Pair("it", Integer.valueOf(R.string.language_ltalian)), new Pair("pl", Integer.valueOf(R.string.language_pl)), new Pair("vi", Integer.valueOf(R.string.language_vietnamese)), new Pair("ro", Integer.valueOf(R.string.language_ro)), new Pair("cs", Integer.valueOf(R.string.language_czech)), new Pair("bg", Integer.valueOf(R.string.language_bulgarian)), new Pair("off", Integer.valueOf(R.string.subtitles_off)));

    public static final boolean a(String str) {
        Object obj;
        Object obj2;
        String fontID;
        ArrayList arrayList = c;
        try {
            int size = arrayList.size();
            int i2 = 0;
            do {
                obj = null;
                if (i2 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i2);
                i2++;
            } while (!Intrinsics.b(((SubtitleManager$FontInfo) obj2).getLang(), str));
            SubtitleManager$FontInfo subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj2;
            if (subtitleManager$FontInfo == null) {
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    if (Intrinsics.b(((SubtitleManager$FontInfo) obj3).getLang(), BuildConfig.FLAVOR)) {
                        obj = obj3;
                        break;
                    }
                }
                subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj;
            }
            if (subtitleManager$FontInfo == null || (fontID = subtitleManager$FontInfo.getFontID()) == null) {
                return false;
            }
            return h(fontID);
        } catch (Exception e2) {
            yz0.q("Failed to load font from directory: ", str, ", error: ", e2.getMessage(), "SubtitleManager");
            return false;
        }
    }

    public static void b(final SubtitleManager$FontInfo subtitleManager$FontInfo, u1a u1aVar) {
        String fontID = subtitleManager$FontInfo.getFontID();
        if (fontID == null) {
            fontID = "_";
        }
        File fileE = e();
        String str = File.separator;
        File fileD = d(fileE + str + subtitleManager$FontInfo.getFontID());
        if (fileD != null) {
            String absolutePath = fileD.getAbsolutePath();
            absolutePath.getClass();
            u1aVar.a(fontID, absolutePath);
            return;
        }
        if (fontID.equals("Noto_Sans")) {
            u1aVar.a("Noto_Sans", "系统自带");
            return;
        }
        Object obj = d.get(subtitleManager$FontInfo.getLang());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(obj, bool)) {
            return;
        }
        d.put(subtitleManager$FontInfo.getLang(), bool);
        try {
            try {
                mu8 mu8Var = new mu8();
                mu8Var.h(subtitleManager$FontInfo.getDownURL());
                mu8Var.d();
                ou8 ou8VarB = mu8Var.b();
                jd7 jd7Var = ow8.a;
                ow8.b(ou8VarB, null, new Function1() { // from class: com.newleaf.app.android.victor.player.realPlayer.d
                    /* JADX WARN: Code duplicated, block: B:80:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:82:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:93:? A[SYNTHETIC] */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) throws Throwable {
                        RandomAccessFile randomAccessFile;
                        File parentFile;
                        final SubtitleManager$FontInfo subtitleManager$FontInfo2 = subtitleManager$FontInfo;
                        fx8 fx8Var = (fx8) obj2;
                        fx8Var.getClass();
                        zy5 zy5Var = zy5.a;
                        String downURL = subtitleManager$FontInfo2.getDownURL();
                        String fontID2 = subtitleManager$FontInfo2.getFontID();
                        int i2 = fx8Var.d;
                        StringBuilder sbO = dv9.o("start download url-->", downURL, ", ", fontID2, " response code -->");
                        sbO.append(i2);
                        zy5Var.f("SubtitleManager", sbO.toString());
                        if (fx8Var.d != 200) {
                            f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                            return Unit.a;
                        }
                        kx8 kx8Var = fx8Var.g;
                        if (kx8Var == null) {
                            return new Function0() { // from class: com.newleaf.app.android.victor.player.realPlayer.e
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                                    return Unit.a;
                                }
                            };
                        }
                        f fVar = f.a;
                        File file = new File(f.e(), StringsKt.p0(subtitleManager$FontInfo2.getDownURL(), "/"));
                        InputStream inputStream = null;
                        try {
                            try {
                                if (file.exists()) {
                                    ex0.d(file);
                                }
                                File parentFile2 = file.getParentFile();
                                if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
                                    parentFile.mkdirs();
                                }
                                zy5Var.f("SubtitleManager", "start write file");
                                InputStream inputStreamByteStream = kx8Var.byteStream();
                                try {
                                    randomAccessFile = new RandomAccessFile(file, "rw");
                                    try {
                                        randomAccessFile.seek(0L);
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int i3 = inputStreamByteStream.read(bArr);
                                            if (i3 <= 0) {
                                                break;
                                            }
                                            randomAccessFile.write(bArr, 0, i3);
                                        }
                                        zy5.a.f("SubtitleManager", "end write file");
                                        f.i(file, subtitleManager$FontInfo2);
                                        f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                                        try {
                                            inputStreamByteStream.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    } catch (Exception e3) {
                                        inputStream = inputStreamByteStream;
                                        e = e3;
                                        try {
                                            e.printStackTrace();
                                            zy5.a.e("SubtitleManager", "download write file exception-->" + e);
                                            f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException e4) {
                                                    e4.printStackTrace();
                                                }
                                            }
                                            if (randomAccessFile != null) {
                                            }
                                            return Unit.a;
                                        } catch (Throwable th) {
                                            th = th;
                                            f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException e5) {
                                                    e5.printStackTrace();
                                                }
                                            }
                                            if (randomAccessFile != null) {
                                                throw th;
                                            }
                                            try {
                                                randomAccessFile.close();
                                                throw th;
                                            } catch (IOException e6) {
                                                e6.printStackTrace();
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        inputStream = inputStreamByteStream;
                                        th = th2;
                                        f.d.put(subtitleManager$FontInfo2.getLang(), Boolean.FALSE);
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        if (randomAccessFile != null) {
                                            throw th;
                                        }
                                        randomAccessFile.close();
                                        throw th;
                                    }
                                } catch (Exception e7) {
                                    inputStream = inputStreamByteStream;
                                    e = e7;
                                    randomAccessFile = null;
                                } catch (Throwable th3) {
                                    inputStream = inputStreamByteStream;
                                    th = th3;
                                    randomAccessFile = null;
                                }
                            } catch (Exception e8) {
                                e = e8;
                                randomAccessFile = null;
                            } catch (Throwable th4) {
                                th = th4;
                                randomAccessFile = null;
                            }
                            randomAccessFile.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                        return Unit.a;
                    }
                }, 6);
                File fileD2 = d(e() + str + fontID);
                if (fileD2 != null) {
                    String absolutePath2 = fileD2.getAbsolutePath();
                    absolutePath2.getClass();
                    u1aVar.a(fontID, absolutePath2);
                } else {
                    u1aVar.b(fontID, "字体库下载失败");
                }
                d.put(subtitleManager$FontInfo.getLang(), Boolean.FALSE);
            } catch (Exception e2) {
                e2.printStackTrace();
                zy5.a.e("SubtitleManager", "downOfflineSource exception-->" + e2);
                ConcurrentHashMap concurrentHashMap = d;
                String lang = subtitleManager$FontInfo.getLang();
                Boolean bool2 = Boolean.FALSE;
                concurrentHashMap.put(lang, bool2);
                File fileD3 = d(e() + File.separator + fontID);
                if (fileD3 != null) {
                    String absolutePath3 = fileD3.getAbsolutePath();
                    absolutePath3.getClass();
                    u1aVar.a(fontID, absolutePath3);
                } else {
                    u1aVar.b(fontID, "字体库下载失败");
                }
                d.put(subtitleManager$FontInfo.getLang(), bool2);
            }
        } catch (Throwable th) {
            File fileD4 = d(e() + File.separator + fontID);
            if (fileD4 != null) {
                String absolutePath4 = fileD4.getAbsolutePath();
                absolutePath4.getClass();
                u1aVar.a(fontID, absolutePath4);
            } else {
                u1aVar.b(fontID, "字体库下载失败");
            }
            d.put(subtitleManager$FontInfo.getLang(), Boolean.FALSE);
            throw th;
        }
    }

    public static void c(String str) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new SubtitleManager$downloadFontVideoWithLan$1(str, null));
    }

    public static File d(String str) {
        File[] fileArrListFiles;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        String absolutePath = file2.getAbsolutePath();
                        absolutePath.getClass();
                        File fileD = d(absolutePath);
                        if (fileD != null) {
                            return fileD;
                        }
                    } else {
                        String name = file2.getName();
                        name.getClass();
                        if (kotlin.text.d.o(name, ".ttf", false)) {
                            return file2;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            zy5.a.e("SubtitleManager", "find file exception-->" + e2);
            return null;
        }
    }

    public static File e() {
        return (File) f.getValue();
    }

    public static File f(String str) {
        File fileE = e();
        String str2 = File.separator;
        File fileD = d(fileE + str2 + str);
        if (fileD != null) {
            return fileD;
        }
        rv.S("SubtitleManager", "getSubtitleFontPath fail,dirName=" + e() + str2 + str);
        return null;
    }

    public static boolean h(String str) {
        Object obj;
        String lang;
        try {
            if (e.containsKey(str)) {
                rv.S("SubtitleManager", "mCustomFonts has " + str + "  success");
                return true;
            }
            ArrayList arrayList = c;
            if (arrayList.isEmpty()) {
                rv.C("SubtitleManager", "loadFontFromDirectory subtitleFontsList error check logic");
                return false;
            }
            int size = arrayList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i2);
                i2++;
            } while (!Intrinsics.b(((SubtitleManager$FontInfo) obj).getFontID(), str));
            SubtitleManager$FontInfo subtitleManager$FontInfo = (SubtitleManager$FontInfo) obj;
            ConcurrentHashMap concurrentHashMap = d;
            if (subtitleManager$FontInfo == null || (lang = subtitleManager$FontInfo.getLang()) == null) {
                lang = "";
            }
            if (Intrinsics.b(concurrentHashMap.get(lang), Boolean.TRUE)) {
                rv.C("SubtitleManager", "loadFontFromDirectory " + str + " downing fail  " + (subtitleManager$FontInfo != null ? subtitleManager$FontInfo.getLang() : null));
                return false;
            }
            File fileF = f(str);
            if (fileF == null) {
                rv.C("SubtitleManager", "Failed to load font from directory: " + str + ", " + ((Object) null));
                return false;
            }
            String absolutePath = fileF.getAbsolutePath();
            absolutePath.getClass();
            try {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(absolutePath);
                typefaceCreateFromFile.getClass();
                e.put(str, typefaceCreateFromFile);
            } catch (Exception unused) {
                rv.C("SubtitleManager", "Failed to load font: " + str + " from " + absolutePath);
            }
            if (e.containsKey(str)) {
                rv.S("SubtitleManager", "loadFontFromDirectory " + str + "  success");
                return true;
            }
        } catch (Exception e2) {
            yz0.q("Failed to load font from directory: ", str, ", error: ", e2.getMessage(), "SubtitleManager");
        }
        return false;
    }

    public static void i(File file, SubtitleManager$FontInfo subtitleManager$FontInfo) {
        zy5 zy5Var = zy5.a;
        zy5Var.f("SubtitleManager", "verify md5-->" + subtitleManager$FontInfo.getSize());
        File file2 = new File(e(), "");
        try {
            if (file.length() != subtitleManager$FontInfo.getSize()) {
                zy5Var.e("SubtitleManager", "md5 verify fail, delete file-->" + ex0.d(file));
                return;
            }
            if (!file2.exists()) {
                file2.mkdirs();
            }
            rv.u0(file, file2);
            ex0.d(file);
            File fileD = d(e() + File.separator + subtitleManager$FontInfo.getFontID());
            if (fileD == null) {
                zy5Var.e("SubtitleManager", "unzip directory no contains index.html, delete file-->" + ex0.d(file2));
                return;
            }
            zy5Var.f("SubtitleManager", "version-temp rename to version -->" + fileD.getAbsolutePath() + " " + subtitleManager$FontInfo.getFontID() + " ");
        } catch (Exception e2) {
            e2.printStackTrace();
            zy5 zy5Var2 = zy5.a;
            zy5Var2.e("SubtitleManager", "verify exception-->" + e2);
            zy5Var2.e("SubtitleManager", "verify exception, delete zip file-->" + ex0.d(file) + ", delete unZip file-->" + ex0.d(file2));
        }
    }

    public final synchronized void g() {
        ArrayList<SubtitleFonts> fontList;
        try {
            if (b.get()) {
                return;
            }
            Typeface mBoldTypeface = AppConfig.INSTANCE.getMBoldTypeface();
            if (mBoldTypeface != null) {
                e.put("Noto_Sans", mBoldTypeface);
                rv.S("SubtitleManager", "Init subtitleManager NoTo_Sans  success.");
            }
            c.clear();
            SubtitleFontsConfig vtt_font = k.k.r().getVtt_font();
            if (vtt_font != null && (fontList = vtt_font.getFontList()) != null) {
                int size = fontList.size();
                int i2 = 0;
                while (i2 < size) {
                    SubtitleFonts subtitleFonts = fontList.get(i2);
                    i2++;
                    SubtitleFonts subtitleFonts2 = subtitleFonts;
                    String name = subtitleFonts2.getName();
                    String strP0 = name != null ? StringsKt.p0(name, "/") : "";
                    if (kotlin.text.d.o(strP0, ".zip", false)) {
                        strP0 = strP0.substring(0, strP0.length() - 4);
                    }
                    String str = strP0;
                    ArrayList arrayList = c;
                    String lang = subtitleFonts2.getLang();
                    if (lang == null) {
                        lang = "";
                    }
                    String size2 = subtitleFonts2.getSize();
                    long j = size2 != null ? Long.parseLong(size2) : 0L;
                    arrayList.add(new SubtitleManager$FontInfo(lang, str, j, vtt_font.getDomain() + subtitleFonts2.getName()));
                }
            }
            rv.S("SubtitleManager", "Init subtitleFontsList success  " + c.size());
            b.set(true);
        } catch (Throwable th) {
            throw th;
        }
    }
}
