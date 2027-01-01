package com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    public static final ConcurrentHashMap<String, zb> ycx = new ConcurrentHashMap<>();

    public static synchronized void ycx(Context context, com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx interfaceC0043ycx) {
        if (syaVar == null) {
            return;
        }
        try {
            ConcurrentHashMap<String, zb> concurrentHashMap = ycx;
            zb zbVar = concurrentHashMap.get(syaVar.wie());
            if (zbVar == null) {
                zbVar = new zb(context, syaVar);
                concurrentHashMap.put(syaVar.wie(), zbVar);
                syaVar.lt();
                syaVar.wie();
            }
            zbVar.ycx(interfaceC0043ycx);
            syaVar.lt();
            syaVar.wie();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        try {
            zb zbVarRemove = ycx.remove(syaVar.wie());
            if (zbVarRemove != null) {
                zbVarRemove.ycx(true);
            }
            syaVar.lt();
            syaVar.wie();
        } catch (Throwable th) {
            throw th;
        }
    }
}
