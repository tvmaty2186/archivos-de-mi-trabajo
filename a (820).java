package com.mbridge.msdk.util;

import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.tiktok.util.UrlConst;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class a {
    public static int a(int i2, String str) {
        int i3;
        try {
            if (!TextUtils.isEmpty(str)) {
                int i4 = 15;
                if (str.startsWith("errorCode: ") && str.length() > 16) {
                    return Integer.parseInt(str.substring(11, 15));
                }
                if (!str.equals("do not have sorceList")) {
                    if (!str.equals("Network error,UnknownHostException")) {
                        if (!str.equals("v3 is timeout")) {
                            if (!str.equals("Current unit is loading!") && !str.equals("current unit is loading")) {
                                if (!str.equals("Network error,I/O exception response null")) {
                                    if (!str.equals("Network error,ConnectException")) {
                                        if (!str.equals("Network error,socket timeout exception")) {
                                            if (!str.equals("Network error,disconnected network exception")) {
                                                if (!str.equals("Network error,timeout exception")) {
                                                    if (!str.startsWith("Network error,please check state code")) {
                                                        if (!str.equals("Network error,I/O exception contents null")) {
                                                            if (!str.equals("Network unknown error")) {
                                                                if (str.equals("Network error,I/O exception")) {
                                                                    i3 = i2 + 600;
                                                                    i4 = 13;
                                                                } else if (str.equals("web env is not support")) {
                                                                    i3 = i2 + 600;
                                                                    i4 = 14;
                                                                } else if (str.equals("Network error,unknown")) {
                                                                    i3 = i2 + 600;
                                                                } else if (str.equals("Network error，sslp exception")) {
                                                                    i3 = i2 + 600;
                                                                    i4 = 16;
                                                                } else if (str.startsWith("Cast exception, return data")) {
                                                                    i3 = i2 + 600;
                                                                    i4 = 17;
                                                                } else if (str.equals("REQUEST_TIMEOUT")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.startsWith("The server returns an exception")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("APP ALREADY INSTALLED") || str.equals("Need show campaign list is NULL!")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.startsWith("load no ad")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("No video campaign")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("EXCEPTION_RETURN_EMPTY")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                                                                    i3 = i2 + Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
                                                                } else if (str.equals("banner res load failed")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.equals("resource load timeout is tpl: false")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.startsWith("resource download failed")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.equals("temp preload success but isReady false")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.equals("temp resource download failed")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.equals("tpl temp resource download failed")) {
                                                                    i3 = i2 + 800;
                                                                } else if (str.equals("resource load timeout is tpl: true")) {
                                                                    i3 = i2 + 800;
                                                                } else {
                                                                    if (!str.startsWith(UrlConst.HTTPS) && !str.startsWith("http://")) {
                                                                        if (str.equals("mraid resource write fail")) {
                                                                            i3 = i2 + 800;
                                                                        } else if (str.startsWith("data save failed:")) {
                                                                            i3 = i2 + 800;
                                                                        } else if (str.equals("resource load timeout")) {
                                                                            i3 = i2 + 800;
                                                                        } else if (str.startsWith("tpl temp preload failed")) {
                                                                            i3 = i2 + 800;
                                                                        }
                                                                    }
                                                                    i3 = i2 + 800;
                                                                }
                                                                return i3 + i4;
                                                            }
                                                            i3 = i2 + 600;
                                                            i4 = 12;
                                                            return i3 + i4;
                                                        }
                                                        i3 = i2 + 600;
                                                        i4 = 11;
                                                        return i3 + i4;
                                                    }
                                                    i3 = i2 + 600;
                                                    i4 = 10;
                                                    return i3 + i4;
                                                }
                                                i3 = i2 + 600;
                                                i4 = 9;
                                                return i3 + i4;
                                            }
                                            i3 = i2 + 600;
                                            i4 = 8;
                                            return i3 + i4;
                                        }
                                        i3 = i2 + 600;
                                        i4 = 7;
                                        return i3 + i4;
                                    }
                                    i3 = i2 + 600;
                                    i4 = 6;
                                    return i3 + i4;
                                }
                                i3 = i2 + 600;
                                i4 = 5;
                                return i3 + i4;
                            }
                            i3 = i2 + 600;
                            i4 = 4;
                            return i3 + i4;
                        }
                        i3 = i2 + 600;
                        i4 = 3;
                        return i3 + i4;
                    }
                    i3 = i2 + 600;
                    i4 = 2;
                    return i3 + i4;
                }
                i3 = i2 + 600;
                i4 = 1;
                return i3 + i4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i2;
    }

    public static int b(int i2, String str) {
        return i2 + DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
    }
}
