package com.byakv.z;

import com.byazt.ec.w;
import com.byazt.zp.fw;

/* JADX INFO: loaded from: classes.dex */
public class TTEncryptUtils {
    static {
        try {
            fw.pr("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError e11) {
            w.hw(e11);
        }
    }

    public static native String clientPackedBase64(byte[] bArr, int i11);

    public static native byte[] clientUnpackedBase64(String str);

    public static native String getDA0Result(String str);

    public static native int[] getDI0Result(String[] strArr);

    public static byte[] hw(byte[] bArr, int i11) {
        try {
            return ttDecrypt(bArr, i11);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] pr(byte[] bArr, int i11) {
        try {
            return ttEncrypt(bArr, i11);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static native byte[] ttDecrypt(byte[] bArr, int i11);

    private static native byte[] ttEncrypt(byte[] bArr, int i11);
}
