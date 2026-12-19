package com.google.common.hash;

import com.google.common.base.m;
import com.google.errorprone.annotations.Immutable;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MessageDigestHashFunction extends com.google.common.hash.b implements Serializable {
    private final int bytes;
    private final MessageDigest prototype;
    private final boolean supportsClone;
    private final String toString;

    private static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final String algorithmName;
        private final int bytes;
        private final String toString;

        private Object readResolve() {
            return new MessageDigestHashFunction(this.algorithmName, this.bytes, this.toString);
        }

        private SerializedForm(String str, int i11, String str2) {
            this.algorithmName = str;
            this.bytes = i11;
            this.toString = str2;
        }
    }

    private static final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MessageDigest f29062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f29063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f29064d;

        private void c() {
            m.w(!this.f29064d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        public HashCode a() {
            c();
            this.f29064d = true;
            return this.f29063c == this.f29062b.getDigestLength() ? HashCode.fromBytesNoCopy(this.f29062b.digest()) : HashCode.fromBytesNoCopy(Arrays.copyOf(this.f29062b.digest(), this.f29063c));
        }

        @Override // com.google.common.hash.a
        protected void update(byte b11) {
            c();
            this.f29062b.update(b11);
        }

        private b(MessageDigest messageDigest, int i11) {
            this.f29062b = messageDigest;
            this.f29063c = i11;
        }

        @Override // com.google.common.hash.a
        protected void update(byte[] bArr, int i11, int i12) {
            c();
            this.f29062b.update(bArr, i11, i12);
        }

        @Override // com.google.common.hash.a
        protected void update(ByteBuffer byteBuffer) {
            c();
            this.f29062b.update(byteBuffer);
        }
    }

    MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        this.bytes = messageDigest.getDigestLength();
        this.toString = (String) m.p(str2);
        this.supportsClone = supportsClone(messageDigest);
    }

    private static MessageDigest getMessageDigest(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e11) {
            throw new AssertionError(e11);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private static boolean supportsClone(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    public int bits() {
        return this.bytes * 8;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        if (this.supportsClone) {
            try {
                return new b((MessageDigest) this.prototype.clone(), this.bytes);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(getMessageDigest(this.prototype.getAlgorithm()), this.bytes);
    }

    public String toString() {
        return this.toString;
    }

    Object writeReplace() {
        return new SerializedForm(this.prototype.getAlgorithm(), this.bytes, this.toString);
    }

    MessageDigestHashFunction(String str, int i11, String str2) {
        this.toString = (String) m.p(str2);
        MessageDigest messageDigest = getMessageDigest(str);
        this.prototype = messageDigest;
        int digestLength = messageDigest.getDigestLength();
        m.g(i11 >= 4 && i11 <= digestLength, "bytes (%s) must be >= 4 and < %s", i11, digestLength);
        this.bytes = i11;
        this.supportsClone = supportsClone(messageDigest);
    }
}
