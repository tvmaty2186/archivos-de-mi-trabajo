package com.bytedance.sdk.openadsdk.core.syc.dj;

import com.bykv.vk.openvk.ycx.ycx.zb.sya.dj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends dj {
    private final ycx dj;
    private final List<zb> ycx = Collections.synchronizedList(new ArrayList());
    private int zb = 1;
    private int sya = 1;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb extends com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx {
        void ycx(int i2, int i3);
    }

    public sya() {
        ycx ycxVar = new ycx();
        this.dj = ycxVar;
        super.ycx(ycxVar);
        ycx(500);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.dj
    public long pmi() {
        long jPmi = super.pmi();
        return this.zb == 1 ? jPmi : (((long) (this.sya - 1)) * super.wie()) + jPmi;
    }

    public void sya(int i2) {
        this.zb = Math.max(1, i2);
    }

    public int thx() {
        return this.sya;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.dj
    public long wie() {
        return super.wie() * ((long) this.zb);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.dj
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx interfaceC0044ycx) {
        if (!(interfaceC0044ycx instanceof zb)) {
            super.ycx(interfaceC0044ycx);
        } else {
            if (this.ycx.contains(interfaceC0044ycx)) {
                return;
            }
            this.ycx.add((zb) interfaceC0044ycx);
        }
    }

    public static /* synthetic */ int ycx(sya syaVar) {
        int i2 = syaVar.sya;
        syaVar.sya = i2 + 1;
        return i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx {
        private ycx() {
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void dj(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).dj(ycxVar);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void lud(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).lud(ycxVar);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void sya(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).sya(ycxVar);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            sya.ycx(sya.this);
            int i2 = sya.this.sya;
            int i3 = sya.this.zb;
            sya syaVar = sya.this;
            if (i2 > i3) {
                Iterator it = syaVar.ycx.iterator();
                while (it.hasNext()) {
                    ((zb) it.next()).ycx(ycxVar);
                }
            } else {
                Iterator it2 = syaVar.ycx.iterator();
                while (it2.hasNext()) {
                    ((zb) it2.next()).ycx(sya.this.sya, sya.this.zb);
                }
                sya.this.jw();
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).zb(ycxVar);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void zb(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).zb(ycxVar, i2);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, long j) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, j);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx ycxVar2) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, ycxVar2);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, boolean z) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, z);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, i2, i3);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2, int i3, int i4) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, i2, i3, i4);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, int i2) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, i2);
            }
        }

        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.ycx.InterfaceC0044ycx
        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVar, long j, long j2) {
            Iterator it = sya.this.ycx.iterator();
            while (it.hasNext()) {
                ((zb) it.next()).ycx(ycxVar, j, j2);
            }
        }
    }
}
