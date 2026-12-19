package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.m;
import java.util.Comparator;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class SignedBytes {

    private enum LexicographicalComparator implements Comparator<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int iMin = Math.min(bArr.length, bArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iB = SignedBytes.b(bArr[i11], bArr2[i11]);
                if (iB != 0) {
                    return iB;
                }
            }
            return bArr.length - bArr2.length;
        }
    }

    public static byte a(long j11) {
        byte b11 = (byte) j11;
        m.h(((long) b11) == j11, "Out of range: %s", j11);
        return b11;
    }

    public static int b(byte b11, byte b12) {
        return b11 - b12;
    }
}
