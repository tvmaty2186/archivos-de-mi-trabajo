package com.newleaf.app.android.victor.player.opening;

import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.bean.OpeningAnimConfig;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.k;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.a26;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.jd7;
import defpackage.jl5;
import defpackage.js1;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.ow8;
import defpackage.px8;
import defpackage.q21;
import defpackage.r32;
import defpackage.rv;
import defpackage.t97;
import defpackage.uw8;
import defpackage.vm3;
import defpackage.wf7;
import defpackage.xf7;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public static final kotlinx.coroutines.sync.a a = rv.a();
    public static volatile wf7 b;

    /* JADX WARN: Code duplicated, block: B:38:0x0130 A[Catch: all -> 0x012e, TryCatch #4 {all -> 0x012e, blocks: (B:21:0x00ca, B:24:0x00e4, B:26:0x00ec, B:30:0x00fa, B:33:0x0101, B:35:0x010b, B:38:0x0130, B:40:0x0136, B:42:0x013d), top: B:91:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0136 A[Catch: all -> 0x012e, TryCatch #4 {all -> 0x012e, blocks: (B:21:0x00ca, B:24:0x00e4, B:26:0x00ec, B:30:0x00fa, B:33:0x0101, B:35:0x010b, B:38:0x0130, B:40:0x0136, B:42:0x013d), top: B:91:0x00ca }] */
    public static final void a(OpeningAnimConfig openingAnimConfig) {
        Unit unit;
        File file;
        ArrayList arrayList;
        int i2;
        int i3;
        String animationVersion = openingAnimConfig.getAnimationVersion();
        File file2 = new File(new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "opening_anim"), animationVersion);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ArrayList arrayListK = cd1.k(new xf7("animation.json", openingAnimConfig.getJsonUrl(), openingAnimConfig.getJsonMd5()), new xf7("audio.mp3", openingAnimConfig.getAudioUrl(), openingAnimConfig.getAudioMd5()));
        int size = arrayListK.size();
        boolean z = true;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListK.get(i4);
            int i5 = i4 + 1;
            xf7 xf7Var = (xf7) obj;
            q21 q21Var = q21.a;
            String str = xf7Var.b;
            String str2 = xf7Var.c;
            String str3 = xf7Var.a;
            String strD = q21.d(str);
            if (strD == null || strD.length() == 0) {
                file = file2;
                arrayList = arrayListK;
                i2 = size;
                i3 = i5;
            } else {
                File file3 = new File(file2, str3);
                if (!file3.exists() || file3.length() <= 0) {
                    File file4 = new File(file2, str3.concat(".download"));
                    try {
                        mu8 mu8Var = new mu8();
                        mu8Var.h(strD);
                        mu8Var.d();
                        ou8 ou8VarB = mu8Var.b();
                        file = file2;
                        arrayList = arrayListK;
                        i2 = size;
                        i3 = i5;
                        try {
                            uw8 uw8Var = new uw8(15, 30, 10, 16);
                            jd7 jd7Var = ow8.a;
                            if (((Boolean) ow8.b(ou8VarB, uw8Var, new t97(5, xf7Var, file4), 4)).booleanValue()) {
                                if (file4.length() <= 0 || file4.length() > ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                                    rv.C("OpeningAnim", "download " + str3 + " invalid length=" + file4.length());
                                    file4.delete();
                                } else if (str2 == null || str2.length() == 0) {
                                    if (!file4.renameTo(file3)) {
                                        file4.delete();
                                    }
                                    file2 = file;
                                    arrayListK = arrayList;
                                    size = i2;
                                    i4 = i3;
                                } else {
                                    String strZ = bh7.z(file4);
                                    if (str2.equalsIgnoreCase(strZ)) {
                                        if (!file4.renameTo(file3)) {
                                            file4.delete();
                                        }
                                        file2 = file;
                                        arrayListK = arrayList;
                                        size = i2;
                                        i4 = i3;
                                    } else {
                                        rv.C("OpeningAnim", "download " + str3 + " md5 mismatch expect=" + str2 + " real=" + strZ);
                                        file4.delete();
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            rv.C("OpeningAnim", "download " + str3 + " error: " + th);
                            try {
                                px8 px8Var = Result.Companion;
                                Result.m806constructorimpl(Boolean.valueOf(file4.delete()));
                            } catch (Throwable th2) {
                                px8 px8Var2 = Result.Companion;
                                js1.u(th2);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        file = file2;
                        arrayList = arrayListK;
                        i2 = size;
                        i3 = i5;
                    }
                } else {
                    file = file2;
                    arrayList = arrayListK;
                    i2 = size;
                    i3 = i5;
                }
                z = z;
                file2 = file;
                arrayListK = arrayList;
                size = i2;
                i4 = i3;
            }
            z = false;
            file2 = file;
            arrayListK = arrayList;
            size = i2;
            i4 = i3;
        }
        if (!z) {
            jl5.t("prefetch pack incomplete version=", animationVersion, "OpeningAnim");
            return;
        }
        try {
            px8 px8Var3 = Result.Companion;
            File[] fileArrListFiles = new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "opening_anim").listFiles();
            if (fileArrListFiles != null) {
                for (File file5 : fileArrListFiles) {
                    if (file5.isDirectory() && !Intrinsics.b(file5.getName(), animationVersion)) {
                        vm3.k(file5);
                    }
                }
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th4) {
            px8 px8Var4 = Result.Companion;
            js1.u(th4);
        }
        try {
            File file6 = new File(new File(new File(AppConfig.INSTANCE.getApplication().getCacheDir(), "opening_anim"), openingAnimConfig.getAnimationVersion()), "animation.json");
            if (file6.exists() && file6.length() > 0) {
                FileInputStream fileInputStream = new FileInputStream(file6);
                String animationVersion2 = openingAnimConfig.getAnimationVersion();
                animationVersion2.getClass();
                a26.d(fileInputStream, "opening_anim_".concat(animationVersion2));
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th5) {
            px8 px8Var5 = Result.Companion;
            js1.u(th5);
        }
    }

    public static boolean b(OpeningAnimConfig openingAnimConfig) {
        String jsonUrl;
        String audioUrl;
        return (StringsKt.V(openingAnimConfig.getAnimationVersion()) || (jsonUrl = openingAnimConfig.getJsonUrl()) == null || StringsKt.V(jsonUrl) || (audioUrl = openingAnimConfig.getAudioUrl()) == null || StringsKt.V(audioUrl) || openingAnimConfig.getDailyMaxCount() <= 0) ? false : true;
    }

    public static void c() {
        UserSysConfigInfo userSysConfigInfoT = k.k.t();
        OpeningAnimConfig openingAnimCfg = userSysConfigInfoT != null ? userSysConfigInfoT.getOpeningAnimCfg() : null;
        if (openingAnimCfg == null || !b(openingAnimCfg) || r32.z().booleanValue()) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new OpeningAnimResourceManager$prefetchIfNeeded$2(openingAnimCfg, null));
    }

    public static final File d(File file, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists() || file2.length() <= 0) {
            return null;
        }
        return file2;
    }
}
