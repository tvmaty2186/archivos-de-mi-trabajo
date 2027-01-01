package com.newleaf.app.android.victor.skin;

import android.content.Context;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.bean.SkinConfig;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import com.opensource.svgaplayer.SVGACache$Type;
import defpackage.abc;
import defpackage.do3;
import defpackage.g46;
import defpackage.g58;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.nt2;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.q29;
import defpackage.rv;
import defpackage.u82;
import defpackage.uq1;
import defpackage.x94;
import defpackage.yz0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.Reader;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final String b;
    public static final String c;
    public static final Lazy d;
    public g46 a;

    static {
        String absolutePath = AppConfig.INSTANCE.getApplication().getCacheDir().getAbsolutePath();
        b = absolutePath;
        c = do3.i(absolutePath, "/vSkin");
        d = kotlin.a.b(new nt2(21));
    }

    public final void a() {
        SkinConfig skin_cfg;
        String url;
        k kVar = k.k;
        if (kVar.r().getFestival_skin_switch()) {
            SkinConfig skin_cfg2 = kVar.r().getSkin_cfg();
            String version = skin_cfg2 != null ? skin_cfg2.getVersion() : null;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if ((Intrinsics.b(version, g58Var.e("festival_skin_version")) && new File(c).exists()) || (skin_cfg = kVar.r().getSkin_cfg()) == null || (url = skin_cfg.getUrl()) == null) {
                return;
            }
            uq1 uq1VarC = abc.c();
            pa2 pa2Var = ow2.a;
            ki1.C(uq1VarC, u82.b, null, new FestivalSkinManager$downloadSkin$1(url, this, null), 2);
        }
    }

    public final void b() {
        FestivalSkinBean festivalSkinBean;
        FestivalSkinBean.Resources resources;
        FestivalSkinBean.HomeTabbar home_tabbar;
        String str = c;
        if (!new File(do3.i(str, "/vSkin.json")).exists()) {
            if (this.a != null) {
                rv.B("skin update error: ".concat("skin file is not exist"));
                return;
            }
            return;
        }
        try {
            FileReader fileReader = new FileReader(str + "/vSkin.json");
            try {
                Object objFromJson = new Gson().fromJson((Reader) fileReader, (Class<Object>) FestivalSkinBean.class);
                objFromJson.getClass();
                festivalSkinBean = (FestivalSkinBean) objFromJson;
                fileReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(fileReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            yz0.p("FestivalSkinBean json parse exception: ", e);
            festivalSkinBean = null;
        }
        if (festivalSkinBean != null && (home_tabbar = festivalSkinBean.getHome_tabbar()) != null) {
            home_tabbar.setV_img_tabselect_home(str + "/" + home_tabbar.getV_img_tabselect_home());
            home_tabbar.setV_img_tabselect_foryou(str + "/" + home_tabbar.getV_img_tabselect_foryou());
            home_tabbar.setV_img_tabselect_library(str + "/" + home_tabbar.getV_img_tabselect_library());
            home_tabbar.setV_img_tabselect_rewards(str + "/" + home_tabbar.getV_img_tabselect_rewards());
            home_tabbar.setV_img_tabselect_profile(str + "/" + home_tabbar.getV_img_tabselect_profile());
            home_tabbar.setV_img_tabunselect_home(str + "/" + home_tabbar.getV_img_tabunselect_home());
            home_tabbar.setV_img_tabunselect_foryou(str + "/" + home_tabbar.getV_img_tabunselect_foryou());
            home_tabbar.setV_img_tabunselect_library(str + "/" + home_tabbar.getV_img_tabunselect_library());
            home_tabbar.setV_img_tabunselect_rewards(str + "/" + home_tabbar.getV_img_tabunselect_rewards());
            home_tabbar.setV_img_tabunselect_profile(str + "/" + home_tabbar.getV_img_tabunselect_profile());
        }
        if (festivalSkinBean == null || (resources = festivalSkinBean.getResources()) == null) {
            return;
        }
        resources.setResource_rewards_svg(str + "/" + resources.getResource_rewards_svg());
        File file = new File(resources.getResource_rewards_svg());
        if (!file.exists()) {
            rv.B("getSkinConfigData(), svgaFile not exist");
            g46 g46Var = this.a;
            if (g46Var != null) {
                g46Var.a(festivalSkinBean);
                return;
            }
            return;
        }
        a aVar = new a(resources, this, festivalSkinBean);
        Set set = x94.a;
        Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
        applicationContext.getClass();
        FileInputStream fileInputStream = new FileInputStream(file);
        SVGACache$Type sVGACache$Type = q29.a;
        x94.e(applicationContext, fileInputStream, q29.b(resources.getResource_rewards_svg()), aVar, "resource_rewards_svg.svga");
    }

    public final void c() {
        this.a = null;
    }
}
