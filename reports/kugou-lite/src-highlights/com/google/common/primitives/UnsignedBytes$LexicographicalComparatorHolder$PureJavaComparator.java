package com.google.common.primitives;

import java.util.Comparator;

/* JADX INFO: loaded from: classes11.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iB = f.b(bArr[i11], bArr2[i11]);
            if (iB != 0) {
                return iB;
            }
        }
        return bArr.length - bArr2.length;
    }
}
