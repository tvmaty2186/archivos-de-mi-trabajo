package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.oty;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.tru;
import com.bytedance.sdk.openadsdk.core.wwx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ycx<L, A> {
    protected com.bytedance.sdk.component.fby.zb.sya dj;
    protected final Context ycx;
    protected final AtomicBoolean zb = new AtomicBoolean(false);
    protected final List<ycx<L, A>.dj> sya = Collections.synchronizedList(new ArrayList());
    private final hf.ycx lud = new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.6
        @Override // com.bytedance.sdk.component.utils.hf.ycx
        public void ycx(Context context, Intent intent, boolean z, int i2) {
            if (z) {
                ycx ycxVar = ycx.this;
                if (ycxVar.dj == null) {
                    ycxVar.dj = new zb("net connect task", ycxVar.sya);
                    com.bytedance.sdk.component.utils.jw.ycx().post(ycx.this.dj);
                }
            }
        }
    };

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class dj extends com.bytedance.sdk.component.fby.zb.sya {
        final com.bytedance.sdk.openadsdk.core.model.ycx sya;
        final tn ycx;
        final AdSlot zb;

        public dj(tn tnVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            super("VideoPreloadTask");
            this.ycx = tnVar;
            this.zb = adSlot;
            this.sya = ycxVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            tn tnVar = this.ycx;
            if (tnVar == null || tnVar.ci() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ycx);
            zbVarLt.ycx("material_meta", this.ycx);
            zbVarLt.ycx("ad_slot", this.zb);
            com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.dj.1
                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                    syc sycVarYcx = ycx.this.ycx();
                    dj djVar = dj.this;
                    sycVarYcx.ycx(djVar.zb, djVar.sya);
                }

                @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                }
            });
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class zb extends com.bytedance.sdk.component.fby.zb.sya {
        private final List<ycx<L, A>.dj> zb;

        public zb(String str, List<ycx<L, A>.dj> list) {
            super(str);
            this.zb = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<ycx<L, A>.dj> list = this.zb;
            if (list == null || list.isEmpty()) {
                ycx.this.dj = null;
                return;
            }
            ArrayList arrayList = new ArrayList(this.zb);
            this.zb.clear();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                try {
                    ((dj) obj).run();
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ee8+kDW1bcKPZthciDyhJlrpKIdHn2bJlEPZSIk1rz9V4iKUB4ho1Is=", "Sfsj", 575);
                    com.bytedance.sdk.component.utils.htf.ycx("BVL", "continue download task error", e);
                }
            }
            ycx.this.dj = null;
        }
    }

    public ycx(Context context) {
        this.ycx = context == null ? com.bytedance.sdk.openadsdk.core.pmi.ycx() : context.getApplicationContext();
        sya();
    }

    private void zb(final AdSlot adSlot, final L l) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, ycx(adSlot, false), zb(), new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.2
            boolean ycx = false;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                com.bytedance.sdk.openadsdk.core.model.ycx ycxVar2;
                if (ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    Object obj = l;
                    if (obj != null) {
                        ycx.this.ycx(obj, -3, com.bytedance.sdk.openadsdk.core.jw.ycx(-3));
                        syaVar.ycx(-3);
                        syaVar.sya(ycx.this.lt());
                        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
                        return;
                    }
                    return;
                }
                ycx ycxVar3 = ycx.this;
                Object objYcx = ycxVar3.ycx(ycxVar3.ycx, ycxVar, adSlot);
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.wwx.ycx.dj.ycx().ycx(ycxVar.lud().isEmpty() ? null : ycxVar.lud().get(0));
                    com.bytedance.sdk.openadsdk.dy.dj.ycx(ycxVar.ul(), System.currentTimeMillis() - jCurrentTimeMillis);
                }
                if (l == null || com.bytedance.sdk.openadsdk.core.pmi.dj().tru() != 0) {
                    ycxVar2 = ycxVar;
                } else {
                    ycx.this.ycx(adSlot, ycxVar, l, objYcx, this.ycx);
                    ycxVar2 = ycxVar;
                    objYcx = objYcx;
                }
                ycx.this.ycx(ycxVar2, objYcx, adSlot, false, l);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                Object obj = l;
                if (obj != null) {
                    ycx.this.ycx(obj, i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strYcx = ycx.this.ycx().ycx(adSlot.getCodeId(), true);
                TextUtils.isEmpty(strYcx);
                if (TextUtils.isEmpty(strYcx)) {
                    return null;
                }
                return strYcx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = ycx.this.ycx().ycx(ycxVar);
                this.ycx = zYcx;
                return zYcx;
            }
        });
    }

    public void dj() {
        if (this.zb.get()) {
            this.zb.set(false);
            try {
                hf.ycx(this.lud);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ee8+kDW1bcKPZthciDyhJlrpKIc=", "TuA/kAS1etOFWPlYmCOlK17nO5AR", 491);
            }
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.dj != null) {
            try {
                com.bytedance.sdk.component.utils.jw.ycx().removeCallbacks(this.dj);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ee8+kDW1bcKPZthciDyhJlrpKIc=", "XecjlA+1c8I=", 478);
            }
            this.dj = null;
        }
        dj();
    }

    public abstract int lt();

    public void lud() {
        try {
            ycx().ycx();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVk=", "ee8+kDW1bcKPZthciDyhJlrpKIc=", "WOIolBGdZcujS9RViQ==", 507);
        }
    }

    public void sya() {
        if (this.zb.get()) {
            return;
        }
        this.zb.set(true);
        hf.ycx(this.lud, this.ycx);
    }

    public abstract syc ycx();

    public abstract A ycx(Context context, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, AdSlot adSlot);

    public abstract Object ycx(A a);

    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, A a, AdSlot adSlot, boolean z, L l) {
        if (!z && ycxVar.lud() != null && !ycxVar.lud().isEmpty()) {
            List<tn> listLud = ycxVar.lud();
            com.bytedance.sdk.openadsdk.xkz.sya syaVarYcx = com.bytedance.sdk.openadsdk.xkz.sya.ycx();
            int iZb = com.bytedance.sdk.openadsdk.xkz.sya.zb();
            int i2 = 0;
            for (int i3 = 0; i3 < listLud.size() && i2 < iZb; i3++) {
                tn tnVar = listLud.get(i3);
                if (tnVar.pj()) {
                    syaVarYcx.ycx(tnVar);
                    i2++;
                }
            }
        }
        ycx<L, A>.sya syaVar = new sya(new C0091ycx(adSlot, ycxVar, l, false), ycxVar);
        ycx(ycxVar);
        for (int i4 = 0; i4 < ycxVar.lud().size(); i4++) {
            tn tnVar2 = ycxVar.lud().get(i4);
            int iIq = tnVar2.iq();
            if (i4 == 0 && iIq == 43) {
                tnVar2.ci().lt(0);
            }
            if (!com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar2)) {
                ycx(ycxVar, tnVar2, a, adSlot, z, syaVar);
            } else if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.lud()) {
                tnVar2.ci().lt(0);
                ycx(ycxVar, tnVar2, a, adSlot, z, syaVar);
            }
            if (ycxVar.jw() && iIq != 43) {
                return;
            }
        }
    }

    public abstract void ycx(L l, int i2, String str);

    public abstract void ycx(L l, Object obj);

    public abstract int zb();

    public abstract void zb(A a);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0091ycx {
        protected final boolean dj;
        protected final L sya;
        protected final AdSlot ycx;
        protected final com.bytedance.sdk.openadsdk.core.model.ycx zb;

        public C0091ycx(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, L l, boolean z) {
            this.ycx = adSlot;
            this.zb = ycxVar;
            this.sya = l;
            this.dj = z;
        }

        public void ycx(A a) {
            ycx.this.ycx(this.ycx, this.zb, this.sya, a, this.dj);
        }

        public void ycx(int i2, String str) {
            L l = this.sya;
            if (l != null) {
                ycx.this.ycx(l, i2, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(AdSlot adSlot) {
        ycx().ycx(adSlot.getCodeId());
    }

    private void zb(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(adSlot, ycx(adSlot, true), zb(), new wwx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.1
            boolean ycx = false;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                if (this.ycx || ycxVar.lud() == null || ycxVar.lud().isEmpty()) {
                    return;
                }
                ycx ycxVar2 = ycx.this;
                ycx.this.ycx(ycxVar, ycxVar2.ycx(ycxVar2.ycx, ycxVar, adSlot), adSlot, true, (Object) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                return ycx.this.ycx().ycx(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
                boolean zYcx = ycx.this.ycx().ycx(ycxVar);
                this.ycx = zYcx;
                return zYcx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
            }
        });
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class sya {
        protected final com.bytedance.sdk.openadsdk.core.model.ycx dj;
        protected final AtomicInteger sya;
        protected final ycx<L, A>.C0091ycx ycx;
        protected final AtomicBoolean zb;

        private sya(ycx<L, A>.C0091ycx c0091ycx, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
            this.zb = new AtomicBoolean(false);
            this.ycx = c0091ycx;
            this.dj = ycxVar;
            this.sya = new AtomicInteger(ycx());
        }

        private int ycx() {
            if (!this.dj.lt()) {
                return 0;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.dj.lud().size(); i3++) {
                tn tnVar = this.dj.lud().get(i3);
                if (tnVar != null && !av.sya(tnVar) && tnVar.ci() != null) {
                    i2++;
                }
            }
            return i2;
        }

        public void ycx(int i2, String str) {
            if (this.sya.decrementAndGet() > 0 || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.ycx(i2, str);
            com.bytedance.sdk.openadsdk.dy.dj.ycx("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.sya.1
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                @Nullable
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", sya.this.dj.sya());
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("choose_ad_load_error").zb(jSONObject.toString());
                }
            });
        }

        public void ycx(A a) {
            this.sya.decrementAndGet();
            if (this.ycx == null || !this.zb.compareAndSet(false, true)) {
                return;
            }
            this.ycx.ycx(a);
        }
    }

    public void ycx(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        zb(adSlot);
    }

    public void ycx(AdSlot adSlot, L l) {
        Objects.toString(adSlot);
        Objects.toString(l);
        zb(adSlot, l);
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        oty otyVarEa = ycxVar.ea();
        int iDy = ycxVar.jw() ? 10 : 1;
        if (otyVarEa != null) {
            iDy = otyVarEa.dy();
        }
        for (final int i2 = 0; i2 < ycxVar.lud().size() && i2 < iDy; i2++) {
            com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycxVar.lud().get(i2), new com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.3
                @Override // com.bytedance.sdk.openadsdk.core.syc.sya.ycx.InterfaceC0120ycx
                public void ycx(boolean z) {
                    com.bytedance.sdk.component.utils.htf.ycx("BVL", "onCachedResponse: i=" + i2 + ", isSuccess=" + z);
                }
            });
        }
    }

    private boolean ycx(boolean z, tn tnVar, AdSlot adSlot) {
        if (z) {
            return !av.sya(tnVar) && tn.lud(tnVar) && com.bytedance.sdk.openadsdk.core.pmi.dj().tru(adSlot.getCodeId()).dj == 1 && !com.bytedance.sdk.component.utils.pmi.dj(this.ycx);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(ycx<L, A>.sya syaVar) {
        return syaVar != null && com.bytedance.sdk.openadsdk.core.pmi.dj().tru() == 1;
    }

    private void ycx(tn tnVar, final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, final A a, final boolean z, final ycx<L, A>.sya syaVar) {
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(tnVar);
        zbVarLt.ycx("material_meta", tnVar);
        zbVarLt.ycx("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar2, int i2) {
                ycx.this.zb(a);
                boolean z2 = z;
                ycx ycxVar2 = ycx.this;
                if (z2) {
                    ycxVar2.ycx().ycx(adSlot, ycxVar);
                } else if (ycxVar2.ycx(syaVar)) {
                    syaVar.ycx(a);
                }
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar2, int i2, String str) {
                if (ycx.this.ycx(syaVar)) {
                    syaVar.ycx(i2, str);
                }
            }
        });
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, tn tnVar, A a, AdSlot adSlot, boolean z, ycx<L, A>.sya syaVar) {
        A a2;
        if (ycx(z, tnVar, adSlot)) {
            ycx((dj) new dj(tnVar, adSlot, ycxVar));
            return;
        }
        boolean zYcx = ycx((sya) syaVar);
        if (av.sya(tnVar)) {
            a2 = a;
            if (z) {
                ycx().ycx(adSlot, ycxVar);
            }
        } else if (!tn.lud(tnVar)) {
            a2 = a;
            if (z) {
                ycx().ycx(adSlot, ycxVar);
            }
        } else {
            if (tnVar.ci() == null) {
                return;
            }
            a2 = a;
            ycx(tnVar, adSlot, ycxVar, a2, z, syaVar);
            zYcx = false;
        }
        if (zYcx) {
            syaVar.ycx(a2);
        }
    }

    public void ycx(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, L l, A a, final boolean z) {
        com.bytedance.sdk.openadsdk.core.syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z2 = z;
                ycx ycxVar2 = ycx.this;
                if (z2) {
                    ycxVar2.sya(adSlot);
                } else {
                    ycxVar2.ycx().ycx(adSlot, ycxVar);
                    ycx.this.sya(adSlot);
                }
            }
        });
        if (l != null) {
            ycx(l, ycx(a));
        }
    }

    public void ycx(ycx<L, A>.dj djVar) {
        if (djVar == null) {
            return;
        }
        if (this.sya.size() > 0) {
            this.sya.remove(0);
        }
        this.sya.add(djVar);
    }

    public tru ycx(AdSlot adSlot, boolean z) {
        tru truVar = new tru();
        if (adSlot != null && (com.bytedance.sdk.openadsdk.core.pmi.dj().ry(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd())) {
            truVar.jw = 2;
        }
        if (zb() == 7) {
            truVar.zb = z ? 2 : 1;
            return truVar;
        }
        truVar.sya = z ? 2 : 1;
        return truVar;
    }

    public void ycx(String str, tn tnVar) {
        ycx().ycx(str, tnVar);
    }
}
