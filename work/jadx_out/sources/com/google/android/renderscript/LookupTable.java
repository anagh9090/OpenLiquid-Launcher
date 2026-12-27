package com.google.android.renderscript;

import I4.d;

/* loaded from: classes.dex */
public final class LookupTable {
    private byte[] alpha;
    private byte[] blue;
    private byte[] green;
    private byte[] red;

    public LookupTable() {
        byte[] bArr = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr[i6] = (byte) i6;
        }
        this.red = bArr;
        byte[] bArr2 = new byte[256];
        for (int i7 = 0; i7 < 256; i7++) {
            bArr2[i7] = (byte) i7;
        }
        this.green = bArr2;
        byte[] bArr3 = new byte[256];
        for (int i8 = 0; i8 < 256; i8++) {
            bArr3[i8] = (byte) i8;
        }
        this.blue = bArr3;
        byte[] bArr4 = new byte[256];
        for (int i9 = 0; i9 < 256; i9++) {
            bArr4[i9] = (byte) i9;
        }
        this.alpha = bArr4;
    }

    public final byte[] getAlpha() {
        return this.alpha;
    }

    public final byte[] getBlue() {
        return this.blue;
    }

    public final byte[] getGreen() {
        return this.green;
    }

    public final byte[] getRed() {
        return this.red;
    }

    public final void setAlpha(byte[] bArr) {
        d.e(bArr, "<set-?>");
        this.alpha = bArr;
    }

    public final void setBlue(byte[] bArr) {
        d.e(bArr, "<set-?>");
        this.blue = bArr;
    }

    public final void setGreen(byte[] bArr) {
        d.e(bArr, "<set-?>");
        this.green = bArr;
    }

    public final void setRed(byte[] bArr) {
        d.e(bArr, "<set-?>");
        this.red = bArr;
    }
}
