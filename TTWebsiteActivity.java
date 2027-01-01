package com.bytedance.sdk.openadsdk.activity.single;

import android.R;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.htf;
import com.bytedance.sdk.openadsdk.common.ry;
import com.bytedance.sdk.openadsdk.common.thx;
import com.bytedance.sdk.openadsdk.component.reward.ycx.uh;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.js1;
import java.net.URLEncoder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTWebsiteActivity extends TTBaseActivity {
    private htf dj;
    private tn dy;
    private ILoader ea;
    private String fby;
    private int jc;
    private int jw;
    private com.bytedance.sdk.component.jw.fby lud;
    private float ok;
    private ImageView ry;
    private ImageView syc;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ul;
    private ImageView xkz;
    public ry ycx;
    private String sya = null;
    private boolean lt = false;
    int zb = -1;

    private void ycx(final tn tnVar, String str, String str2, String str3) {
        com.bytedance.sdk.component.jw.fby fbyVar;
        String str4;
        String str5;
        String str6;
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        if (Build.VERSION.SDK_INT >= 35) {
            ludVar.setFitsSystemWindows(true);
        }
        ludVar.setBackgroundColor(-1);
        ludVar.setId(520093726);
        ludVar.setOrientation(1);
        ludVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(ludVar);
            int iZb = dc.zb(this, 5.0f);
            int iZb2 = dc.zb(this, 8.0f);
            int iZb3 = dc.zb(this, 10.0f);
            int iZb4 = dc.zb(this, 12.0f);
            int iZb5 = dc.zb(this, 14.0f);
            int iZb6 = dc.zb(this, 20.0f);
            int iZb7 = dc.zb(this, 24.0f);
            int iZb8 = dc.zb(this, 40.0f);
            int iZb9 = dc.zb(this, 44.0f);
            int iZb10 = dc.zb(this, 191.0f);
            com.bytedance.sdk.openadsdk.core.lt.ul ulVar = new com.bytedance.sdk.openadsdk.core.lt.ul(this);
            ulVar.setGravity(15);
            ulVar.setLayoutParams(new LinearLayout.LayoutParams(-1, iZb9));
            com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
            djVar.setId(520093720);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iZb8, iZb9);
            layoutParams.setMarginStart(iZb2);
            djVar.setLayoutParams(layoutParams);
            djVar.setClickable(true);
            djVar.setFocusable(true);
            djVar.setPadding(iZb5, iZb4, iZb5, iZb4);
            djVar.setImageDrawable(wwx.sya(this, "tt_ad_arrow_backward"));
            djVar.setContentDescription(wwx.ycx(this, "privacy_default_return"));
            final com.bytedance.sdk.openadsdk.core.lt.dj djVar2 = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
            djVar2.setId(520093716);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iZb8, iZb9);
            layoutParams2.addRule(17, 520093720);
            djVar2.setLayoutParams(layoutParams2);
            djVar2.setClickable(true);
            djVar2.setFocusable(true);
            djVar2.setPadding(iZb4, iZb5, iZb4, iZb5);
            djVar2.setImageDrawable(wwx.sya(this, "tt_ad_xmark"));
            djVar2.setContentDescription(wwx.ycx(this, "privacy_default_close"));
            com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(this);
            fbyVar2.setId(wie.qt);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iZb10, iZb7);
            layoutParams3.setMarginStart(iZb);
            layoutParams3.addRule(15);
            layoutParams3.addRule(16, 520093741);
            layoutParams3.addRule(17, 520093716);
            fbyVar2.setLayoutParams(layoutParams3);
            fbyVar2.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            fbyVar2.setGravity(17);
            fbyVar2.setSingleLine(true);
            fbyVar2.setTextColor(Color.parseColor("#222222"));
            fbyVar2.setTextSize(17.0f);
            com.bytedance.sdk.openadsdk.core.lt.dj djVar3 = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
            djVar3.setId(520093741);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iZb8, iZb9);
            layoutParams4.addRule(16, 520093742);
            djVar3.setLayoutParams(layoutParams4);
            djVar3.setPadding(iZb3, iZb4, iZb3, iZb4);
            djVar3.setImageDrawable(wwx.sya(this, "tt_ad_link"));
            com.bytedance.sdk.openadsdk.core.lt.dj djVar4 = new com.bytedance.sdk.openadsdk.core.lt.dj(this);
            djVar4.setId(520093742);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iZb8, iZb9);
            layoutParams5.addRule(21);
            layoutParams5.setMarginEnd(iZb2);
            djVar4.setLayoutParams(layoutParams5);
            djVar4.setPadding(iZb4, iZb6, iZb4, iZb6);
            djVar4.setImageDrawable(wwx.sya(this, "tt_ad_threedots"));
            final com.bytedance.sdk.openadsdk.core.lt.lt ltVar = new com.bytedance.sdk.openadsdk.core.lt.lt(this, null, R.style.Widget.ProgressBar.Horizontal);
            ltVar.setId(520093743);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, dc.zb(this, 2.0f));
            layoutParams6.addRule(12);
            ltVar.setLayoutParams(layoutParams6);
            ltVar.setProgress(1);
            ltVar.setProgressDrawable(ea.ycx(this, "tt_privacy_progress_style"));
            View view = new View(this);
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, dc.zb(this, 1.0f));
            layoutParams7.addRule(12);
            view.setLayoutParams(layoutParams7);
            ulVar.addView(djVar);
            ulVar.addView(djVar2);
            ulVar.addView(fbyVar2);
            ulVar.addView(djVar3);
            ulVar.addView(djVar4);
            ulVar.addView(ltVar);
            ulVar.addView(view);
            ludVar.addView(ulVar);
            try {
                com.bytedance.sdk.component.jw.fby fbyVar3 = new com.bytedance.sdk.component.jw.fby(this, com.bytedance.sdk.component.jw.fby.sya.PRIVACY);
                this.lud = fbyVar3;
                fbyVar3.setBackgroundColor(-1);
                ludVar.addView(this.lud, new ViewGroup.LayoutParams(-1, -1));
                djVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        boolean zJw = TTWebsiteActivity.this.lud.jw();
                        TTWebsiteActivity tTWebsiteActivity = TTWebsiteActivity.this;
                        if (zJw) {
                            tTWebsiteActivity.lud.jc();
                        } else {
                            tTWebsiteActivity.finish();
                        }
                    }
                });
                djVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.this.finish();
                    }
                });
                djVar2.setVisibility(4);
                djVar2.setClickable(false);
                if (!TextUtils.isEmpty(str3)) {
                    fbyVar2.setText(str3);
                }
                djVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        String url = TTWebsiteActivity.this.lud.getUrl();
                        if (TextUtils.isEmpty(url)) {
                            return;
                        }
                        intent.setData(Uri.parse(url));
                        com.bytedance.sdk.component.utils.zb.ycx(TTWebsiteActivity.this, intent, null);
                    }
                });
                djVar4.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.8
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (TTWebsiteActivity.this.dj == null) {
                            TTWebsiteActivity.this.dj = new htf(TTWebsiteActivity.this);
                            TTWebsiteActivity.this.dj.ycx(tnVar);
                            TTWebsiteActivity.this.dj.setCanceledOnTouchOutside(false);
                        }
                        TTWebsiteActivity.this.dj.show();
                    }
                });
                this.sya = str2;
                if (!TextUtils.isEmpty(str)) {
                    String strEncode = URLEncoder.encode(str);
                    boolean zContains = this.sya.contains("?");
                    String str7 = this.sya;
                    if (zContains) {
                        this.sya = js1.i(str7, "&gdid_encrypted=", strEncode);
                    } else {
                        this.sya = js1.i(str7, "?gdid_encrypted=", strEncode);
                    }
                }
                if (this.sya == null || (fbyVar = this.lud) == null) {
                    finish();
                    return;
                }
                WebView webView = fbyVar.getWebView();
                if (webView == null || bhi.zb()) {
                    str4 = "WPs/hwayfeqFXt9SiA==";
                    str5 = "b9oakAGvYNOFa9RJhQepPEI=";
                    str6 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==";
                } else {
                    WebSettings settings = webView.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                        str4 = "WPs/hwayfeqFXt9SiA==";
                        str5 = "b9oakAGvYNOFa9RJhQepPEI=";
                        str6 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==";
                    } catch (Throwable th) {
                        str4 = "WPs/hwayfeqFXt9SiA==";
                        str5 = "b9oakAGvYNOFa9RJhQepPEI=";
                        str6 = "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==";
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, str6, str5, str4, 389);
                    }
                }
                try {
                    com.bytedance.sdk.openadsdk.utils.tn.ycx(this.lud, this.sya);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, str6, str5, str4, 397);
                    this.lud.a_(this.sya);
                }
                this.lud.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.9
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView2, int i2) {
                        super.onProgressChanged(webView2, i2);
                        if (ltVar == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.lt.lt ltVar2 = ltVar;
                        if (i2 != 100) {
                            ltVar2.setVisibility(0);
                            ltVar.setProgress(i2);
                            return;
                        }
                        ltVar2.setVisibility(8);
                        boolean zCanGoBack = webView2.canGoBack();
                        com.bytedance.sdk.openadsdk.core.lt.dj djVar5 = djVar2;
                        if (zCanGoBack) {
                            djVar5.setVisibility(0);
                            djVar2.setClickable(true);
                        } else {
                            djVar5.setVisibility(4);
                            djVar2.setClickable(false);
                        }
                    }
                });
                this.lud.setWebViewClient(new com.bytedance.sdk.component.jw.fby.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.10
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView2, String str8) {
                        super.onPageFinished(webView2, str8);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView2, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView2, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView2, String str8) {
                        try {
                            Uri uri = Uri.parse(str8);
                            if (!pmi.ycx(str8)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.zb.ycx(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable th2) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEKqew==", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 434);
                                    return true;
                                }
                            }
                        } catch (Throwable th3) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEKqew==", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 438);
                        }
                        return super.shouldOverrideUrlLoading(webView2, str8);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView2, int i2, String str8, String str9) {
                        super.onReceivedError(webView2, i2, str8, str9);
                    }
                });
                com.bytedance.sdk.component.jw.ul.zb(this.lud.getWebView());
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "WPs/hwayfeqFXt9SiA==", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.TTWebsiteActivity", "onCreate: ", e2);
                finish();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "WPs/hwayfeqFXt9SiA==", 195);
            finish();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void zb(final tn tnVar, String str, String str2, String str3) {
        com.bytedance.sdk.component.jw.fby fbyVar;
        if (tnVar != null) {
            this.fby = tnVar.dw();
        }
        if (!TextUtils.isEmpty(this.fby)) {
            this.ea = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
            int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.ea, this.fby);
            this.jw = iYcx;
            this.jc = iYcx > 0 ? 2 : 0;
        }
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        if (Build.VERSION.SDK_INT >= 35) {
            ludVar.setFitsSystemWindows(true);
        }
        ludVar.setBackgroundColor(-1);
        ludVar.setId(520093726);
        ludVar.setOrientation(1);
        ludVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        try {
            setContentView(ludVar);
            ry ryVar = new ry(this, tnVar, "tag", true);
            this.ycx = ryVar;
            View viewDj = ryVar.dj();
            this.ycx.ycx();
            viewDj.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            viewDj.setVisibility(0);
            ludVar.addView(viewDj);
            final TextView textView = (TextView) viewDj.findViewById(wie.ycx);
            viewDj.findViewById(wie.zb);
            final com.bytedance.sdk.openadsdk.core.lt.lt ltVar = (com.bytedance.sdk.openadsdk.core.lt.lt) findViewById(520093743);
            if (ltVar != null) {
                ltVar.setProgress(0);
                ltVar.setMax(100);
            }
            ImageView imageView = (ImageView) findViewById(wie.dfk);
            this.ry = imageView;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.11
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (TTWebsiteActivity.this.lud != null) {
                            if (TTWebsiteActivity.this.ul != null) {
                                TTWebsiteActivity.this.ul.ycx();
                            }
                            boolean zJw = TTWebsiteActivity.this.lud.jw();
                            TTWebsiteActivity tTWebsiteActivity = TTWebsiteActivity.this;
                            if (zJw) {
                                tTWebsiteActivity.lud.jc();
                            } else {
                                tTWebsiteActivity.finish();
                            }
                        }
                    }
                });
            }
            ImageView imageView2 = (ImageView) findViewById(wie.vyl);
            this.xkz = imageView2;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.12
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (TTWebsiteActivity.this.lud == null || !TTWebsiteActivity.this.lud.ea()) {
                            return;
                        }
                        TTWebsiteActivity.this.lud.ok();
                    }
                });
            }
            ImageView imageView3 = (ImageView) viewDj.findViewById(520093740);
            this.syc = imageView3;
            if (imageView3 != null) {
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.13
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        final thx thxVar = new thx(TTWebsiteActivity.this, true);
                        thxVar.setOnMenuItemClickListener(new thx.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.13.1
                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void dj() {
                                if (TTWebsiteActivity.this.lud != null) {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    String url = TTWebsiteActivity.this.lud.getUrl();
                                    if (!TextUtils.isEmpty(url)) {
                                        intent.setData(Uri.parse(url));
                                        com.bytedance.sdk.component.utils.zb.ycx(TTWebsiteActivity.this, intent, null);
                                    }
                                    TTWebsiteActivity.this.ycx("onSelectOpenInBrowser");
                                    thxVar.ycx();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void lt() {
                                TTWebsiteActivity.this.ycx("onSelectPrivacy");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void lud() {
                                if (TTWebsiteActivity.this.dj == null) {
                                    TTWebsiteActivity.this.dj = new htf(TTWebsiteActivity.this);
                                    TTWebsiteActivity.this.dj.ycx(tnVar);
                                    TTWebsiteActivity.this.dj.setCanceledOnTouchOutside(false);
                                }
                                TTWebsiteActivity.this.dj.show();
                                TTWebsiteActivity.this.ycx("onSelectReport");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void sya() {
                                ClipboardManager clipboardManager;
                                if (TTWebsiteActivity.this.lud != null) {
                                    String url = TTWebsiteActivity.this.lud.getUrl();
                                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) TTWebsiteActivity.this.getSystemService("clipboard")) != null) {
                                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                                    }
                                }
                                TTWebsiteActivity.this.ycx("onSelectCopyLink");
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void ycx() {
                                thxVar.ycx();
                            }

                            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
                            public void zb() {
                                com.bytedance.sdk.component.jw.fby fbyVar2 = TTWebsiteActivity.this.lud;
                                if (fbyVar2 != null && fbyVar2.getUrl() != null) {
                                    com.bytedance.sdk.openadsdk.core.lt.lt ltVar2 = ltVar;
                                    if (ltVar2 != null) {
                                        ltVar2.setVisibility(0);
                                        ltVar.setProgress(0);
                                    }
                                    fbyVar2.fby();
                                    String url = fbyVar2.getUrl();
                                    if (url != null) {
                                        fbyVar2.a_(url);
                                    }
                                    thxVar.ycx();
                                }
                                TTWebsiteActivity.this.ycx("onSelectRetry");
                            }
                        });
                        thxVar.ycx(view);
                    }
                });
            }
            try {
                com.bytedance.sdk.component.jw.fby fbyVarSya = this.ycx.sya();
                this.lud = fbyVarSya;
                WebView webView = fbyVarSya.getWebView();
                if (webView != null) {
                    this.ul = new com.bytedance.sdk.openadsdk.core.widget.ycx.lt(webView, tnVar, this, false).sya();
                }
                this.ycx.ycx(true);
                if (this.lud.getParent() instanceof ViewGroup) {
                    ((ViewGroup) this.lud.getParent()).removeView(this.lud);
                }
                ludVar.addView(this.lud, new ViewGroup.LayoutParams(-1, -1));
                this.sya = str2;
                if (!TextUtils.isEmpty(str)) {
                    String strEncode = URLEncoder.encode(str);
                    boolean zContains = this.sya.contains("?");
                    String str4 = this.sya;
                    if (zContains) {
                        this.sya = js1.i(str4, "&gdid_encrypted=", strEncode);
                    } else {
                        this.sya = js1.i(str4, "?gdid_encrypted=", strEncode);
                    }
                }
                if (this.sya == null || (fbyVar = this.lud) == null) {
                    finish();
                    return;
                }
                WebView webView2 = fbyVar.getWebView();
                if (webView2 != null && !bhi.zb()) {
                    WebSettings settings = webView2.getSettings();
                    settings.setMixedContentMode(0);
                    try {
                        settings.setJavaScriptEnabled(true);
                        settings.setDomStorageEnabled(true);
                        settings.setSavePassword(false);
                        settings.setAllowFileAccess(false);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "V+8jkQqybveBTdJziQaTPELiKA==", 680);
                    }
                }
                try {
                    com.bytedance.sdk.openadsdk.utils.tn.ycx(this.lud, this.sya);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "V+8jkQqybveBTdJziQaTPELiKA==", 688);
                    this.lud.a_(this.sya);
                }
                this.lud.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.2
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView3, int i2) {
                        super.onProgressChanged(webView3, i2);
                        if (ltVar == null || TTWebsiteActivity.this.isFinishing()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.lt.lt ltVar2 = ltVar;
                        if (i2 == 100) {
                            ltVar2.setVisibility(8);
                            webView3.canGoBack();
                        } else {
                            ltVar2.setVisibility(0);
                            ltVar.setProgress(i2);
                        }
                    }

                    @Override // android.webkit.WebChromeClient
                    public void onReceivedTitle(WebView webView3, String str5) {
                        TextView textView2;
                        if (TextUtils.isEmpty(str5) || (textView2 = textView) == null) {
                            return;
                        }
                        textView2.setText(str5);
                        TTWebsiteActivity.this.ycx.zb(webView3.getUrl());
                    }
                });
                this.lud.setWebViewClient(new com.bytedance.sdk.component.jw.fby.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.3
                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView3, String str5) {
                        TTWebsiteActivity tTWebsiteActivity;
                        ry ryVar2;
                        super.onPageFinished(webView3, str5);
                        if (!TTWebsiteActivity.this.lt || (ryVar2 = (tTWebsiteActivity = TTWebsiteActivity.this).ycx) == null) {
                            return;
                        }
                        ryVar2.ycx(webView3, tTWebsiteActivity.ul);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                        super.onReceivedError(webView3, webResourceRequest, webResourceError);
                        webResourceError.getErrorCode();
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedHttpError(WebView webView3, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView3, webResourceRequest, webResourceResponse);
                        Objects.toString(webResourceResponse);
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView3, String str5) {
                        try {
                            Uri uri = Uri.parse(str5);
                            if (!pmi.ycx(str5)) {
                                try {
                                    Intent intent = new Intent("android.intent.action.VIEW");
                                    intent.setData(uri);
                                    intent.addFlags(268435456);
                                    com.bytedance.sdk.component.utils.zb.ycx(TTWebsiteActivity.this, intent, null);
                                    return true;
                                } catch (Throwable th2) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEKqfMQ=", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 730);
                                    return true;
                                }
                            }
                        } catch (Throwable th3) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEKqfMQ=", "SOYigA+4RtGFWMVUiBSVOlfCIpQHtWfA", 734);
                        }
                        return super.shouldOverrideUrlLoading(webView3, str5);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView3, int i2, String str5, String str6) {
                        super.onReceivedError(webView3, i2, str5, str6);
                    }
                });
                if (this.lud != null && webView2 != null) {
                    webView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.4
                        private final int zb = com.bytedance.sdk.openadsdk.core.pmi.zb();

                        @Override // android.view.View.OnTouchListener
                        @SuppressLint({"ClickableViewAccessibility"})
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            try {
                                int actionMasked = motionEvent.getActionMasked();
                                if (actionMasked == 0) {
                                    TTWebsiteActivity.this.ok = motionEvent.getRawY();
                                    return false;
                                }
                                if (actionMasked != 2) {
                                    return false;
                                }
                                float rawY = motionEvent.getRawY();
                                if (!TTWebsiteActivity.this.lt) {
                                    return false;
                                }
                                if (rawY - TTWebsiteActivity.this.ok > this.zb) {
                                    TTWebsiteActivity.this.ycx.ycx();
                                }
                                if (rawY - TTWebsiteActivity.this.ok >= (-this.zb)) {
                                    return false;
                                }
                                TTWebsiteActivity.this.ycx.zb();
                                return false;
                            } catch (Throwable th2) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEKqfMc=", "VOAZmha/YQ==", 799);
                                Log.e("TTAD.TTWebsiteActivity", "TouchRecordTool onTouch error", th2);
                                return false;
                            }
                        }
                    });
                }
                com.bytedance.sdk.component.jw.ul.zb(webView2);
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "V+8jkQqybveBTdJziQaTPELiKA==", 637);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.TTWebsiteActivity", "onCreate: ", e2);
                finish();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "V+8jkQqybveBTdJziQaTPELiKA==", 489);
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        String strAv;
        String strSya;
        String strLud = "";
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.pmi.zb(getApplicationContext());
        if (!syc.lud()) {
            finish();
            return;
        }
        uh.zb(this, 3);
        if (bundle != null) {
            this.zb = bundle.getInt("meta_index", -1);
        }
        if (this.zb < 0) {
            this.zb = av.ycx(getIntent());
        }
        tn tnVarYcx = av.ycx().ycx(this.zb);
        this.dy = tnVarYcx;
        if (tnVarYcx == null) {
            finish();
            return;
        }
        try {
            strAv = tnVarYcx.av();
            try {
                strSya = this.dy.mnf().sya();
                try {
                    strLud = this.dy.mnf().lud();
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "VOAOhwa9fcI=", 162);
                }
            } catch (Throwable th2) {
                th = th2;
                strSya = "";
            }
        } catch (Throwable th3) {
            th = th3;
            strAv = "";
            strSya = strAv;
        }
        if (TextUtils.isEmpty(strSya)) {
            finish();
            return;
        }
        boolean zAv = com.bytedance.sdk.openadsdk.core.pmi.dj().av();
        this.lt = zAv;
        tn tnVar = this.dy;
        if (tnVar == null || !zAv) {
            ycx(tnVar, strAv, strSya, strLud);
        } else {
            zb(tnVar, strAv, strSya, strLud);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar != null) {
            bhi.ycx(fbyVar);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iYcx = this.dy != null ? av.ycx().ycx(this.dy) : -1;
            this.zb = iYcx;
            bundle.putInt("meta_index", iYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 830);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.zb >= 0) {
            av.ycx().sya(this.zb);
            this.zb = -1;
        }
    }

    public static void ycx(Context context, tn tnVar, String str, String str2, String str3) {
        if (context == null || tnVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, str, "open_policy");
        if (!TextUtils.isEmpty(tnVar.mnf().sya())) {
            Intent intent = new Intent(context, (Class<?>) TTWebsiteActivity.class);
            intent.putExtra("meta_index", av.ycx().ycx(tnVar));
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                com.bytedance.sdk.openadsdk.core.widget.lud.ycx(intent, str2, str3);
            }
            com.bytedance.sdk.component.utils.zb.ycx(context, intent, null);
        }
        com.bytedance.sdk.openadsdk.component.dj.ycx.ycx(tnVar, tnVar.ghr());
    }

    public static void ycx(Context context, tn tnVar, String str) {
        ycx(context, tnVar, str, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final String str) {
        try {
            com.bytedance.sdk.openadsdk.dy.dj.ycx(str, false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity.5
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                @Nullable
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx(str).zb((String) null);
                }
            });
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oakAGvYNOFa9RJhQepPEI=", "Ses9mhGoWtOBXsR4mhSuPA==", 853);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.TTWebsiteActivity", "Failed to put iab_click_time into JSON", e);
        }
    }
}
