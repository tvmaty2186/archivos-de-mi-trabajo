package com.bytedance.sdk.component.lt.ycx.ycx;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ul;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements dj {
    private ul dj;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ea;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx fby;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx jc;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx jw;
    private com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lud lt;
    private com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lt lud;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ok;
    private com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.zb sya;
    private com.bytedance.sdk.component.lt.ycx.dj.zb.ycx ul;
    private com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.dj ycx;
    private com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx zb;

    public sya() {
        Context contextLud = com.bytedance.sdk.component.lt.ycx.ul.lt().lud();
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx()) {
            this.ul = com.bytedance.sdk.component.lt.ycx.ul.lt().ea();
            this.ycx = new com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.dj(contextLud, this.ul);
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lud()) {
            if (com.bytedance.sdk.component.lt.ycx.ul.lt().jw() != null) {
                this.jw = com.bytedance.sdk.component.lt.ycx.ul.lt().jw();
            } else {
                this.jw = com.bytedance.sdk.component.lt.ycx.ul.lt().ok();
            }
            this.sya = new com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.zb(contextLud, this.jw);
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.zb()) {
            this.fby = com.bytedance.sdk.component.lt.ycx.ul.lt().ok();
            this.zb = new com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx(contextLud, this.fby);
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.sya()) {
            this.jc = com.bytedance.sdk.component.lt.ycx.ul.lt().ok();
            this.dj = new ul(contextLud, this.jc);
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.dj()) {
            this.ea = com.bytedance.sdk.component.lt.ycx.ul.lt().ry();
            this.lud = new com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lt(contextLud, this.ea);
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lt()) {
            this.ok = com.bytedance.sdk.component.lt.ycx.ul.lt().xkz();
            this.lt = new com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lud(contextLud, this.ok);
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public void ycx(int i2, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        if (list == null || list.size() == 0 || list.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar = list.get(0);
        if (i2 == 200 || i2 == -1) {
            com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx ycxVar2 = com.bytedance.sdk.component.lt.ycx.zb.dj.dj;
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar2.uz(), list.size());
            if (i2 != 200) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(ycxVar2.ui(), list.size());
            }
            if (ycxVar.dj() == 0 && ycxVar.lud() == 1) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx()) {
                    this.ycx.zb(list);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 3 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lud()) {
                    this.sya.zb(list);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 0 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.zb()) {
                    this.zb.zb(list);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 1 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.sya()) {
                    this.dj.zb(list);
                }
            } else if (ycxVar.dj() == 1 && ycxVar.lud() == 3) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.dj()) {
                    this.lud.zb(list);
                }
            } else if (ycxVar.dj() == 2 && ycxVar.lud() == 3 && com.bytedance.sdk.component.lt.ycx.zb.ycx.lt()) {
                this.lt.zb(list);
            }
        }
    }

    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> zb(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, int i2) {
        if (ycxVar.dj() == 0 && ycxVar.lud() == 1 && com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx()) {
            if (this.ul.zb() <= i2) {
                return null;
            }
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx = this.ycx.ycx(this.ul.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
            if (listYcx != null && listYcx.size() != 0) {
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.tru(), 1);
            }
            return listYcx;
        }
        if (ycxVar.dj() == 3 && ycxVar.lud() == 2 && com.bytedance.sdk.component.lt.ycx.zb.ycx.lud()) {
            if (this.jw.zb() > i2) {
                return this.sya.ycx(this.jw.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
            }
        } else if (ycxVar.dj() == 0 && ycxVar.lud() == 2 && com.bytedance.sdk.component.lt.ycx.zb.ycx.zb()) {
            if (this.fby.zb() > i2) {
                List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx2 = this.zb.ycx(this.fby.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
                if (listYcx2 != null && listYcx2.size() != 0) {
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.bhi(), 1);
                }
                return listYcx2;
            }
        } else if (ycxVar.dj() == 1 && ycxVar.lud() == 2 && com.bytedance.sdk.component.lt.ycx.zb.ycx.sya()) {
            if (this.jc.zb() > i2) {
                List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx3 = this.dj.ycx(this.jc.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
                if (listYcx3 != null && listYcx3.size() != 0) {
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.av(), 1);
                }
                return listYcx3;
            }
        } else if (ycxVar.dj() == 1 && ycxVar.lud() == 3 && com.bytedance.sdk.component.lt.ycx.zb.ycx.dj()) {
            if (this.ea.zb() > i2) {
                List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx4 = this.lud.ycx(this.ea.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
                if (listYcx4 != null && listYcx4.size() != 0) {
                    com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.rmf(), 1);
                }
                return listYcx4;
            }
        } else if (ycxVar.dj() == 2 && ycxVar.lud() == 3 && com.bytedance.sdk.component.lt.ycx.zb.ycx.lt() && this.ok.zb() > i2) {
            return this.lt.ycx(this.ok.zb() - i2, DynamicRoomEventStore.ID_COLUMN);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, int i2) {
        if (ycxVar == null) {
            return;
        }
        try {
            ycxVar.zb(System.currentTimeMillis());
            if (ycxVar.dj() == 0 && ycxVar.lud() == 1) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx()) {
                    this.ycx.ycx(ycxVar);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 3 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lud()) {
                    this.sya.ycx(ycxVar);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 0 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.zb()) {
                    this.zb.ycx(ycxVar);
                    return;
                }
                return;
            }
            if (ycxVar.dj() == 1 && ycxVar.lud() == 2) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.sya()) {
                    this.dj.ycx(ycxVar);
                }
            } else if (ycxVar.dj() == 1 && ycxVar.lud() == 3) {
                if (com.bytedance.sdk.component.lt.ycx.zb.ycx.dj()) {
                    this.lud.ycx(ycxVar);
                }
            } else if (ycxVar.dj() == 2 && ycxVar.lud() == 3 && com.bytedance.sdk.component.lt.ycx.zb.ycx.lt()) {
                this.lt.ycx(ycxVar);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.rmy(), 1);
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(int i2, int i3, List<String> list) {
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx()) {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx = this.ycx.ycx(DynamicRoomEventStore.ID_COLUMN);
            if (ycx(listYcx, list)) {
                listYcx.size();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.tn(), 1);
                return listYcx;
            }
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lud()) {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx2 = this.sya.ycx(DynamicRoomEventStore.ID_COLUMN);
            if (ycx(listYcx2, list)) {
                listYcx2.size();
                return listYcx2;
            }
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.zb()) {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx3 = this.zb.ycx(DynamicRoomEventStore.ID_COLUMN);
            if (ycx(listYcx3, list)) {
                listYcx3.size();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dv(), 1);
                return listYcx3;
            }
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.sya()) {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listZb = this.dj.zb(DynamicRoomEventStore.ID_COLUMN);
            if (ycx(listZb, list)) {
                listZb.size();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.oty(), 1);
                return listZb;
            }
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.dj()) {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listZb2 = this.lud.zb(DynamicRoomEventStore.ID_COLUMN);
            if (ycx(listZb2, list)) {
                listZb2.size();
                com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.hf(), 1);
                return listZb2;
            }
        }
        if (!com.bytedance.sdk.component.lt.ycx.zb.ycx.lt()) {
            return null;
        }
        List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listZb3 = this.lt.zb(DynamicRoomEventStore.ID_COLUMN);
        if (!ycx(listZb3, list)) {
            return null;
        }
        listZb3.size();
        return listZb3;
    }

    private boolean ycx(List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.lt.ycx.dj.ycx> it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.lt.ycx.dj.ycx next = it.next();
                    if (next != null) {
                        String strSya = next.sya();
                        if (!TextUtils.isEmpty(strSya) && list2.contains(strSya)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public boolean ycx(int i2, boolean z) {
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lud ludVar;
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lt ltVar;
        ul ulVar;
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx ycxVar;
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.zb zbVar;
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.dj djVar;
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.ycx() && (djVar = this.ycx) != null && djVar.ycx(i2)) {
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.xkz(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.lud() && (zbVar = this.sya) != null && zbVar.ycx(i2)) {
            return true;
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.zb() && (ycxVar = this.zb) != null && ycxVar.ycx(i2)) {
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.syc(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.lt.ycx.zb.ycx.sya() && (ulVar = this.dj) != null && ulVar.ycx(i2)) {
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.dy(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.lt.ycx.zb.ycx.dj() || (ltVar = this.lud) == null || !ltVar.ycx(i2)) {
            return com.bytedance.sdk.component.lt.ycx.zb.ycx.lt() && (ludVar = this.lt) != null && ludVar.ycx(i2);
        }
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.wie(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public void ycx(int i2, long j) {
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.dj djVar = this.ycx;
        if (djVar != null) {
            djVar.ycx(i2, j);
        }
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.zb zbVar = this.sya;
        if (zbVar != null) {
            zbVar.ycx(i2, j);
        }
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.ycx(i2, j);
        }
        ul ulVar = this.dj;
        if (ulVar != null) {
            ulVar.ycx(i2, j);
        }
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lt ltVar = this.lud;
        if (ltVar != null) {
            ltVar.ycx(i2, j);
        }
        com.bytedance.sdk.component.lt.ycx.ycx.ycx.ycx.lud ludVar = this.lt;
        if (ludVar != null) {
            ludVar.ycx(i2, j);
        }
    }
}
