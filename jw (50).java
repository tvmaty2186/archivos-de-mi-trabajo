package com.bytedance.adsdk.ycx.zb.sya.ycx;

import defpackage.zg0;
import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends lt {
    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        com.bytedance.adsdk.ycx.zb.zb.ycx ycxVarPollFirst;
        if (')' != ycx(i2, str)) {
            return ycxVar.ycx(str, i2, deque);
        }
        LinkedList<com.bytedance.adsdk.ycx.zb.zb.ycx> linkedList = new LinkedList();
        while (true) {
            ycxVarPollFirst = deque.pollFirst();
            if (ycxVarPollFirst == null || ycxVarPollFirst.ycx() == com.bytedance.adsdk.ycx.zb.dj.dj.LEFT_PAREN || ((ycxVarPollFirst instanceof com.bytedance.adsdk.ycx.zb.zb.ycx.jc) && ycxVarPollFirst.ycx() == com.bytedance.adsdk.ycx.zb.dj.zb.METHOD && !((com.bytedance.adsdk.ycx.zb.zb.ycx.jc) ycxVarPollFirst).sya())) {
                break;
            }
            linkedList.addFirst(ycxVarPollFirst);
        }
        if (ycxVarPollFirst == null) {
            zg0.p(str.substring(0, i2));
            return 0;
        }
        if (ycxVarPollFirst.ycx() != com.bytedance.adsdk.ycx.zb.dj.zb.METHOD) {
            deque.push(com.bytedance.adsdk.ycx.zb.lud.zb.ycx(linkedList, str, i2));
            return i2 + 1;
        }
        com.bytedance.adsdk.ycx.zb.zb.ycx.jc jcVar = (com.bytedance.adsdk.ycx.zb.zb.ycx.jc) ycxVarPollFirst;
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        for (com.bytedance.adsdk.ycx.zb.zb.ycx ycxVar2 : linkedList) {
            if (ycxVar2.ycx() == com.bytedance.adsdk.ycx.zb.dj.dj.COMMA) {
                linkedList2.add(com.bytedance.adsdk.ycx.zb.lud.zb.ycx(linkedList3, str, i2));
                linkedList3.clear();
            } else {
                linkedList3.addLast(ycxVar2);
            }
        }
        if (!linkedList3.isEmpty()) {
            linkedList2.add(com.bytedance.adsdk.ycx.zb.lud.zb.ycx(linkedList3, str, i2));
        }
        jcVar.ycx((com.bytedance.adsdk.ycx.zb.zb.ycx[]) linkedList2.toArray(new com.bytedance.adsdk.ycx.zb.zb.ycx[linkedList2.size()]));
        jcVar.ycx(true);
        int i3 = i2 + 1;
        deque.push(jcVar);
        return i3;
    }
}
