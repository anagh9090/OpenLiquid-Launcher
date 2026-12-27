package com.google.android.renderscript;

import I4.d;

/* loaded from: classes.dex */
public final class Rgba3dArray {
    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;
    private final byte[] values;

    public Rgba3dArray(byte[] bArr, int i6, int i7, int i8) {
        d.e(bArr, "values");
        this.values = bArr;
        this.sizeX = i6;
        this.sizeY = i7;
        this.sizeZ = i8;
        if (bArr.length >= i6 * i7 * i8 * 4) {
        } else {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private final int indexOfVector(int i6, int i7, int i8) {
        int i9;
        int i10;
        if (i6 >= 0 && i6 < (i9 = this.sizeX)) {
            if (i7 >= 0 && i7 < (i10 = this.sizeY)) {
                if (i8 >= 0 && i8 < this.sizeZ) {
                    return ((((i8 * i10) + i7) * i9) + i6) * 4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final byte[] get(int i6, int i7, int i8) {
        int indexOfVector = indexOfVector(i6, i7, i8);
        byte[] bArr = new byte[4];
        for (int i9 = 0; i9 < 4; i9++) {
            bArr[i9] = this.values[indexOfVector + i9];
        }
        return bArr;
    }

    public final int getSizeX() {
        return this.sizeX;
    }

    public final int getSizeY() {
        return this.sizeY;
    }

    public final int getSizeZ() {
        return this.sizeZ;
    }

    public final byte[] getValues() {
        return this.values;
    }

    public final void set(int i6, int i7, int i8, byte[] bArr) {
        d.e(bArr, "value");
        if (bArr.length == 4) {
            int indexOfVector = indexOfVector(i6, i7, i8);
            for (int i9 = 0; i9 < 4; i9++) {
                this.values[indexOfVector + i9] = bArr[i9];
            }
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
