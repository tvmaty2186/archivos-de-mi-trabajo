package com.mbridge.msdk.config.component.midi;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.d;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.dynamic.baseview.cusview.CusPlayerView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.do3;
import defpackage.lw3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MidiCpt extends com.mbridge.msdk.config.component.base.a implements com.mbridge.msdk.config.component.vc.inter.a, d {
    private com.mbridge.msdk.config.component.midi.model.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CusPlayerView f1235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.dynamic.baseview.video.a f1236i;
    private com.mbridge.msdk.config.component.midi.monitor.b j;
    private com.mbridge.msdk.config.component.midi.monitor.a k;
    private String o;
    private String q;
    private String r;
    private int l = 0;
    private int m = 0;
    private int n = 0;
    private boolean p = false;

    private CusPlayerView c(String str) {
        ViewGroup viewGroupE = e();
        if (viewGroupE == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return (CusPlayerView) com.mbridge.msdk.config.dynamic.utils.d.a(viewGroupE, CusPlayerView.class);
        }
        View viewFindViewWithTag = viewGroupE.findViewWithTag(str);
        if (viewFindViewWithTag instanceof CusPlayerView) {
            return (CusPlayerView) viewFindViewWithTag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        p();
        com.mbridge.msdk.config.component.midi.monitor.a aVar = this.k;
        if (aVar != null) {
            aVar.i();
            this.k = null;
        }
        HashMap map = new HashMap();
        map.put(c.c("reason"), str);
        c("904008", map);
    }

    private void f() {
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView == null || this.g == null) {
            q0.b("MidiCpt", "check mute params is null");
            return;
        }
        if ((cusPlayerView.isSilent() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL).equals(this.g.e())) {
            return;
        }
        boolean zEquals = MBridgeConstans.ENDCARD_URL_TYPE_PL.equals(this.g.e());
        CusPlayerView cusPlayerView2 = this.f1235h;
        if (zEquals) {
            cusPlayerView2.openSound();
        } else {
            cusPlayerView2.closeSound();
        }
        c("904006", h());
    }

    private void g() {
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView != null) {
            cusPlayerView.stop();
        }
        c("904009", h());
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> h() {
        HashMap map = new HashMap();
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView == null) {
            q0.b("MidiCpt", "mbPlayerView is null in createProgressEventData");
            return map;
        }
        int iCeil = this.m;
        if (iCeil == 0) {
            iCeil = (int) Math.ceil(((double) cusPlayerView.getCurPosition()) / 1000.0d);
        }
        int duration = this.n;
        if (duration == 0) {
            duration = this.f1235h.getDuration();
        }
        int iA = this.l;
        if (iA == 0) {
            iA = a(iCeil, duration);
        }
        map.put(c.c("percent"), Integer.valueOf(iA));
        map.put(c.c("progress"), Integer.valueOf(iCeil));
        map.put(c.c("duration"), Integer.valueOf(this.n));
        map.put(c.c(CampaignEx.JSON_NATIVE_VIDEO_MUTE), this.f1235h.isSilent() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        com.mbridge.msdk.config.component.midi.model.a aVar = this.g;
        if (aVar == null || this.f1235h == null) {
            return;
        }
        String strB = aVar.b();
        try {
            if (c.c("315").equals(strB)) {
                this.p = true;
                l();
            } else if (c.c("307").equals(strB)) {
                this.p = false;
                g();
            } else if (c.c("316").equals(strB)) {
                this.p = false;
                k();
            } else if (c.c("335").equals(strB)) {
                this.p = true;
                o();
            }
            f();
        } catch (Exception e) {
            q0.b("MidiCpt", "Error executing player action: " + strB, e);
            e(do3.g(e, new StringBuilder("Error executing player action: ")));
        }
    }

    private void j() {
        com.mbridge.msdk.config.component.midi.model.a aVar;
        if (this.j == null && (aVar = this.g) != null && aVar.c() == 1) {
            this.j = new com.mbridge.msdk.config.component.midi.monitor.b();
        }
        if (this.k == null) {
            this.k = new com.mbridge.msdk.config.component.midi.monitor.a();
        }
        this.k.a(new a());
    }

    private void k() {
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView != null) {
            cusPlayerView.pause();
        }
        c("904003", h());
    }

    private void l() {
        if (this.g == null || this.f1235h == null) {
            e("play params is null");
            return;
        }
        if (TextUtils.isEmpty(this.o)) {
            e("Video URL is empty");
            return;
        }
        if (this.f1235h.isPlayIng()) {
            return;
        }
        if (!TextUtils.isEmpty(this.g.d())) {
            try {
                this.f1235h.requestAudioFocus(this.g.d());
            } catch (NumberFormatException e) {
                q0.b("MidiCpt", "Invalid mixWithOtherAudio value: " + this.g.d(), e);
            }
        }
        if (this.f1235h.getCurPosition() > 1) {
            o();
            return;
        }
        this.f1235h.initVideoData(this.o, this.f1236i);
        this.f1235h.setVideoGravity(this.g.i());
        if (this.g.h() > 0.0f) {
            this.f1235h.setVideoAspectRatio(this.g.h());
        }
        this.f1235h.playVideo();
        com.mbridge.msdk.config.component.midi.monitor.a aVar = this.k;
        if (aVar != null) {
            aVar.a(this.g.f());
        }
        c("904004", h());
    }

    private void n() {
        com.mbridge.msdk.config.component.midi.model.a aVar = this.g;
        if (aVar == null) {
            this.o = null;
            return;
        }
        String strJ = aVar.j();
        if (TextUtils.isEmpty(strJ)) {
            this.o = null;
            return;
        }
        if (strJ.equals(this.q) && !TextUtils.isEmpty(this.r)) {
            this.o = this.r;
            return;
        }
        this.q = strJ;
        String strD = d(strJ);
        this.r = strD;
        this.o = strD;
    }

    private void o() {
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView != null) {
            cusPlayerView.resumeStart();
        }
        c("904004", h());
    }

    private void p() {
        com.mbridge.msdk.config.component.midi.monitor.a aVar = this.k;
        if (aVar != null) {
            aVar.k();
            this.k.j();
        }
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> map) {
        if (map != null && !map.isEmpty() && this.g != null) {
            try {
                Object obj = map.get(c.c("16"));
                if (obj instanceof Map) {
                    Object obj2 = ((Map) obj).get(c.c("116"));
                    if (obj2 instanceof String) {
                        String strValueOf = String.valueOf(obj2);
                        if (!TextUtils.isEmpty(strValueOf)) {
                            return strValueOf.equals(this.g.j());
                        }
                    }
                }
            } catch (Throwable th) {
                q0.b("MidiCpt", th.getMessage());
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "904001";
        this.g = new com.mbridge.msdk.config.component.midi.model.a(map);
        n();
        try {
            CusPlayerView cusPlayerViewC = c(this.g.g());
            this.f1235h = cusPlayerViewC;
            if (cusPlayerViewC != null) {
                q0.c("MidiCpt", "CusPlayerView found from root view");
            } else {
                q0.b("MidiCpt", "Failed to get CusPlayerView from root view");
            }
        } catch (Exception e) {
            q0.b("MidiCpt", "Error getting CusPlayerView", e);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<com.mbridge.msdk.config.component.base.b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        a aVar = null;
        try {
            if (this.f1236i == null) {
                this.f1236i = new b(this, aVar);
            }
            if (this.g != null) {
                com.mbridge.msdk.foundation.same.threadpool.a.c().post(new lw3(this, 28));
            }
        } catch (Exception e) {
            q0.b("MidiCpt", "Error in execute", e);
            e(do3.g(e, new StringBuilder("Error in execute: ")));
        }
        arrayList.addAll(a(b("904011", (Map<String, Object>) null)));
        return arrayList;
    }

    public void m() {
        try {
            CusPlayerView cusPlayerView = this.f1235h;
            if (cusPlayerView != null) {
                cusPlayerView.stop();
                this.f1235h.release();
                this.f1235h = null;
            }
            com.mbridge.msdk.config.component.midi.monitor.a aVar = this.k;
            if (aVar != null) {
                aVar.i();
                this.k = null;
            }
            if (this.j != null) {
                this.j = null;
            }
            if (this.g != null) {
                this.g = null;
            }
            this.f1236i = null;
        } catch (Exception e) {
            q0.b("MidiCpt", "Error in release", e);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(String str) {
            MidiCpt.this.f(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str) {
            MidiCpt.this.f(str);
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a
        public void a(String str) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new com.mbridge.msdk.config.component.midi.a(this, str, 0));
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a
        public void b(String str) {
            q0.b("BufferState", "buffering timeout");
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new com.mbridge.msdk.config.component.midi.a(this, str, 1));
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a
        public void onBufferingEnd() {
            q0.b("BufferState", "buffering end");
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a
        public void onBufferingStart() {
            q0.b("BufferState", "buffering start");
        }

        @Override // com.mbridge.msdk.config.component.midi.monitor.a.InterfaceC0217a
        public void a(final String str, final int i2) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new Runnable() { // from class: com.mbridge.msdk.config.component.midi.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b(str, i2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str, int i2) {
            MidiCpt.this.a(str, i2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements com.mbridge.msdk.config.dynamic.baseview.video.a {
        private b() {
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void a(long j, long j2) {
            MidiCpt.this.m = Math.toIntExact(j);
            MidiCpt.this.n = Math.toIntExact(j2);
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.l = midiCpt.a(midiCpt.m, MidiCpt.this.n);
            HashMap map = new HashMap();
            map.put(c.c("percent"), Integer.valueOf(MidiCpt.this.l));
            map.put(c.c("progress"), Long.valueOf(j));
            map.put(c.c("duration"), Integer.valueOf(MidiCpt.this.n));
            map.put(c.c("122"), (MidiCpt.this.f1235h == null || !MidiCpt.this.f1235h.isSilent()) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "1");
            MidiCpt.this.c("904005", map);
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onPlayCompleted() {
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.c("904007", (Map<String, Object>) midiCpt.h());
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void onRenderedFirstFrame() {
            if (MidiCpt.this.k != null) {
                MidiCpt.this.k.g();
            }
        }

        public /* synthetic */ b(MidiCpt midiCpt, a aVar) {
            this();
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void a(String str, int i2) {
            if (i2 == 0 && MidiCpt.this.k != null && MidiCpt.this.g != null && MidiCpt.this.f1235h != null) {
                if (MidiCpt.this.k.a(MidiCpt.this.o, MidiCpt.this.f1235h.getCurPosition(), MidiCpt.this.g.a())) {
                    return;
                }
            }
            MidiCpt.this.e(str);
        }

        @Override // com.mbridge.msdk.config.dynamic.baseview.video.a
        public void a(long j) {
            if (MidiCpt.this.k != null) {
                MidiCpt.this.k.g();
            }
            MidiCpt midiCpt = MidiCpt.this;
            midiCpt.c("904002", (Map<String, Object>) midiCpt.h());
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void c(Map<String, Object> map) {
        com.mbridge.msdk.config.component.midi.model.a aVar = this.g;
        if (aVar == null) {
            q0.b("MidiCpt", "playerModel is null, cannot parse event config");
        } else {
            aVar.b(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str, Map<String, Object> map) {
        b(a(str, map));
        com.mbridge.msdk.config.component.midi.monitor.b bVar = this.j;
        if (bVar != null) {
            bVar.a(str, this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        com.mbridge.msdk.config.component.midi.monitor.a aVar = this.k;
        if (aVar != null) {
            aVar.i();
            this.k = null;
        }
        Map<String, Object> mapH = h();
        mapH.put(c.c("reason"), str);
        mapH.put(c.c("code"), "4001");
        c("904010", mapH);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void a() {
        super.a();
        j();
    }

    private String d(String str) {
        try {
            if (!str.startsWith("file://") && !str.startsWith("/")) {
                if (str.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                    com.mbridge.msdk.config.component.common.file.b bVarA = com.mbridge.msdk.config.component.common.file.a.a(str, -1, null);
                    str = bVarA == null ? "" : bVarA.a();
                    if (!TextUtils.isEmpty(str)) {
                    }
                }
                return null;
            }
            return str;
        } catch (Throwable th) {
            q0.b("MidiCpt", "get local video url failed: " + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2) {
        CusPlayerView cusPlayerView = this.f1235h;
        if (cusPlayerView == null) {
            e("PlayerWidget is null");
        } else {
            cusPlayerView.initVideoData(str, this.f1236i);
            this.f1235h.playVideo(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i2, int i3) {
        if (i3 > 0 && i2 > 0) {
            try {
                return Math.max(0, Math.min(100, (int) ((i2 / i3) * 100.0f)));
            } catch (Exception e) {
                q0.b("MidiCpt", "Error calculating progress percent", e);
            }
        }
        return 0;
    }

    @Override // com.mbridge.msdk.config.component.vc.inter.a
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            q0.b("MidiCpt", "eventName is null");
            return;
        }
        str.getClass();
        if (!str.equals("onStop")) {
            if (str.equals("onResume") && this.p) {
                o();
                return;
            }
            return;
        }
        k();
    }
}
