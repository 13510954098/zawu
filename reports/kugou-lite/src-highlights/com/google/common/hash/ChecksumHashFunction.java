package com.google.common.hash;

import com.google.common.base.m;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class ChecksumHashFunction extends com.google.common.hash.b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int bits;
    private final ImmutableSupplier<? extends Checksum> checksumSupplier;
    private final String toString;

    private final class b extends com.google.common.hash.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Checksum f29059b;

        @Override // com.google.common.hash.Hasher
        public HashCode a() {
            long value = this.f29059b.getValue();
            return ChecksumHashFunction.this.bits == 32 ? HashCode.fromInt((int) value) : HashCode.fromLong(value);
        }

        @Override // com.google.common.hash.a
        protected void update(byte b11) {
            this.f29059b.update(b11);
        }

        private b(Checksum checksum) {
            this.f29059b = (Checksum) m.p(checksum);
        }

        @Override // com.google.common.hash.a
        protected void update(byte[] bArr, int i11, int i12) {
            this.f29059b.update(bArr, i11, i12);
        }
    }

    ChecksumHashFunction(ImmutableSupplier<? extends Checksum> immutableSupplier, int i11, String str) {
        this.checksumSupplier = (ImmutableSupplier) m.p(immutableSupplier);
        m.f(i11 == 32 || i11 == 64, "bits (%s) must be either 32 or 64", i11);
        this.bits = i11;
        this.toString = (String) m.p(str);
    }

    public int bits() {
        return this.bits;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new b(this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
