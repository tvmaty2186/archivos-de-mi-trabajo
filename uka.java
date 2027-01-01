package defpackage;

import androidx.appcompat.app.AppCompatActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class uka {
    public final AppCompatActivity a;
    public final int b;
    public final ds5 c;
    public final VipLimitTimeDiscountManager$DialogShowScene[] d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f4298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final cy7 f4299i;
    public final Integer j;
    public final ReportBean k;
    public final EpisodeEntity l;
    public final EnterStoreBookData m;
    public final boolean n;
    public final Function0 o;
    public final Function0 p;
    public final Function1 q;
    public final Function2 r;
    public final Function2 s;

    public uka(AppCompatActivity appCompatActivity, int i2, ds5 ds5Var, VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr, boolean z, boolean z2, Integer num, cy7 cy7Var, Integer num2, ReportBean reportBean, EpisodeEntity episodeEntity, EnterStoreBookData enterStoreBookData, boolean z3, Function0 function0, Function0 function1, Function1 function2, Function2 function3, Function2 function4, int i3) {
        ds5 ds5Var2 = (i3 & 4) != 0 ? appCompatActivity : ds5Var;
        VipLimitTimeDiscountManager$DialogShowScene[] vipLimitTimeDiscountManager$DialogShowSceneArr2 = (i3 & 8) != 0 ? new VipLimitTimeDiscountManager$DialogShowScene[0] : vipLimitTimeDiscountManager$DialogShowSceneArr;
        boolean z4 = (i3 & 32) != 0 ? true : z2;
        boolean z5 = (i3 & 64) == 0;
        Integer num3 = (i3 & 128) != 0 ? null : num;
        cy7 cy7Var2 = (i3 & 256) != 0 ? null : cy7Var;
        Integer num4 = (i3 & 512) != 0 ? null : num2;
        EpisodeEntity episodeEntity2 = (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : episodeEntity;
        EnterStoreBookData enterStoreBookData2 = (i3 & 4096) != 0 ? null : enterStoreBookData;
        boolean z6 = (i3 & 8192) == 0 ? z3 : false;
        Function0 function5 = (i3 & 16384) != 0 ? null : function0;
        Function0 function6 = (32768 & i3) != 0 ? null : function1;
        Function1 function7 = (65536 & i3) != 0 ? null : function2;
        Function2 function8 = (i3 & 131072) != 0 ? null : function3;
        Function2 function9 = (i3 & 262144) != 0 ? null : function4;
        reportBean.getClass();
        this.a = appCompatActivity;
        this.b = i2;
        this.c = ds5Var2;
        this.d = vipLimitTimeDiscountManager$DialogShowSceneArr2;
        this.e = z;
        this.f = z4;
        this.g = z5;
        this.f4298h = num3;
        this.f4299i = cy7Var2;
        this.j = num4;
        this.k = reportBean;
        this.l = episodeEntity2;
        this.m = enterStoreBookData2;
        this.n = z6;
        this.o = function5;
        this.p = function6;
        this.q = function7;
        this.r = function8;
        this.s = function9;
    }
}
