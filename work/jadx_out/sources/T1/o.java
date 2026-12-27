package T1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f3206m;

    public o(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f3206m = bArr;
    }

    @Override // T1.n
    public final byte[] U2() {
        return this.f3206m;
    }
}
