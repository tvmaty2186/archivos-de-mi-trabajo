package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.model.wwx;
import com.bytedance.sdk.openadsdk.utils.dc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private final lt.ycx fby;
    private final lt.zb lt;
    private final View.OnAttachStateChangeListener ul;
    private wwx ycx;
    private lt zb;
    private List<ycx> sya = new ArrayList();
    private final String dj = "BannerSwiperManager";
    private int lud = -1;

    public lud(wwx wwxVar, Context context, int i2, int i3) {
        lt.zb zbVar = new lt.zb() { // from class: com.bytedance.sdk.openadsdk.core.dj.lud.1
            @Override // com.bytedance.sdk.openadsdk.core.dj.lt.zb
            public void ycx(boolean z) {
                lud ludVar = lud.this;
                try {
                    if (z) {
                        ludVar.dj();
                    } else {
                        ludVar.sya();
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauWtCJWtJPoRCuKVzrP9FS", "VOAanA24ZtCmRdRInzKoKVXpKJE=", 68);
                }
            }
        };
        this.lt = zbVar;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.lud.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                lud.this.lud();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (lud.this.sya != null && !lud.this.sya.isEmpty()) {
                    for (int i4 = 0; i4 < lud.this.sya.size(); i4++) {
                        ((ycx) lud.this.sya.get(i4)).lt();
                    }
                }
                lud.this.lud = -1;
                if (lud.this.zb != null) {
                    lud.this.zb.dj();
                }
            }
        };
        this.ul = onAttachStateChangeListener;
        lt.ycx ycxVar = new lt.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.lud.3
            @Override // com.bytedance.sdk.openadsdk.core.dj.lt.ycx
            public void ycx(boolean z) {
                lud ludVar = lud.this;
                if (z) {
                    ludVar.dj();
                } else {
                    ludVar.sya();
                }
            }
        };
        this.fby = ycxVar;
        this.ycx = wwxVar;
        lt ltVar = new lt(context);
        this.zb = ltVar;
        ltVar.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.zb.setSwiperWindowFocusChangedListener(zbVar);
        this.zb.setSwiperVisibleChangeListener(ycxVar);
        ycx(context, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj() {
        lt ltVar;
        wwx wwxVar = this.ycx;
        if (wwxVar != null && wwxVar.zb() == 1 && (ltVar = this.zb) != null) {
            ltVar.lud();
        }
        int i2 = this.lud;
        if (i2 >= 0) {
            ycx(i2);
            zb(this.lud);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void lud() {
        if (this.ycx == null) {
            this.ycx = new wwx();
        }
        this.zb.ycx(TextUtils.equals(this.ycx.ycx(), "vertical") ? 1 : 0).ycx("dot").sya(false).dj(this.ycx.dj() == 1).ycx(this.ycx.zb() == 1).sya(this.ycx.jw()).lud(this.ycx.jc() == 1).dj(this.ycx.fby()).zb(this.ycx.sya() == 1).jw(this.ycx.lud()).jc(this.ycx.lt()).fby(this.ycx.ul());
        this.zb.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.ul.sya() { // from class: com.bytedance.sdk.openadsdk.core.dj.lud.4
            @Override // com.bytedance.adsdk.ugeno.ul.sya
            public void ycx(boolean z, int i2) {
                if (i2 == 1 || i2 == 2) {
                    lud.this.zb(-1);
                } else if (i2 == 0) {
                    lud ludVar = lud.this;
                    ludVar.ycx(ludVar.lud);
                }
            }

            @Override // com.bytedance.adsdk.ugeno.ul.sya
            public void ycx(boolean z, int i2, int i3, boolean z2, boolean z3) {
                lud.this.sya(i2);
                lud.this.lud = i2;
                lud.this.ycx(i2);
                lud.this.zb(i2);
            }

            @Override // com.bytedance.adsdk.ugeno.ul.sya
            public void ycx(boolean z, int i2, float f, int i3) {
            }
        });
        zb(this.sya);
        this.zb.sya();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(int i2) {
        ycx ycxVar;
        try {
            int i3 = this.lud;
            if (i3 != -1 && i3 != i2 && (ycxVar = this.sya.get(i3)) != null) {
                ycxVar.dj();
                ycxVar.fby();
            }
            ycx ycxVar2 = this.sya.get(i2);
            if (ycxVar2 != null) {
                ycxVar2.lud();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauWtCJWtJPoRCuKVzrPw==", "Ses9mhGoTNGFRMM=", 191);
        }
    }

    public void ycx() {
        if (this.zb != null) {
            try {
                List<ycx> list = this.sya;
                if (list != null && !list.isEmpty()) {
                    for (int i2 = 0; i2 < this.sya.size(); i2++) {
                        this.sya.get(i2).ul();
                    }
                }
                this.lud = -1;
                this.zb.dj();
                this.zb.setSwiperWindowFocusChangedListener(null);
                this.zb.setSwiperVisibleChangeListener(null);
                this.zb.removeOnAttachStateChangeListener(this.ul);
                this.zb = null;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauWtCJWtJPoRCuKVzrPw==", "X+s+gRGzcA==", 260);
            }
        }
    }

    public void zb(int i2) {
        ycx ycxVar;
        for (int i3 = 0; i3 < this.sya.size(); i3++) {
            try {
                if (i3 != i2 && (ycxVar = this.sya.get(i3)) != null) {
                    ycxVar.jw();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauWtCJWtJPoRCuKVzrPw==", "S+84hgaTfc+FWOFUiBSvOw==", 231);
                th.getMessage();
                return;
            }
        }
    }

    private void zb(List<ycx> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zb.ycx(list.get(i2).ycx());
        }
    }

    public View zb() {
        return this.zb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        lt ltVar;
        wwx wwxVar = this.ycx;
        if (wwxVar != null && wwxVar.zb() == 1 && (ltVar = this.zb) != null) {
            ltVar.lt();
        }
        if (this.lud >= 0) {
            zb(-1);
        }
    }

    public void ycx(Context context, float f, float f2) {
        int iZb = dc.zb(context, f);
        int iZb2 = dc.zb(context, f2);
        ViewGroup.LayoutParams layoutParams = this.zb.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iZb, iZb2);
        }
        layoutParams.width = iZb;
        layoutParams.height = iZb2;
        this.zb.setLayoutParams(layoutParams);
    }

    public void ycx(List<ycx> list) {
        this.sya = list;
    }

    public void ycx(final int i2) {
        ycx ycxVar;
        try {
            final int size = this.sya.size();
            if (i2 < size && (ycxVar = this.sya.get(i2)) != null) {
                ycxVar.ycx(new com.bytedance.sdk.openadsdk.ycx.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.dj.lud.5
                    @Override // com.bytedance.sdk.openadsdk.ycx.ycx.zb
                    public void ycx() {
                        int i3 = i2 + 1;
                        if (i3 >= size) {
                            return;
                        }
                        lud.this.ycx(i3);
                    }
                });
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauWtCJWtJPoRCuKVzrPw==", "S+IsjCCpe9WFRMNrhRWlJw==", 215);
            th.getMessage();
        }
    }
}
