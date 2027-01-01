package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class wg {
    public static void a(String str, byte[] bArr, ZipInputStream zipInputStream, ZipEntry zipEntry) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(str, zipEntry.getName());
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                String canonicalPath = file.getCanonicalPath();
                if (!canonicalPath.startsWith(str)) {
                    JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Zip entry " + zipEntry + " would not be extracted inside the bundle directory, thus skipping it (bundleDirectory = " + str + ", canonicalPath = " + canonicalPath + ").");
                    logDebug.withTag(c1.n);
                    logDebug.log();
                    zipInputStream.closeEntry();
                    LogTag logTag = io.adjoe.sdk.internal.o.a;
                    return;
                }
                if (zipEntry.isDirectory()) {
                    Lazy lazy = e7.a;
                    JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Creating directory");
                    logDebug2.withData("unzippedFile", file);
                    LogTag logTag2 = c1.n;
                    logDebug2.withTag(logTag2);
                    logDebug2.log();
                    boolean zMkdir = file.mkdir();
                    JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("unzipBundle: is directory created");
                    logDebug3.withData("createdDir", Boolean.valueOf(zMkdir));
                    logDebug3.withTag(logTag2);
                    logDebug3.log();
                    zipInputStream.closeEntry();
                    LogTag logTag3 = io.adjoe.sdk.internal.o.a;
                    return;
                }
                Lazy lazy2 = e7.a;
                JoeLogger.Log logDebug4 = ((JoeLogger) lazy2.getValue()).debug("Recreating file");
                logDebug4.withData("unzippedFile", file);
                LogTag logTag4 = c1.n;
                logDebug4.withTag(logTag4);
                logDebug4.log();
                boolean zDelete = file.delete();
                boolean zCreateNewFile = file.createNewFile();
                JoeLogger.Log logDebug5 = ((JoeLogger) lazy2.getValue()).debug("unzipBundle: file deleted");
                logDebug5.withData("deleted", Boolean.valueOf(zDelete));
                logDebug5.withTag(logTag4);
                logDebug5.log();
                JoeLogger.Log logDebug6 = ((JoeLogger) lazy2.getValue()).debug("unzipBundle: file created");
                logDebug6.withData("created", Boolean.valueOf(zCreateNewFile));
                logDebug6.withTag(logTag4);
                logDebug6.log();
                fileOutputStream = new FileOutputStream(file);
                while (true) {
                    try {
                        int i2 = zipInputStream.read(bArr);
                        if (i2 == -1) {
                            JoeLogger.Log logDebug7 = ((JoeLogger) e7.a.getValue()).debug("Unzipped entry");
                            logDebug7.withData("zipEntry", zipEntry);
                            logDebug7.withTag(c1.n);
                            logDebug7.log();
                            zipInputStream.closeEntry();
                            io.adjoe.sdk.internal.o.a((Closeable) fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                    } catch (SecurityException e) {
                        e = e;
                        fileOutputStream2 = fileOutputStream;
                        JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Could not get canonical path for " + file + " (bundleDirectory = " + str + ", zipEntry.getName() = " + zipEntry.getName() + ")");
                        logWarn.withTag(c1.n);
                        logWarn.withError(e);
                        logWarn.log();
                        zipInputStream.closeEntry();
                        io.adjoe.sdk.internal.o.a((Closeable) fileOutputStream2);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        zipInputStream.closeEntry();
                        io.adjoe.sdk.internal.o.a((Closeable) fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (SecurityException e2) {
            e = e2;
        }
    }

    public static void a(Context context, int i2, String str) {
        ZipInputStream zipInputStream;
        try {
            String canonicalPath = new File(context.getApplicationContext().getFilesDir().getAbsolutePath() + "/adjoe/ow").getCanonicalPath();
            File file = new File(canonicalPath, "ow.zip");
            try {
                byte[] bArrA = q1.a(file);
                if (q1.a(bArrA).equals(str)) {
                    byte[] bArr = new byte[1024];
                    try {
                        try {
                            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Attempting to unzip the bundle now");
                            logDebug.withData("bundleDirectory", canonicalPath);
                            logDebug.withTag(c1.n);
                            logDebug.log();
                            zipInputStream = new ZipInputStream(new FileInputStream(file));
                            while (true) {
                                try {
                                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                                    if (nextEntry != null) {
                                        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Unzipping entry");
                                        logDebug2.withData("zipEntry", nextEntry);
                                        logDebug2.withTag(c1.n);
                                        logDebug2.log();
                                        a(canonicalPath, bArr, zipInputStream, nextEntry);
                                    } else {
                                        ((cf) z3.Z.getValue()).a("n", Integer.valueOf(i2));
                                        boolean zDelete = file.delete();
                                        Lazy lazy = e7.a;
                                        JoeLogger.Log logDebug3 = ((JoeLogger) lazy.getValue()).debug("unzipBundle: cleanup/file deletion done?");
                                        logDebug3.withData("deleted", Boolean.valueOf(zDelete));
                                        LogTag logTag = c1.n;
                                        logDebug3.withTag(logTag);
                                        logDebug3.log();
                                        JoeLogger.Log logDebug4 = ((JoeLogger) lazy.getValue()).debug("Successfully unzipped the bundle");
                                        logDebug4.withTag(logTag);
                                        logDebug4.log();
                                        io.adjoe.sdk.internal.o.a((Closeable) zipInputStream);
                                        return;
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    throw new d1(809, e);
                                } catch (Throwable th) {
                                    th = th;
                                    io.adjoe.sdk.internal.o.a((Closeable) zipInputStream);
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            zipInputStream = null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } else {
                    JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Checksums do not match");
                    logError.withTag(c1.n);
                    logError.withData(io.adjoe.sdk.internal.o.a("expected", str, "got", q1.a(bArrA)));
                    logError.log();
                    throw new d1("checksums do not match", EventTypeExtended.EVENT_TYPE_EXTENDED_LURL_VALUE);
                }
            } catch (NoSuchAlgorithmException e3) {
                JoeLogger.Log logError2 = ((JoeLogger) e7.a.getValue()).error("Could not calculate checksum");
                logError2.withTag(c1.n);
                logError2.withError(e3);
                logError2.log();
                throw new d1(808, e3);
            }
        } catch (IOException e4) {
            JoeLogger.Log logError3 = ((JoeLogger) e7.a.getValue()).error("Could not get canonical path of Util.JSBundle.getDirectory(context)");
            logError3.withTag(c1.n);
            logError3.withError(e4);
            logError3.log();
        }
    }
}
