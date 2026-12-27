package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class F1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7948a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7949b;

    /* renamed from: c, reason: collision with root package name */
    public final C0411a0 f7950c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7951d;
    public final byte[] e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r6.equals("cenc") != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public F1(boolean z5, String str, int i6, byte[] bArr, int i7, int i8, byte[] bArr2) {
        boolean z6;
        boolean z7;
        char c6 = 0;
        int i9 = 1;
        if (i6 == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (bArr2 == null) {
            z7 = true;
        } else {
            z7 = false;
        }
        K.M(z6 ^ z7);
        this.f7948a = z5;
        this.f7949b = str;
        this.f7951d = i6;
        this.e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (str.equals("cbc1")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3046671:
                    if (str.equals("cbcs")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 3049879:
                    break;
                case 3049895:
                    if (str.equals("cens")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            if (c6 != 0 && c6 != 1) {
                if (c6 != 2 && c6 != 3) {
                    AbstractC0821jb.x("Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                } else {
                    i9 = 2;
                }
            }
        }
        this.f7950c = new C0411a0(i9, i7, i8, bArr);
    }
}
