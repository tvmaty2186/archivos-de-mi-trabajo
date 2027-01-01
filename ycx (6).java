package com.bytedance.sdk.openadsdk.ul;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.zb.ycx.ea;
import com.bytedance.sdk.component.zb.ycx.jw;
import com.bytedance.sdk.component.zb.ycx.lt;
import com.bytedance.sdk.component.zb.ycx.lud;
import com.bytedance.sdk.component.zb.ycx.ok;
import com.bytedance.sdk.component.zb.ycx.ry;
import com.bytedance.sdk.component.zb.ycx.syc;
import com.bytedance.sdk.component.zb.ycx.xkz;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx implements INetWork {
    protected ea ycx;
    protected ea zb;

    public ycx() {
        ea.ycx ycxVar = new ea.ycx();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.ycx = ycxVar.ycx(10L, timeUnit).zb(10L, timeUnit).sya(10L, timeUnit).ycx();
        this.zb = new ea.ycx().ycx(10L, timeUnit).zb(30L, timeUnit).sya(30L, timeUnit).ycx();
    }

    private Map<String, String> ycx(lt ltVar) {
        if (ltVar == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < ltVar.ycx(); i2++) {
            map.put(ltVar.ycx(i2), ltVar.zb(i2));
        }
        return map;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        xkz xkzVarZb = this.ycx.ycx(new ok.ycx().ycx().zb(str).ycx("gecko").zb()).zb();
        syc sycVarLt = xkzVarZb.lt();
        return new Response(ycx(xkzVarZb.ul()), (xkzVarZb.sya() != 200 || sycVarLt == null) ? null : sycVarLt.zb(), xkzVarZb.sya(), xkzVarZb.lud());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        lud.ycx ycxVar = new lud.ycx();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                ycxVar.ycx((String) pair.first, (String) pair.second);
            }
        }
        xkz xkzVarZb = this.ycx.ycx(new ok.ycx().zb(str).ycx((ry) ycxVar.ycx()).ycx("gecko").zb()).zb();
        syc sycVarLt = xkzVarZb.lt();
        return new Response(ycx(xkzVarZb.ul()), (xkzVarZb.sya() != 200 || sycVarLt == null) ? null : sycVarLt.zb(), xkzVarZb.sya(), xkzVarZb.lud());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) throws Exception {
        BufferedInputStream bufferedInputStream = null;
        int i2 = 0;
        try {
            try {
                xkz xkzVarZb = this.zb.ycx(new ok.ycx().ycx().ycx("gecko").zb(str).zb()).zb();
                int iSya = xkzVarZb.sya();
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(xkzVarZb.lt().sya());
                    try {
                        byte[] bArr = new byte[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
                        while (true) {
                            int i3 = bufferedInputStream2.read(bArr, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                            if (i3 == -1) {
                                CloseableUtils.close(bufferedInputStream2);
                                return;
                            }
                            bufferOutputStream.write(bArr, 0, i3);
                        }
                    } catch (Exception e) {
                        e = e;
                        i2 = iSya;
                        bufferedInputStream = bufferedInputStream2;
                        sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "f+srlBawfemFXuBSnho=", "X+E6mw+zaMOmQ9tY", 136);
                        throw new RuntimeException("downloadFile failed, code: " + i2 + ", url:" + str + ", caused by:" + e.getMessage(), e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        CloseableUtils.close(bufferedInputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i2 = iSya;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.ycx.ycx(new ok.ycx().ycx().zb(str).ycx("gecko").zb()).ycx(new com.bytedance.sdk.component.zb.ycx.sya() { // from class: com.bytedance.sdk.openadsdk.ul.ycx.1
            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.zb.ycx.sya
            public void ycx(com.bytedance.sdk.component.zb.ycx.zb zbVar, xkz xkzVar) throws IOException {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        xkz xkzVarZb = this.ycx.ycx(new ok.ycx().zb(str).ycx(ry.ycx(jw.ycx("application/json; charset=utf-8"), str2)).ycx("gecko").zb()).zb();
        syc sycVarLt = xkzVarZb.lt();
        return new Response(ycx(xkzVarZb.ul()), (xkzVarZb.sya() != 200 || sycVarLt == null) ? null : sycVarLt.zb(), xkzVarZb.sya(), xkzVarZb.lud());
    }
}
