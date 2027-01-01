package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import defpackage.zu5;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzcly extends com.google.android.gms.ads.internal.client.zza, zzdmj, zzclp, zzbtq, zzcng, zzcnl, zzbuc, zzbfr, zzcnp, com.google.android.gms.ads.internal.zzn, zzcns, zzcnt, zzcir, zzcnu {
    boolean canGoBack();

    void destroy();

    @Override // com.google.android.gms.internal.ads.zzcnl, com.google.android.gms.internal.ads.zzcir
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    int getWidth();

    void goBack();

    boolean isAttachedToWindow();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void measure(int i2, int i3);

    void onPause();

    void onResume();

    @Override // com.google.android.gms.internal.ads.zzcir
    void setBackgroundColor(int i2);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    @Override // com.google.android.gms.internal.ads.zzclp
    zzflq zzC();

    WebView zzD();

    @Override // com.google.android.gms.internal.ads.zzcnu
    View zzE();

    List zzF();

    void zzG();

    void zzH(int i2);

    void zzI();

    void zzJ();

    Context zzK();

    com.google.android.gms.ads.internal.overlay.zzm zzL();

    com.google.android.gms.ads.internal.overlay.zzm zzM();

    @Override // com.google.android.gms.internal.ads.zzcnr
    zzcoj zzN();

    String zzO();

    zzcnx zzP();

    WebViewClient zzQ();

    boolean zzR();

    @Override // com.google.android.gms.internal.ads.zzcns
    zzbbo zzS();

    zzfmn zzT();

    zzemy zzU();

    zzemw zzV();

    boolean zzW();

    boolean zzX();

    void zzY();

    boolean zzZ();

    boolean zzaA(boolean z, int i2);

    boolean zzaB();

    @Override // com.google.android.gms.internal.ads.zzcng
    zzflt zzaC();

    void zzaD(zzflq zzflqVar, zzflt zzfltVar);

    void zzaE(boolean z, int i2);

    zu5 zzaF();

    void zzaG(boolean z);

    boolean zzaa();

    void zzab(String str, zzbqs zzbqsVar);

    void zzac(String str, zzbqs zzbqsVar);

    void zzad(String str, Predicate predicate);

    void zzae(com.google.android.gms.ads.internal.overlay.zzm zzmVar);

    void zzaf(zzcoj zzcojVar);

    void zzag(boolean z);

    void zzah();

    void zzai(Context context);

    void zzaj(boolean z);

    void zzak(zzemy zzemyVar);

    void zzal(zzemw zzemwVar);

    void zzam(int i2);

    void zzan(com.google.android.gms.ads.internal.overlay.zzm zzmVar);

    void zzao(boolean z);

    void zzap();

    void zzaq(zzbmt zzbmtVar);

    zzbmt zzar();

    void zzas(boolean z);

    void zzat();

    void zzau(String str, String str2, String str3);

    void zzav();

    void zzaw(boolean z);

    void zzax(zzbmq zzbmqVar);

    void zzay(zzbhe zzbheVar);

    zzbhe zzaz();

    @Override // com.google.android.gms.internal.ads.zzcir
    zzcnf zzh();

    @Override // com.google.android.gms.internal.ads.zzcnl, com.google.android.gms.internal.ads.zzcir
    Activity zzj();

    @Override // com.google.android.gms.internal.ads.zzcir
    com.google.android.gms.ads.internal.zza zzk();

    @Override // com.google.android.gms.internal.ads.zzcir
    zzbke zzq();

    @Override // com.google.android.gms.internal.ads.zzcnt, com.google.android.gms.internal.ads.zzcir
    VersionInfoParcel zzs();

    @Override // com.google.android.gms.internal.ads.zzcir
    void zzt(String str, zzcke zzckeVar);

    @Override // com.google.android.gms.internal.ads.zzcir
    void zzw(zzcnf zzcnfVar);
}
